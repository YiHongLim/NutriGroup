package coms309.calorie;


import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/calories")
public class CalorieController {

    private List<Calorie> calorieList = new ArrayList<>();
    private Long currentId = 1L;

    @GetMapping
    public List<Calorie> getAllCalories() {
        return calorieList;
    }

    @PostMapping
    public Calorie createCalorie(@RequestBody Calorie calorie) {
        calorie.setId(currentId++);
        calorieList.add(calorie);
        return calorie;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Calorie> getCalorieById(@PathVariable Long id) {
        for (Calorie calorie : calorieList) {
            if (calorie.getId().equals(id)) {
                return ResponseEntity.ok(calorie);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Calorie> updateCalorie(@PathVariable Long id, @RequestBody Calorie calorieDetails) {
        for (Calorie calorie : calorieList) {
            if (calorie.getId().equals(id)) {
                calorie.setFoodItem(calorieDetails.getFoodItem());
                calorie.setCalories(calorieDetails.getCalories());
                return ResponseEntity.ok(calorie);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCalorie(@PathVariable Long id) {
        for (Calorie calorie : calorieList) {
            if (calorie.getId().equals(id)) {
                calorieList.remove(calorie);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.notFound().build();
    }

}
