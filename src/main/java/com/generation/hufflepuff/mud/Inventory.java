package com.generation.hufflepuff.mud;

import java.util.Optional;

public interface Inventory {
    boolean addItem(Item item);

    Optional<Item> removeItem(String name);

    boolean transfer(StandardInventory target);

    Item getItemFromName(String name);
}
