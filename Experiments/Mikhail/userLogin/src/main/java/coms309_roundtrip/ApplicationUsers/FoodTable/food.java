package coms309_roundtrip.ApplicationUsers.FoodTable;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


/**
 *
 * @author Mikhail McDade
 *
 */

@Setter
@Getter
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
    private int servingSize;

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
        this.servingSize = servingSize;
        this.name = name;
        this.type = type;
        this.description = description;
    }

}
