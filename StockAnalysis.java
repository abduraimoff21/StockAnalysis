import java.util.ArrayList;

/**
 * This class provides methods to analyze stock price data stored in
 * both a primitive float array and an ArrayList of Float objects.
 * 
 * Tasks:
 * 1. Calculate average price (works on array and ArrayList)
 * 2. Find maximum price (works on array and ArrayList)
 * 3. Count occurrences of a specific price in an array
 * 4. Compute cumulative sum from an ArrayList
 */
public class StockAnalysis {

    /**
     * Calculates the average of stock prices from a float array.
     * 
     * @param prices array of float stock prices (non‑null, at least one element)
     * @return average price as double (for precision)
     */
    public static double calculateAveragePrice(float[] prices) {
        double sum = 0.0;
        for (float price : prices) {
            sum += price;
        }
        return sum / prices.length;
    }

    /**
     * Calculates the average of stock prices from an ArrayList of Float.
     * 
     * @param prices ArrayList of Float stock prices (non‑null, at least one element)
     * @return average price as double
     */
    public static double calculateAveragePrice(ArrayList<Float> prices) {
        double sum = 0.0;
        for (float price : prices) {
            sum += price;
        }
        return sum / prices.size();
    }

    /**
     * Finds the maximum stock price in a float array.
     * 
     * @param prices array of float stock prices (non‑null, at least one element)
     * @return maximum price as float
     */
    public static float findMaximumPrice(float[] prices) {
        float max = prices[0];
        for (float price : prices) {
            if (price > max) {
                max = price;
            }
        }
        return max;
    }

    /**
     * Finds the maximum stock price in an ArrayList of Float.
     * 
     * @param prices ArrayList of Float stock prices (non‑null, at least one element)
     * @return maximum price as float
     */
    public static float findMaximumPrice(ArrayList<Float> prices) {
        float max = prices.get(0);
        for (float price : prices) {
            if (price > max) {
                max = price;
            }
        }
        return max;
    }

    /**
     * Counts how many times a target price appears in a float array.
     * 
     * @param prices array of float stock prices (non‑null)
     * @param target the price to search for
     * @return number of occurrences (int)
     */
    public static int countOccurrences(float[] prices, float target) {
        int count = 0;
        for (float price : prices) {
            // Using direct equality for float is acceptable for this exercise.
            // In real financial applications, consider a tolerance for floating‑point errors.
            if (price == target) {
                count++;
            }
        }
        return count;
    }

    /**
     * Computes the cumulative sum of stock prices from an ArrayList.
     * Cumulative sum at position i = sum of prices[0] through prices[i].
     * 
     * @param prices ArrayList of Float stock prices (non‑null)
     * @return new ArrayList containing the cumulative sum at each index
     */
    public static ArrayList<Float> computeCumulativeSum(ArrayList<Float> prices) {
        ArrayList<Float> cumulative = new ArrayList<>();
        float runningSum = 0.0f;
        for (float price : prices) {
            runningSum += price;
            cumulative.add(runningSum);
        }
        return cumulative;
    }

    /**
     * Main method to demonstrate all functionality with sample data.
     */
    public static void main(String[] args) {
        // Sample stock prices for 10 days (opening prices)
        float[] stockArray = {125.50f, 127.30f, 126.80f, 128.10f, 127.90f,
                               129.00f, 128.50f, 127.80f, 128.20f, 129.30f};
        
        // Convert the same data into an ArrayList (simulating the given parallel data)
        ArrayList<Float> stockList = new ArrayList<>();
        for (float price : stockArray) {
            stockList.add(price);
        }

        // ----- 1. Average price -----
        double avgFromArray = calculateAveragePrice(stockArray);
        double avgFromList = calculateAveragePrice(stockList);
        System.out.printf("Average price (from array)    : %.2f%n", avgFromArray);
        System.out.printf("Average price (from ArrayList): %.2f%n", avgFromList);

        // ----- 2. Maximum price -----
        float maxFromArray = findMaximumPrice(stockArray);
        float maxFromList = findMaximumPrice(stockList);
        System.out.printf("Maximum price (from array)    : %.2f%n", maxFromArray);
        System.out.printf("Maximum price (from ArrayList): %.2f%n", maxFromList);

        // ----- 3. Count occurrences of a specific price -----
        float targetPrice = 127.90f;
        int occurrenceCount = countOccurrences(stockArray, targetPrice);
        System.out.printf("Occurrences of %.2f in array : %d%n", targetPrice, occurrenceCount);

        // ----- 4. Cumulative sum from ArrayList -----
        ArrayList<Float> cumulative = computeCumulativeSum(stockList);
        System.out.println("\nCumulative sum of stock prices (from ArrayList):");
        for (int i = 0; i < cumulative.size(); i++) {
            System.out.printf("Day %2d : %.2f%n", (i+1), cumulative.get(i));
        }
    }
}