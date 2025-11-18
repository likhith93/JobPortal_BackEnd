package Job.Portal.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserName_Role_DTO
{
    private String UserName;
    private  String Role;
    private Boolean NewUser;
}
