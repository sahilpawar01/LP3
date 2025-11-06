#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

// Structure to represent an item
struct Item {
    int weight;
    int value;
};

// Comparator function to sort items by value/weight ratio in descending order
bool compare(Item a, Item b) {
    double r1 = (double)a.value / a.weight;
    double r2 = (double)b.value / b.weight;
    return r1 > r2;
}

// Function to get the maximum total value in the knapsack
double fractionalKnapsack(int W, vector<Item>& items) {
    // Sort items by value/weight ratio
    sort(items.begin(), items.end(), compare);

    double totalValue = 0.0; // Total value in knapsack
    int currentWeight = 0;   // Current weight of knapsack

    cout << "\nItems sorted by value/weight ratio:\n";
    for (auto &item : items) {
        cout << "Value: " << item.value << ", Weight: " << item.weight
             << ", Ratio: " << (double)item.value / item.weight << endl;
    }

    cout << "\nSelected items:\n";
    for (auto& item : items) {
        if (currentWeight + item.weight <= W) {
            // Take the whole item
            currentWeight += item.weight;
            totalValue += item.value;
            cout << " Took full item (Value: " << item.value
                 << ", Weight: " << item.weight << ")\n";
        } else {
            // Take the fraction of the remaining capacity
            int remain = W - currentWeight;
            double fraction = (double)remain / item.weight;
            totalValue += item.value * fraction;
            cout << " Took " << fraction * 100 << "% of item (Value: " << item.value
                 << ", Weight: " << item.weight << ")\n";
            break; // Knapsack is full
        }
    }

    cout << "\nTotal weight used: " << currentWeight << "/" << W << endl;
    return totalValue;
}

int main() {
    // ✅ Inbuilt values
    vector<Item> items = {
        {10, 60},  // weight, value
        {20, 100},
        {30, 120}
    };
    int W = 50; // Knapsack capacity

    cout << "Fractional Knapsack Problem (Greedy Method)\n";
    cout << "-------------------------------------------\n";
    cout << "Knapsack Capacity: " << W << endl;

    double maxValue = fractionalKnapsack(W, items);

    cout << "\n Maximum value in Knapsack = " << maxValue << endl;

    return 0;
}
