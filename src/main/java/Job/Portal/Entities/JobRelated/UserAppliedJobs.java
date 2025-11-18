package Job.Portal.Entities.JobRelated;

import Job.Portal.Entities.UserDetails.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "UserAppliedJobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserAppliedJobs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;  // primary key

    @ManyToOne
    @JoinColumn(name = "UserID")
    private Users user;   // one user

    @ManyToOne
    @JoinColumn(name = "JobPostID")
    private JobPost jobPost;  // one job
}
