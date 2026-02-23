package com.traya.onboarding.dto.recommendation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DietPlan extends Plan{
    private String mealType; // e.g., Breakfast, Lunch, Dinner, Snack
    private int calories;
    // TODO: Nutrition Target Class
    // TODO: MealSchedule
    // TODO: SupplementPlan
}
