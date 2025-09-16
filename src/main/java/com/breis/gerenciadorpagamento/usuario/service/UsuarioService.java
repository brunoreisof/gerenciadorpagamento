package com.breis.gerenciadorpagamento.usuario.service;

import com.breis.gerenciadorpagamento.configuration.exception.BusinessException;
import com.breis.gerenciadorpagamento.usuario.domain.enums.TipoCargo;
import com.breis.gerenciadorpagamento.usuario.domain.model.Cargo;
import com.breis.gerenciadorpagamento.usuario.domain.model.Usuario;
import com.breis.gerenciadorpagamento.usuario.domain.request.CreateUserRequest;
import com.breis.gerenciadorpagamento.usuario.domain.request.LoginRequest;
import com.breis.gerenciadorpagamento.usuario.domain.response.CreateUserResponse;
import com.breis.gerenciadorpagamento.usuario.domain.response.LoginResponse;
import com.breis.gerenciadorpagamento.usuario.repository.CargoRepository;
import com.breis.gerenciadorpagamento.usuario.repository.UsuarioRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;

import java.util.Collections;

@Service
public class UsuarioService {

    private final AuthenticationManager authenticationManager;

    private final TokenService jwtTokenService;

    private final UsuarioRepository userRepository;

    private final CargoRepository cargoRepository;

    private final PasswordEncoder passwordEncoder;

    public UsuarioService(AuthenticationManager authenticationManager, TokenService jwtTokenService, UsuarioRepository userRepository, CargoRepository cargoRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenService = jwtTokenService;
        this.userRepository = userRepository;
        this.cargoRepository = cargoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse authenticateUser(LoginRequest loginUserDto) {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(loginUserDto.email(), loginUserDto.senha());


        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);


        Usuario usuario = (Usuario) authentication.getPrincipal();
        String subject = usuario.getEmail();

        return new LoginResponse(jwtTokenService.generateAccessToken(subject), jwtTokenService.generateRefreshToken(subject));
    }

    public LoginResponse refreshJwtToken(String refreshToken) {
        String email = jwtTokenService.getSubjectFromRefreshToken(refreshToken);

        return new LoginResponse(
                jwtTokenService.generateAccessToken(email),
                jwtTokenService.generateRefreshToken(email)
        );
    }


    public CreateUserResponse createUser(CreateUserRequest createUserRequest) {

        if (userRepository.existsByEmail(createUserRequest.email())) {
            throw new BusinessException("Email já cadastrado");
        }

        Cargo cargo = cargoRepository.findByCargo(TipoCargo.ROLE_USUARIO).orElseThrow();

        Usuario newUser = Usuario.builder()
                .email(createUserRequest.email())
                .senha(passwordEncoder.encode(createUserRequest.senha()))
                .cargos(
                        Collections.singletonList(
                                cargo
                        )
                )
                .build();

        Usuario persistedUser = userRepository.save(newUser);

        return new CreateUserResponse(
                persistedUser.getEmail(), persistedUser.getCargos()
        );
    }
}