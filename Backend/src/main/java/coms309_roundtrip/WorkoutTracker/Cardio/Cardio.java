package coms309_roundtrip.WorkoutTracker.Cardio;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import coms309_roundtrip.WorkoutTracker.Workout.Workout;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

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

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @ManyToMany(mappedBy = "cardioActivities")
    @JsonIgnore
    private List<Workout> workouts;

    public Cardio() {
    }

    public Cardio(String name, int duration, int intensity, Long userId) {
        this.name = name;
        this.duration = duration;
        this.intensity = intensity;
        this.userId = userId;
    }
}
