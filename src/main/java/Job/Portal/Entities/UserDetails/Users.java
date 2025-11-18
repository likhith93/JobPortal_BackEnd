package Job.Portal.Entities.UserDetails;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UserID")
    @JsonProperty("UserID")
    private int UserID;

    @Column(name = "Name")
    @JsonProperty("Name")
    private String Name;

    @Column(name = "Age")
    @JsonProperty("Age")
    private int Age;

    @Column(name = "Password")
    @JsonProperty("Password")
    private String Password;

    @ManyToOne
    @JoinColumn(name = "AddressID")
    @JsonProperty("Address")
    private Address Address;

    @Column(name="UserRole")
    @JsonProperty("UserRole")
    private String UserRole;

    @ManyToMany
    @JoinTable(
            name = "JobSeeker_Skills",
            joinColumns = @JoinColumn(name = "JobSeekerID"),
            inverseJoinColumns = @JoinColumn(name = "SkillID")
    )
    @JsonProperty("Skills")
    private List<SkillDetails> Skills;


}

