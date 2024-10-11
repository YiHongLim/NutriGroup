package coms309_roundtrip.ApplicationUsers.FoodTable;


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
    private int calories;

    @Column(nullable = false)
    private int protein;

    @Column(nullable = false)
    private int Fat;

    @Column(nullable = false)
    private int Carbohydrates;

    @Column(nullable = false)
    private int ServingSize;

    @Column(nullable = false, unique = true)
    private String name;

    public food(){}

    public food(int calories, int protein, int fat, int carbohydrates, int servingSize, String name)
    {
        this.calories = calories;
        this.protein = protein;
        this.Fat = fat;
        this.Carbohydrates = carbohydrates;
        this.ServingSize = servingSize;
        this.name = name;
    }

}
