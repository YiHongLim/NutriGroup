package coms309_roundtrip.FoodTable;


import coms309_roundtrip.socialMedia.comments.Comment;
import coms309_roundtrip.socialMedia.posts.Post;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


/**
 * REST controller for managing food items in the system.
 *
 * This controller provides endpoints to perform CRUD operations on food items,
 * including retrieving all foods, retrieving a specific food by ID, adding new food items,
 * updating existing food items, and deleting food items by ID.
 *
 * @author Mikhail McDade
 *
 */

@RestController
@RequestMapping("/food")
public class FoodController
{
    //================================ for constructor-based Dependency Injection ===========================

    @Autowired
    private final FoodRepository foodRepository;

    @Autowired
    public FoodController(FoodRepository foodRepository) { this.foodRepository = foodRepository; }

    //=============================== section for handling adding and Delete food ===========================

    /**
     * Retrieves all food items from the repository.
     *
     * @return a list of all {@link Food} items.
     */

    @Operation(summary = "Get all food")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the food",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class)) }),
            @ApiResponse(responseCode = "404", description = "there is no food",
                    content = @Content)
    })

    @GetMapping()
    List<Food> getALlFood(){ return foodRepository.findAll(); }

    /**
     * Retrieves a specific food item by its ID.
     *
     * @param id the ID of the food item to retrieve.
     * @return an {@link Optional} containing the food item if found, or empty if not.
     */

    @Operation(summary = "Get food by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the food",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class)) }),
            @ApiResponse(responseCode = "404", description = "food not found",
                    content = @Content)
    })

    @GetMapping("/{id}")
    Optional<Food> getByID(@PathVariable long id){ return foodRepository.findById(id); }

    @Operation(summary = "Create a new food")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "created new food successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Post.class))),
            @ApiResponse(responseCode = "404", description = "unable to add new food", content = @Content)
    })

    @PostMapping("/new")
    public ResponseEntity<String> newFood
            (@RequestParam int calories, @RequestParam int protein,
             @RequestParam int fat, @RequestParam int carbohydrates,
             @RequestParam int servingSize, @RequestParam String name) {

        Food newFood = new Food();

        newFood.setCalories(calories);
        newFood.setProtein(protein);
        newFood.setFat(fat);
        newFood.setCarbohydrates(carbohydrates);
        newFood.setServingSize(servingSize);
        newFood.setName(name);

        Food savedFood = foodRepository.save(newFood);

        return ResponseEntity.ok("food created successfully: " + savedFood);
    }

    @Operation(summary = "Update a food")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "food updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class))),
            @ApiResponse(responseCode = "404", description = "food not found", content = @Content)
    })

    @PutMapping("/edit/{id}")
    public ResponseEntity<Food> updateFood
            (@PathVariable long id, @RequestParam int calories,
                   @RequestParam int protein, @RequestParam int fat,
             @RequestParam int carbohydrates, @RequestParam int servingSize,
             @RequestParam String name)
    {
        Optional<Food> existingFood = foodRepository.findById(id);

        if (existingFood.isPresent())
        {

            Food updatedFood = existingFood.get();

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
            Food savedFood = foodRepository.save(updatedFood);
            return ResponseEntity.ok(savedFood);

        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @Operation(summary = "Delete a food")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "food deleted successfully"),
            @ApiResponse(responseCode = "404", description = "food not found")
    })

    @DeleteMapping("/delete/{foodId}")
    public String deleteUser(@PathVariable long foodId) {
        foodRepository.deleteById(foodId);
        return "food deleted successfully (id): " + foodId;
    }

}
