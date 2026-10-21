package org.example.Entities;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private String name;
    private boolean open;
    private List<MenuItem> menu;

    public Restaurant(String name, boolean open) {
        this.name = name;
        this.open = open;
        this.menu = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }
}
