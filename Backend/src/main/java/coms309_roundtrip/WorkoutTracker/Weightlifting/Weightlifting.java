package coms309_roundtrip.WorkoutTracker.Weightlifting;

import com.fasterxml.jackson.annotation.JsonBackReference;
import coms309_roundtrip.WorkoutTracker.Workout.Workout;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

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

    @ManyToOne
    @JoinColumn(name="workout_id", nullable = false)
    @JsonBackReference
    private Workout workout;

    public Weightlifting() {
    }

    public Weightlifting(String name, int sets, int reps, int weight, Workout workout) {
        this.name = name;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.workout = workout;
    }
}
