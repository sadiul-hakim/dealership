package xyz.sadiulhakim.user;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import xyz.sadiulhakim.exception.DuplicateEntityException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public boolean userExists(String username) {
        return repository.existsByUsername(username);
    }

    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Could not find user with username " + username));
    }

    @Transactional
    public User save(User user) {

        if (repository.findByUsername(user.getUsername()).isPresent()) {
            throw new DuplicateEntityException("User " + user.getUsername() + " already exists!");
        }

        if (user.getId() > 0) {
            throw new IllegalArgumentException("New User should not have id!");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    @Transactional
    public void update(User user) {

        User oldUser = findById(user.getId());

        if (StringUtils.hasText(user.getFullName())) {
            oldUser.setFullName(user.getFullName());
        }

        if (StringUtils.hasText(user.getRole())) {
            oldUser.setRole(user.getRole());
        }

        oldUser.setEnabled(user.isEnabled());
    }

    @Transactional(readOnly = true)
    public User findById(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Could not find user with id " + id));
    }

    @Transactional
    public void delete(long id) {

        User user = findById(id);
        repository.delete(user);
    }
}
