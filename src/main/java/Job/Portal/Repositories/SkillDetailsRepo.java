package Job.Portal.Repositories;

import Job.Portal.Entities.UserDetails.SkillDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SkillDetailsRepo extends JpaRepository<SkillDetails,Integer>
{

    @Query("SELECT s  FROM SkillDetails s WHERE s.SkillName=:SkillName")
    public SkillDetails FindSkill(@Param("SkillName") String SkillName);
}
