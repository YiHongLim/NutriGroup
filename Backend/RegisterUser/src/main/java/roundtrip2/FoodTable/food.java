package roundtrip2.FoodTable;


import jakarta.persistence.*;


/**
 *
 * @author Mikhail McDade
 *
 */

@Entity
public class food
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private int calories;

    @Column(nullable = false)
    private int protein;

    @Column(nullable = false)
    private int Fat;

    @Column(nullable = false)
    private int Carbohydrates;

    @Column(nullable = false)
    private int serving_size;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String type;

    private String description;

    public food(){}

    public food(int calories, int protein, int fat, int carbohydrates, int servingSize, String name, String type, String description)
    {
        this.calories = calories;
        this.protein = protein;
        this.Fat = fat;
        this.Carbohydrates = carbohydrates;
        this.serving_size = servingSize;
        this.name = name;
        this.type = type;
        this.description = description;
    }

    // =============================== Getters and Setters for each field ================================== //

    public long getId() {  return id;  }

    public int getCalories() {  return calories;  }

    public int getProtein() {  return protein;  }

    public int getFat() { return Fat; }

    public int getCarbohydrates() { return Carbohydrates; }

    public int getServingSize() { return serving_size; }

    public String getName() {  return name;  }

    public String getType() {  return type;  }

    public String getDescription() { return description;  }

    public void setId(long id) {  this.id = id;  }

    public void setCalories(int calories) { this.calories = calories; }

    public void setProtein(int protein) { this.protein = protein; }

    public void setFat(int fat) { this.Fat = fat; }

    public void setCarbohydrates(int carbohydrates) { this.Carbohydrates = carbohydrates; }

    public void setServingSize(int servingSize) { this.serving_size = servingSize; }

    public void setName(String name) { this.name = name; }

    public void setType(String type) { this.type = type; }

    public void setDescription(String description) { this.description = description; }

}
