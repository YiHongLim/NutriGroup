package coms309_roundtrip.WorkoutTracker.Workout;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import coms309_roundtrip.WorkoutTracker.Cardio.Cardio;
import coms309_roundtrip.WorkoutTracker.Weightlifting.Weightlifting;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "workout")
public class Workout {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name ="user_id", nullable = false)
    private Long userId;

    @Column(name = "date", nullable = false)
    private String date = LocalDate.now().toString();;

    @Column(name = "calories_burnt", nullable = false)
    private int caloriesBurnt;

    @OneToMany(mappedBy = "workout", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Cardio> cardioActivities;

    @OneToMany(mappedBy = "workout", cascade = CascadeType.ALL)
    private List<Weightlifting> weightliftingActivities;

    public Workout() {
    }

    public Workout(String name, Long userId, String date, int caloriesBurnt) {
        this.name = name;
        this.userId = userId;
        this.date = date;
        this.caloriesBurnt = caloriesBurnt;
    }
}
