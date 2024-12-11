package coms309_roundtrip.WorkoutTracker.Service;

import coms309_roundtrip.WorkoutTracker.Weightlifting.Weightlifting;
import coms309_roundtrip.WorkoutTracker.Weightlifting.WeightliftingRepository;
import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WeightliftingService {

    @Autowired
    private WeightliftingRepository weightliftingRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Weightlifting> getAllWeightlifting() {
        return weightliftingRepository.findAll();
    }

    public List<Weightlifting> getWeightliftingByUserId(Long userId) {
        return weightliftingRepository.findByUserId(userId);
    }

    public Weightlifting createWeightlifting(Weightlifting weightlifting, Long userId) {
        // Ensure the user exists
        ApplicationUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Set the userId to the weightlifting activity
        weightlifting.setUserId(user.getId());

        // Save and return the weightlifting activity
        return weightliftingRepository.save(weightlifting);
    }

    public Weightlifting editWeightlifting(Long weightliftingId, Weightlifting updatedWeightlifting) {
        Optional<Weightlifting> existingWeightlifting = weightliftingRepository.findById(weightliftingId);
        if (existingWeightlifting.isPresent()) {
            Weightlifting weightlifting = existingWeightlifting.get();
            weightlifting.setName(updatedWeightlifting.getName());
            weightlifting.setSets(updatedWeightlifting.getSets());
            weightlifting.setReps(updatedWeightlifting.getReps());
            weightlifting.setWeight(updatedWeightlifting.getWeight());
            return weightliftingRepository.save(weightlifting);
        }
        throw new RuntimeException("Weightlifting activity not found");
    }

    public void deleteWeightlifting(Long weightliftingId) {
        if (weightliftingRepository.existsById(weightliftingId)) {
            weightliftingRepository.deleteById(weightliftingId);
        } else {
            throw new RuntimeException("Weightlifting activity not found");
        }
    }

}
