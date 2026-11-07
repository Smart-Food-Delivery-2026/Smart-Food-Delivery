package org.example.Entities;

public interface OrderObserver {
    void update(Order order, String event);


}
