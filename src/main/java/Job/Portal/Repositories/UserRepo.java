package Job.Portal.Repositories;

import Job.Portal.Entities.UserDetails.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer>
{

    @Query("SELECT u FROM Users u WHERE u.Name=:UserName AND u.UserRole=:UserRole AND u.Password=:Password")
    public Users checkForDuplicate(@Param("UserName") String UserName,@Param("UserRole") String UserRole,@Param("Password") String Password);
}
