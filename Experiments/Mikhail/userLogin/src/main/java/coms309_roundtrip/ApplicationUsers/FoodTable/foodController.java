package coms309_roundtrip.ApplicationUsers.FoodTable;


import org.springframework.beans.factory.annotation.Autowired;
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

    @GetMapping(path = "/food/{name}")
    List<food> getFood(@PathVariable String name){ return foodRepository.findByName(name); }

    @GetMapping(path = "/food/{id}")
    Optional<food> getFood(@PathVariable int id){ return foodRepository.findById(id); }

    @PostMapping(path = "/newFood")
    public ResponseEntity<String> newFood
            (@RequestBody int calories, @RequestBody int protein,
             @RequestBody int fat, @RequestBody int carbohydrates,
             @RequestBody int servingSize, @RequestBody String name,
             @RequestBody String type, @RequestBody String description)
    {

        food newFood = new food();

        newFood.setCalories(calories);
        newFood.setProtein(protein);
        newFood.setFat(fat);
        newFood.setCarbohydrates(carbohydrates);
        newFood.setServingSize(servingSize);
        newFood.setName(name);
        newFood.setType(type);
        newFood.setDescription(description);

        food savedFood = foodRepository.save(newFood);

        return ResponseEntity.ok("Food saved successfully -> " + savedFood.toString());
    }

    @DeleteMapping("/deleteFood/{foodId}")
    public String deleteUser(@PathVariable long foodId) {
        foodRepository.deleteById(foodId);
        return "food deleted successfully (id): " + foodId;
    }

}
