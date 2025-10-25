package xyz.sadiulhakim.refreshToken;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Objects;

@Setter
@Entity
@Getter
public class RefreshToken {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String token;

	private Instant expiryDate;

	@Column(unique = true, nullable = false)
	private String username;

	public RefreshToken() {
		super();
	}

	public RefreshToken(Long id, String token, Instant expiryDate, String username) {
		super();
		this.id = id;
		this.token = token;
		this.expiryDate = expiryDate;
		this.username = username;
	}

    public boolean isTokenExpired() {
		return getExpiryDate().isBefore(Instant.now());
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		RefreshToken that = (RefreshToken) o;
		return id.equals(that.id);
	}

	@Override
	public int hashCode() {
		return 120;
	}
}
