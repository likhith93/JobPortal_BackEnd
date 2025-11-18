package Job.Portal.Repositories;

import Job.Portal.Entities.JobRelated.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobPostRepo extends JpaRepository<JobPost,Integer>
{

}
