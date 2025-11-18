package Job.Portal.Services;

import Job.Portal.DTOs.UserName_Role_DTO;
import Job.Portal.Entities.UserDetails.Address;
import Job.Portal.Entities.UserDetails.SkillDetails;
import Job.Portal.Entities.UserDetails.Users;
import Job.Portal.Repositories.AddressRepo;
import Job.Portal.Repositories.SkillDetailsRepo;
import Job.Portal.Repositories.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService
{
    @Autowired
    private UserRepo UserRepo;

    @Autowired
    private AddressRepo AddressRepo;

    @Autowired
    private SkillDetailsRepo SkillDetailsRepo;

    @Transactional
    public UserName_Role_DTO AddNewUser(Users User)
    {
        Users ExistingUser=UserRepo.checkForDuplicate(User.getName(),User.getUserRole(),User.getPassword());
        if(ExistingUser!=null)
        {
            UserName_Role_DTO ExistingUserDTO=new UserName_Role_DTO();
            ExistingUserDTO.setUserName(ExistingUser.getName());
            ExistingUserDTO.setRole(ExistingUser.getUserRole());
            ExistingUserDTO.setNewUser(false);
            return ExistingUserDTO;
        }
        String ObjCity=User.getAddress().getCity();
        String ObjDistrict=User.getAddress().getDistrict();
        String ObjState=User.getAddress().getState();
        Address Address=AddressRepo.FindAddressIDbyCityDistrictState(ObjCity,ObjDistrict,ObjState);
        if(Address!=null)
        {
            User.setAddress(Address);
        }
        else
        {
            Address NewAddress=User.getAddress();
            User.setAddress(AddressRepo.save(NewAddress));
        }
        List<SkillDetails> Skills=User.getSkills();
        List<SkillDetails> NewSkills=new ArrayList<>();
        for( SkillDetails Each:Skills)
        {
            SkillDetails Skill=SkillDetailsRepo.FindSkill(Each.getSkillName());
            if(Skill==null)
            {
                SkillDetails NewAddedSkill= SkillDetailsRepo.save(Each);
                NewSkills.add(NewAddedSkill);
            }
            else {
                NewSkills.add(Skill);
            }
        }
        User.setSkills(NewSkills);
        Users NewCompleteUser= UserRepo.save(User);
        UserName_Role_DTO NewUser=new UserName_Role_DTO();
        NewUser.setUserName(NewCompleteUser.getName());
        NewUser.setRole(NewCompleteUser.getUserRole());
        NewUser.setNewUser(true);
        return NewUser;
    }
}
