package pij.day18solutions.restaurant;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/**
 * Exercise 3.
 * Driver class to model the operation of a restaurant where certain dishes
 * are ordered, prepared asynchronously by the cooks, and then eaten.
 */
public class RestaurantDriver {

    /** Interval in ms in which the Future<Meal> objects are checked. */
    public static final int FUTURE_CHECK_MILLIS = 100;

    /** Number of cooks concurrently making food. */
    public static final int NUMBER_OF_COOKS = 3;

    static void main() {
        Restaurant restaurant = new Restaurant(NUMBER_OF_COOKS);
        List<String> dishes = List.of(
                "Avocado", "Bun", "Curry", "", "Pizza", "Rice", "Spaghetti", "Tortillas"
        );

        List<Future<Meal>> futures = new ArrayList<>();
        for (String dish : dishes) {
            Future<Meal> future = restaurant.order(dish);
            futures.add(future);
        }

        // regularly check on the futures; when the meal of a future is ready,
        // remove the future from the list and eat the meal. Also deal with
        // the case that something goes wrong in the meal preparation.
        while (! futures.isEmpty()) {
            try {
                Thread.sleep(FUTURE_CHECK_MILLIS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            // we need an Iterator object because enhanced for-loops and
            // streams cannot delete from a list
            Iterator<Future<Meal>> iter = futures.iterator();
            while (iter.hasNext()) {
                Future<Meal> nextFuture = iter.next();
                if (nextFuture.isDone()) { // is the meal ready?
                    iter.remove(); // we won't need to revisit nextFuture
                    try {
                        Meal meal = nextFuture.get();
                        IO.println("\nEating " + meal + "!");
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    } catch (ExecutionException e) {
                        Throwable cause = e.getCause();
                        IO.println("\nOh dear! Something went wrong with meal preparation:");
                        IO.println(cause.getMessage());
                    }
                }
            }
        }
        // don't forget to send the cooks home (otherwise the application will
        // not terminate)
        restaurant.shutdown();
    }
}
