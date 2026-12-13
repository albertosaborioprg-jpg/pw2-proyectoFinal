package programacionweb2.proyectofinal.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

/**
 * Representa un usuario registrado en el sistema.
 * Implementa UserDetails para la integración con Spring Security.
 */
@Data
@Table("users")
public class User implements UserDetails {
    @Id
    private Long id;
    private String username;
    private String name;
    @Column("last_name")
    private String lastname;
    private String email;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private String telephone;
    private String address;
    private Type type;
    @Column("created_at")
    private LocalDateTime createdAt;



    /**
     * Devuelve los roles del usuario en un formato compatible con Spring Security.
     *
     * Convierte el tipo de usuario almacenado en la aplicación (por ejemplo,
     * ADMIN o CUSTOMER) en una autoridad con el prefijo ROLE_ para
     * que Spring Security pueda utilizarla durante la autenticación y la
     * autorización de recursos.
     *
     * @return colección de autoridades asociadas al usuario autenticado.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + type.name()));
    }

    public enum Type {
        ADMIN,
        REGULAR
    }
}
