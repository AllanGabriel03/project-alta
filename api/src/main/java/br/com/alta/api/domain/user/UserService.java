package br.com.alta.api.domain.user;

import br.com.alta.api.domain.auth.LoginRequestDTO;
import br.com.alta.api.exception.ConstraintException;
import br.com.alta.api.exception.InvalidCredentialsException;
import br.com.alta.api.exception.ObjectNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public UserResponseDTO findById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Usuário com ID " + id + " não encontrado."));

        // TODO: Utilizar um mapper
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCpf(),
                user.getBirthDte(),
                user.getPhoneNumber(),
                user.getRole());
    }

    @Transactional()
    public UserResponseDTO createUser(CreateUserDTO dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new ConstraintException("E-mail já cadastrado.");
        }

        if (userRepository.existsByCpf(dto.cpf())) {
            throw new ConstraintException("CPF já cadastrado.");
        }

        String encodedPassword = passwordEncoder.encode(dto.password());

        // TODO: Utilizar um mapper
        User user = new User(dto.name(), dto.email(), encodedPassword, dto.cpf(), dto.birthDate(), dto.phoneNumber(), dto.role());

        User saved = userRepository.save(user);

        return new UserResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getCpf(),
                saved.getBirthDte(),
                saved.getPhoneNumber(),
                saved.getRole());
    }

    @Transactional(readOnly = true)
    public User authenticate(LoginRequestDTO dto) {

        User user = userRepository.findByEmail(dto.email())
                .orElseThrow(() -> new InvalidCredentialsException("E-mail ou senha inválidos."));

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new InvalidCredentialsException("E-mail ou senha inválidos.");
        }

        return user;
    }
}
