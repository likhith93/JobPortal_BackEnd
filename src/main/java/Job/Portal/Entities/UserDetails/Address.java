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
@Table(name = "Address",uniqueConstraints = {@UniqueConstraint(columnNames = {"City","District","State"})})
public class Address
{
    @Column(name = "AddressID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("AddressID")
    private int AddressID;

    @JsonProperty("City")
    @Column(name = "City")
    private String City;

    @JsonProperty("District")
    @Column(name = "District")
    private String District;

    @JsonProperty("State")
    @Column(name = "State")
    private String State;

}
