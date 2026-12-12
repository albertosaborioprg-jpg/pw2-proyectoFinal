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

@Data
// @Data le dice a Lombok: "Genera automáticamente los getters, setters, toString, equals
// y hashCode para todos los atributos de esta clase".
@Table("users") // Esta clase Java corresponde a esta tabla de la base de datos.
public class User implements UserDetails { // Un objeto User de mi aplicación también puede ser tratado como un usuario de seguridad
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



    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Este metodo toma el tipo de usuario (ADMIN, CUSTOMER, etc.), lo convierte en un rol
        // que Spring Security entiende (ROLE_ADMIN, ROLE_CUSTOMER) y se lo entrega a Spring
        // para que pueda decidir qué páginas y acciones puede usar cada usuario.
        return List.of(new SimpleGrantedAuthority("ROLE_" + type.name()));
    }


    public enum Type {
        ADMIN,
        REGULAR
    }
}
