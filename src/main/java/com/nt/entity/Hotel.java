package com.nt.entity;

import com.nt.enums.CustomerType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "hotel")
@Getter
@NoArgsConstructor
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private int rating;
    private int regularWeekday;
    private int regularWeekend;
    private int rewardWeekday;
    private int rewardWeekend;

    public Hotel(String name, int rating, int regularWeekday, int regularWeekend,
                 int rewardWeekday, int rewardWeekend) {
        this.name = name;
        this.rating = rating;
        this.regularWeekday = regularWeekday;
        this.regularWeekend = regularWeekend;
        this.rewardWeekday = rewardWeekday;
        this.rewardWeekend = rewardWeekend;
    }

    public int getRate(CustomerType type, boolean weekend) {
        if (type == CustomerType.REGULAR) {
            return weekend ? regularWeekend : regularWeekday;
        }
        return weekend ? rewardWeekend : rewardWeekday;
    }
}