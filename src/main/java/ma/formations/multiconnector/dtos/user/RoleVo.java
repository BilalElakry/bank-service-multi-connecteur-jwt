package ma.formations.multiconnector.dtos.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleVo implements GrantedAuthority {

    private int id;

    // Exemple : ROLE_AGENT_GUICHET
    private String authority;

    @Builder.Default
    private List<PermissionVo> authorities = new ArrayList<>();
}
