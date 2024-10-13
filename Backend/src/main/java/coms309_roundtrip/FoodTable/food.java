package coms309_roundtrip.FoodTable;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Optional;


/**
 *
 * @author Mikhail McDade
 *
 */

@Getter
@Setter
@Entity
public class food
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private int Calories;

    @Column(nullable = false)
    private int Protein;

    @Column(nullable = false)
    private int Fat;

    @Column(nullable = false)
    private int Carbohydrates;

    @Column(nullable = false)
    private int ServingSize;

    @Column(nullable = false, unique = true)
    private String Name;

    public food(){}

    public food(int calories, int protein, int fat, int carbohydrates, int servingSize, String name)
    {
        this.Calories = calories;
        this.Protein = protein;
        this.Fat = fat;
        this.Carbohydrates = carbohydrates;
        this.ServingSize = servingSize;
        this.Name = name;
    }

}
