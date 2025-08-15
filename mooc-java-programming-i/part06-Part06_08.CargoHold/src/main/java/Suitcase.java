
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author mahmoud
 */
public class Suitcase {

    private int maxWeight;
    private int currWeight;
    private ArrayList<Item> items;

    public Suitcase(int maxWeight) {
        this.maxWeight = maxWeight;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (!items.contains(item) && item.getWeight() + currWeight <= maxWeight) {
            items.add(item);
            currWeight += item.getWeight();
        }
    }

    public int totalWeight() {
        return currWeight;
    }

    public void printItems() {
        for (Item item : items) {
            System.out.println(item);
        }
    }

    public Item heaviestItem() {
        if (items.isEmpty()) {
            return null;
        }

        Item heaviest = items.get(0);

        for (Item item : items) {
            if (item.getWeight() > heaviest.getWeight()) {
                heaviest = item;
            }
        }
        return heaviest;
    }

    @Override
    public String toString() {
        if (items.size() == 0) {
            return "no items (0 kg)";
        }
        if (items.size() == 1) {
            return items.size() + " item (" + currWeight + " kg)";
        }

        return items.size() + " items (" + currWeight + " kg)";
    }

}
