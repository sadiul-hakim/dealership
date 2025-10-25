package xyz.sadiulhakim.user;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "app_user")
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank
    @Size(max = 55)
    @Column(length = 55, nullable = false)
    private String fullName;

    @NotBlank
    @Size(max = 75)
    @Column(length = 75, unique = true, nullable = false)
    private String username;

    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$", message = "Password must be at least 8 characters long and include: \" +\r\n"
            + "              \"1 uppercase letter, 1 lowercase letter, 1 number, and 1 special character (@$!%*?&).")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @NotNull(message = "Password can not be null.")
    @NotBlank(message = "Password can not be blank.")
    @Column(length = 100, nullable = false)
    private String password;

    private boolean enabled = true;

    private LocalDateTime joinedAt = LocalDateTime.now();

    @NotBlank
    @Size(max = 40)
    @Column(length = 40, nullable = false)
    private String role;

    public User(String fullName, String username, String password) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof User user)) return false;

        return id == user.id;
    }

    @Override
    public int hashCode() {
        return 50;
    }
}
