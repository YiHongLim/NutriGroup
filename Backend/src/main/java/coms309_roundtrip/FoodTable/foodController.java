package coms309_roundtrip.FoodTable;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


/**
 *
 * @author Mikhail McDade
 *
 */

@RestController
@RequestMapping("/food")
public class foodController
{
    //================================ for constructor-based Dependency Injection ===========================
    @Autowired
    private final foodRepository foodRepository;

    @Autowired
    public foodController(foodRepository foodRepository) { this.foodRepository = foodRepository; }

    //=============================== section for handling adding and Delete food ===========================

    @GetMapping()
    List<food> getALlFood(){ return foodRepository.findAll(); }

    @GetMapping("/{id}")
    Optional<food> getByID(@PathVariable long id){ return foodRepository.findById(id); }

    @PostMapping("/new")
    public ResponseEntity<String> newFood
            (@RequestParam int calories, @RequestParam int protein,
             @RequestParam int fat, @RequestParam int carbohydrates,
             @RequestParam int servingSize, @RequestParam String name) {

        food newFood = new food();

        newFood.setCalories(calories);
        newFood.setProtein(protein);
        newFood.setFat(fat);
        newFood.setCarbohydrates(carbohydrates);
        newFood.setServingSize(servingSize);
        newFood.setName(name);

        food savedFood = foodRepository.save(newFood);

        return ResponseEntity.ok("food created successfully: " + savedFood);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<food> updateFood
            (@PathVariable long id, @RequestParam int calories,
             @RequestParam int protein, @RequestParam int fat,
             @RequestParam int carbohydrates, @RequestParam int servingSize,
             @RequestParam String name)
    {
        Optional<food> existingFood = foodRepository.findById(id);

        if (existingFood.isPresent())
        {

            food updatedFood = existingFood.get();

            if (updatedFood.getCalories() > 0){
                updatedFood.setCalories(calories);
            }
            if (updatedFood.getProtein() > 0){
                updatedFood.setProtein(protein);
            }
            if (updatedFood.getFat() > 0){
                updatedFood.setFat(fat);
            }
            if (updatedFood.getCarbohydrates() > 0){
                updatedFood.setCarbohydrates(carbohydrates);
            }
            if (updatedFood.getServingSize() > 0){
                updatedFood.setServingSize(servingSize);
            }
            if (updatedFood.getName() != null && !updatedFood.getName().isEmpty()){
                updatedFood.setName(name);
            }
            food savedFood = foodRepository.save(updatedFood);
            return ResponseEntity.ok(savedFood);

        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/delete/{foodId}")
    public String deleteUser(@PathVariable long foodId) {
        foodRepository.deleteById(foodId);
        return "food deleted successfully (id): " + foodId;
    }

}
