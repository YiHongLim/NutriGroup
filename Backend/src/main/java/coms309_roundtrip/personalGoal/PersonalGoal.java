package coms309_roundtrip.personalGoal;

import coms309_roundtrip.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class PersonalGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", unique = true)
    private ApplicationUser user;

    private Integer calorieGoal;
    private Integer proteinGoal;
    private Integer carbGoal;
    private Integer fatGoal;
}
