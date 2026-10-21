package org.example.service;

import org.example.Entities.MenuItem;
import org.example.Entities.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantService
{
    private List<Restaurant> restaurants = new ArrayList<>();



    public void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    public List<Restaurant> getAvailableRestaurants() {
        List<Restaurant> availableRestaurants = new ArrayList<>();

        for (Restaurant r : restaurants) {
            if (r.isOpen()) {
                availableRestaurants.add(r);
            }
        }

        return availableRestaurants;
    }

    public List<MenuItem> getAvailableMenu(Restaurant restaurant) {
        if (restaurant == null || !restaurant.isOpen()) {
            return new ArrayList<>();
        }
        List<MenuItem> availableMenu =new ArrayList<>();
        for (MenuItem m : restaurant.getMenu() ){
          if (m.isAvailable()){
              availableMenu.add(m);
          }

        }
        return availableMenu;
    }

}
