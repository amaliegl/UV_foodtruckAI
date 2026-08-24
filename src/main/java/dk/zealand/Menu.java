package dk.zealand;

import java.util.Arrays;
import java.util.List;

public class Menu {
    private final List<Dish> dishes;

    public Menu(Dish... dishes) {
        this.dishes = Arrays.asList(dishes);
    }

    public List<Dish> getDishes() {
        return dishes;
    }

    public void showDishes() {
        System.out.println("Retter:");
        for (int i = 0; i < dishes.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, dishes.get(i));
        }
    }
}
