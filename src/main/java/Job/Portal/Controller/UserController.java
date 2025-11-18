package Job.Portal.Controller;

import Job.Portal.DTOs.UserName_Role_DTO;
import Job.Portal.Entities.UserDetails.Users;
import Job.Portal.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController
{
		@Autowired
		UserService UserService;

		@PostMapping("AddUser")
		public UserName_Role_DTO AddUser(@RequestBody Users User)
		{
				return UserService.AddNewUser(User);
		}
}
