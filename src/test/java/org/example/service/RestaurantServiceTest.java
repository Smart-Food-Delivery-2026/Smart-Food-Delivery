package org.example.service;

import org.example.Entities.MenuItem;
import org.example.Entities.Restaurant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantServiceTest {

    private RestaurantService restaurantService;
    private Restaurant openRestaurant;
    private Restaurant closedRestaurant;
    private MenuItem availableItem;
    private MenuItem unavailableItem;
    private MenuItem closedRestaurantItem;

    @BeforeEach
    void setUp() {
        restaurantService = new RestaurantService();

        openRestaurant = new Restaurant("Pizza Palace", true);
        closedRestaurant = new Restaurant("Burger House", false);

        availableItem = new MenuItem("Margherita Pizza", 8.5, true);
        unavailableItem = new MenuItem("Seafood Pizza", 12.0, false);
         closedRestaurantItem = new MenuItem("Classic Burger", 6.0, true);

        closedRestaurant.addMenuItem(closedRestaurantItem);
        openRestaurant.addMenuItem(availableItem);
        openRestaurant.addMenuItem(unavailableItem);
        restaurantService.addRestaurant(openRestaurant);
        restaurantService.addRestaurant(closedRestaurant);
    }

    @Test
    void testGetAvailableRestaurants_ShouldReturnOnlyOpenRestaurants() {
        List<Restaurant> available = restaurantService.getAvailableRestaurants();

        assertEquals(1, available.size());
        assertEquals("Pizza Palace", available.get(0).getName());
        assertTrue(available.get(0).isOpen());
    }

    @Test
    void testGetAvailableMenu_ShouldReturnOnlyAvailableItems() {
        List<MenuItem> menu = restaurantService.getAvailableMenu(openRestaurant);

        assertEquals(1, menu.size());
        assertEquals("Margherita Pizza", menu.get(0).getName());
        assertTrue(menu.get(0).isAvailable());
    }

    @Test
    void testGetAvailableMenu_ForClosedRestaurant_ShouldReturnEmpty() {
        List<MenuItem> menu = restaurantService.getAvailableMenu(closedRestaurant);

        assertTrue(menu.isEmpty());
    }

    @Test
    void testGetAvailableMenu_ForNullRestaurant_ShouldReturnEmpty() {
        List<MenuItem> menu = restaurantService.getAvailableMenu(null);
        assertTrue(menu.isEmpty());
    }
    @Test
    void testGetAvailableMenu() {
        List<MenuItem> menu = restaurantService.getAvailableMenu(openRestaurant);
        assertEquals(8.5, menu.get(0).getPrice(), 0.001);
    }
}