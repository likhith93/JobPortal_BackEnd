package Job.Portal.Entities.UserDetails;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "SkillDetails")
public class SkillDetails
{
    @Id
    @Column(name = "SkillID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("SkillID")
    private int SkillID;

    @JsonProperty("SkillName")
    @Column(name = "SkillName",unique = true)
    private String SkillName;

    @JsonProperty("SkillDetailed")
    @Column(name = "SkillDetailed")
    private String SkillDetailed;
}
