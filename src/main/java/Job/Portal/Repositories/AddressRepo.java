package Job.Portal.Repositories;

import Job.Portal.Entities.UserDetails.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address,Integer>
{
    @Query("SELECT a FROM Address a WHERE a.City = :City AND a.District = :District AND a.State = :State")
    public Address FindAddressIDbyCityDistrictState(@Param("City")String City,@Param("District") String District,@Param("State") String State);

}
