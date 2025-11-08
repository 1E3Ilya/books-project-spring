package org.example.booksprojectspring.details;

import lombok.Getter;
import lombok.Setter;
import org.example.booksprojectspring.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
@Setter
public class CustomUserDetails implements UserDetails {

    private String email;
    private String password;
    private String role;
    private String status;
    private String firstName;
    private String secondName;

    public CustomUserDetails(User user) {
        this.firstName = user.getFirstName();
        this.secondName = user.getLastName();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.status = user.getStatus().toString();
        this.role = user.getRole().toString();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !status.equals("BLOCKED");
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
