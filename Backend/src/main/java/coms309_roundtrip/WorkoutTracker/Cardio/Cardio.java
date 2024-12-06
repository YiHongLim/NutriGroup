package coms309_roundtrip.WorkoutTracker.Cardio;

import coms309_roundtrip.WorkoutTracker.Workout.Workout;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "cardio")
public class Cardio {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "duration", nullable = false)
    private int duration;

    @Column(name = "intensity", nullable = false)
    private int intensity;

    @ManyToOne
    @JoinColumn(name="workout_id", nullable = false)
    private Workout workout;

    public Cardio() {
    }

    public Cardio(String name, int duration, int intensity, Workout workout) {
        this.name = name;
        this.duration = duration;
        this.intensity = intensity;
        this.workout = workout;
    }
}
