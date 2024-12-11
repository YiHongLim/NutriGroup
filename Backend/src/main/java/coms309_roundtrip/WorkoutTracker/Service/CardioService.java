package coms309_roundtrip.WorkoutTracker.Service;

import coms309_roundtrip.WorkoutTracker.Cardio.Cardio;
import coms309_roundtrip.WorkoutTracker.Cardio.CardioRepository;
import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CardioService {

    @Autowired
    private CardioRepository cardioRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Cardio> getAllCardio() {
        return cardioRepository.findAll();
    }

    public List<Cardio> getCardioByUserId(Long userId) {
        return cardioRepository.findByUserId(userId);
    }

    public Cardio createCardio(Cardio cardio, Long userId) {
        ApplicationUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Set the userId to the weightlifting activity
        cardio.setUserId(user.getId());
        return cardioRepository.save(cardio);
    }

    public Cardio editCardio(Long cardioId, Cardio updatedCardio) {
        Optional<Cardio> existingCardio = cardioRepository.findById(cardioId);
        if (existingCardio.isPresent()) {
            Cardio cardio = existingCardio.get();
            cardio.setName(updatedCardio.getName());
            cardio.setDuration(updatedCardio.getDuration());
            cardio.setIntensity(updatedCardio.getIntensity());
            return cardioRepository.save(cardio);
        }
        throw new RuntimeException("Cardio activity not found");
    }

    public void deleteCardio(Long cardioId) {
        if (cardioRepository.existsById(cardioId)) {
            cardioRepository.deleteById(cardioId);
        } else {
            throw new RuntimeException("Cardio activity not found");
        }
    }
}
