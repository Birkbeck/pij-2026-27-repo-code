package pij.day18.restaurant;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

/**
 * Driver class to model the operation of a restaurant where certain dishes
 * are ordered, prepared asynchronously by the cooks, and then eaten.
 */
public class RestaurantDriver {

    /** Number of cooks concurrently making food. */
    public static final int NUMBER_OF_COOKS = 3;

    static void main() {
        Restaurant restaurant = new Restaurant(NUMBER_OF_COOKS);
        List<String> dishes = List.of(
            "Avocado", "Bun", "Curry", "", "Pizza", "Rice", "Spaghetti", "Tomatoes"
        );

        List<Future<Meal>> futures = new ArrayList<>();
        for (String dish : dishes) {
            Future<Meal> future = restaurant.order(dish);
            futures.add(future);
        }

        // TODO
        // Regularly check on the futures; when the meal of a future is ready,
        // remove the future from the list and eat the meal. Also deal with
        // the case that something goes wrong in the meal preparation.

        // At the end, remember to shut down the restaurant for the day so that
        // the cooks can go home.
    }
}
