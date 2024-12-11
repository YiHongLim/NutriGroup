package coms309_roundtrip.WorkoutTracker.Weightlifting;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import coms309_roundtrip.WorkoutTracker.Workout.Workout;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "weightlifting")
public class Weightlifting {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "sets", nullable = false)
    private int sets;

    @Column(name = "reps", nullable = false)
    private int reps;

    @Column(name = "weight", nullable = false)
    private int weight;

    @ManyToMany(mappedBy = "weightliftingActivities")
    @JsonIgnore
    private List<Workout> workouts;

    public Weightlifting() {
    }

    public Weightlifting(String name, int sets, int reps, int weight) {
        this.name = name;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

}
