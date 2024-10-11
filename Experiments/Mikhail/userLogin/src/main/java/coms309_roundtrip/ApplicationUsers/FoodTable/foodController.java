package coms309_roundtrip.ApplicationUsers.FoodTable;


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
public class foodController
{
    //================================ for constructor-based Dependency Injection ===========================
    @Autowired
    private final foodRepository foodRepository;

    @Autowired
    public foodController(foodRepository foodRepository) { this.foodRepository = foodRepository; }

    //=============================== section for handling adding and Delete food ===========================

    @GetMapping(path = "/food")
    List<food> getALlFood(){ return foodRepository.findAll(); }

    @PostMapping(path = "/newFood")
    public ResponseEntity<String> newFood
            (@RequestBody int calories, @RequestBody int protein,
             @RequestBody int fat, @RequestBody int carbohydrates,
             @RequestBody int servingSize, @RequestBody String name)
    {

        food newFood = new food();

        newFood.setCalories(calories);
        newFood.setProtein(protein);
        newFood.setFat(fat);
        newFood.setCarbohydrates(carbohydrates);
        newFood.setServingSize(servingSize);
        newFood.setName(name);

        food savedFood = foodRepository.save(newFood);

        return ResponseEntity.ok("Food saved successfully -> " + savedFood.toString());
    }

    @PutMapping(path = "/{id}/edit")
    public ResponseEntity<String> updateFood (@RequestBody long id, @RequestBody food newFood)
    {
        Optional<food> existingFood = foodRepository.findById(id);

        if (existingFood.isPresent())
        {

            food updatedFood = existingFood.get();

            if (updatedFood.getCalories() != 0){
                updatedFood.setCalories(newFood.getCalories());
            }
            if (updatedFood.getProtein() != 0){
                updatedFood.setProtein(newFood.getProtein());
            }
            if (updatedFood.getFat() != 0){
                updatedFood.setFat(newFood.getFat());
            }
            if (updatedFood.getCarbohydrates() != 0){
                updatedFood.setCarbohydrates(newFood.getCarbohydrates());
            }
            if (updatedFood.getServingSize() != 0){
                updatedFood.setServingSize(newFood.getServingSize());
            }
            if (updatedFood.getName() != null && !updatedFood.getName().isEmpty()){
                updatedFood.setName(newFood.getName());
            }
            food savedFood = foodRepository.save(updatedFood);
            return ResponseEntity.ok("Food updated successfully -> " + savedFood.toString());

        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/deleteFood/{foodId}")
    public String deleteUser(@PathVariable long foodId) {
        foodRepository.deleteById(foodId);
        return "food deleted successfully (id): " + foodId;
    }

}
