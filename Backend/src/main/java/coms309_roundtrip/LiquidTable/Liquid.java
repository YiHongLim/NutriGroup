package coms309_roundtrip.LiquidTable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Liquid {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private int amountInMilliliters;

    public void LiquidLog() {}

    public void LiquidLog(Long userId, LocalDate date, int amountInMilliliters) {
        this.userId = userId;
        this.date = date;
        this.amountInMilliliters = amountInMilliliters;
    }

}
