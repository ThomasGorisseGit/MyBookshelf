package gymhabits.backend.backend_gym_habits.model;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class AuthUser implements UserDetails {

    private final User user;

    public AuthUser(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public @Nullable String getPassword() {
        return this.user.getPassword();
    }

    @Override
    public String getUsername() {
        return this.user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return this.user.getActive();
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.user.getActive();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return this.user.getActive();
    }

    @Override
    public boolean isEnabled() {
        return this.user.getEnable();
    }
}
