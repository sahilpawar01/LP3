import java.util.*;

class Item {
    int value, weight;
    Item(int v, int w) {
        value = v;
        weight = w;
    }
}

public class FractionalKnapsack {

    public static double getMaxValue(Item[] items, int capacity) {
        // Sort items by value/weight ratio (descending)
        Arrays.sort(items, (a, b) -> Double.compare(
                (double)b.value / b.weight,
                (double)a.value / a.weight
        ));

        double totalValue = 0.0;
        int currentWeight = 0;

        for (Item item : items) {
            if (currentWeight + item.weight <= capacity) {
                // Take whole item
                totalValue += item.value;
                currentWeight += item.weight;
            } else {
                // Take fractional part
                int remain = capacity - currentWeight;
                totalValue += (double)item.value * ((double)remain / item.weight);
                break;
            }
        }
        return totalValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter value and weight of item " + (i + 1) + ": ");
            int v = sc.nextInt();
            int w = sc.nextInt();
            items[i] = new Item(v, w);
        }

        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();

        double maxValue = getMaxValue(items, capacity);
        System.out.println("\nMaximum value in knapsack = " + maxValue);
    }
}
