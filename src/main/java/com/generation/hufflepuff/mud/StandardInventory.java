package com.generation.hufflepuff.mud;

import java.util.*;

public class StandardInventory implements Inventory {
    private final Map<String, List<Item>> ITEMS_MAP = new HashMap<>();
    private int weight;
    private int maxWeight;

    @Override
    public boolean addItem(Item item) {
        if (weight + item.getWeight() > maxWeight) {
            return false;
        }
        var items = ITEMS_MAP.get(item.getName());
        if (items == null) {
            items = new ArrayList<>();
            ITEMS_MAP.put(item.getName(), items);
        }
        items.add(item);
        weight += item.getWeight();
        return true;
    }

    @Override
    public Optional<Item> removeItem(String name) {
        var items = ITEMS_MAP.get(name);
        if (items == null) {
            return Optional.empty();
        }
        Item removed = items.removeLast();
        if (items.isEmpty()) {
            ITEMS_MAP.remove(name);
        }
        weight -= removed.getWeight();
        return Optional.of(removed);
    }

    public String toString() {
        StringBuilder text = new StringBuilder("");
        for (var entry : ITEMS_MAP.entrySet()) {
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
        if (this.weight + target.weight > target.maxWeight) {
            return false;
        }
        for (var entry : ITEMS_MAP.entrySet()) {
            for (var item : entry.getValue()) {
                target.addItem(item);
            }
        }
        this.ITEMS_MAP.clear();
        return true;
    }

    public boolean transfer(StandardInventory target, Item item) {
        if (this.weight + target.weight > target.maxWeight) {
            return false;
        }
        target.addItem(item);
        return true;
    }

    public Item getItemFromName(String name){
        return getITEMS_MAP().get(name).getFirst();
    }



    public Map<String, List<Item>> getITEMS_MAP() {
        return ITEMS_MAP;
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public void setMaxWeight(int maxWeight) {
        this.maxWeight = maxWeight;
    }
}
