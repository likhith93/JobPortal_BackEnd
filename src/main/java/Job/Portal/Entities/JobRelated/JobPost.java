package Job.Portal.Entities.JobRelated;

import Job.Portal.Entities.UserDetails.SkillDetails;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "JobPost",uniqueConstraints = @UniqueConstraint(columnNames = {"companyName","skillSet"}))
public class JobPost
{
    @Column(name = "JobPostID")
    @JsonProperty("JobPostID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int jobPostID;

    @Column(name = "employeeID")
    private int employeeID;

    @Column(name = "companyName")
    @JsonProperty("companyName")
    private String companyName;

    @ManyToMany
    @JoinTable(
            name = "JobPost_Skills",
            joinColumns = @JoinColumn(name = "jobPostID"),
            inverseJoinColumns = @JoinColumn(name = "skillID")
    )
    private List<SkillDetails> skillSet;

    @Column(name = "experience")
    @JsonProperty("experience")
    private Integer experience;

    @Column(name = "noOfPositions")
    @JsonProperty("noOfPositions")
    private int noOfPositions;


}
