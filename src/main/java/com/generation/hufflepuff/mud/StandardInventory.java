package com.generation.hufflepuff.mud;

import java.util.*;

public class StandardInventory implements Inventory {
    private Map<String, List<Item>> itemsMap = new HashMap<>();
    private int weight;
    private int maxWeight;

    @Override
    public boolean addItem(Item item) {
        if (weight + item.getWeight() > maxWeight) {
            return false;
        }
        var items = itemsMap.get(item.getName());
        if (items == null) {
            items = new ArrayList<>();
            itemsMap.put(item.getName(), items);
        }
        items.add(item);
        weight += item.getWeight();
        return true;
    }

    @Override
    public Optional<Item> removeItem(String name) {
        var items = itemsMap.get(name);
        if (items == null) {
            return Optional.empty();
        }
        Item removed = items.removeLast();
        if (items.isEmpty()) {
            itemsMap.remove(name);
        }
        weight -= removed.getWeight();
        return Optional.of(removed);
    }

    public String toString() {
        StringBuilder text = new StringBuilder("Il tuo inventario contiene: \n");
        for (var entry : itemsMap.entrySet()) {
            String name = entry.getKey();
            var its = entry.getValue();
            double weight = 0;
            for (int i = 0; i < its.size(); i++) {
                weight += its.get(i).getWeight();
            }
            text.append(String.format("%d %s per un peso totale di: %.2f%n", its.size(), name, weight));
        }
        return text.toString();
    }

    @Override
    public boolean transfer(StandardInventory target) {
        if (this.weight > target.maxWeight) {
            return false;
        }
        for (var entry : itemsMap.entrySet()) {
            for (var item : entry.getValue()) {
                target.addItem(item);
            }
        }
        this.itemsMap.clear();
        return true;
    }
}
