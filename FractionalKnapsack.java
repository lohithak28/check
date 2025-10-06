/**
 * Fractional Knapsack – Greedy by value/weight ratio.
 * T: O(n log n) due to sort.
 */
import java.util.*;
class FractionalKnapsack {
    static class Item {
        int value, weight;
        Item(int v,int w){value=v;weight=w;}
    }
    static double maxValue(Item[] items, int W){
        Arrays.sort(items, (a,b)-> Double.compare((double)b.value/b.weight, (double)a.value/a.weight));
        double value=0; int rem=W;
        for(Item it: items){
            if (rem==0) break;
            if (it.weight <= rem){ value += it.value; rem -= it.weight; }
            else { value += (double)it.value * rem / it.weight; rem = 0; }
        }
        return value;
    }
    public static void main(String[] args){
        Item[] items={ new Item(60,10), new Item(100,20), new Item(120,30) };
        System.out.println(maxValue(items, 50)); // 240.0
    }
}
