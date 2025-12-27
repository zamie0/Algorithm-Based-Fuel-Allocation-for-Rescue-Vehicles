# Algorithm-Based Fuel Allocation for Rescue Vehicles

## Overview

This project implements and compares two algorithmic approaches (Dynamic Programming and Greedy Algorithm) to solve the fuel allocation problem for rescue vehicles. The goal is to maximize the total urgency score of rescue operations while respecting fuel capacity constraints.

## Problem Description

In emergency scenarios, rescue vehicles must efficiently allocate fuel to reach multiple locations. Each location requires a specific amount of fuel and has an urgency score indicating the priority of rescue operations. The challenge is to select a subset of locations that:
- Maximizes the total urgency score
- Stays within the available fuel capacity
- Cannot partially select a location (0/1 Knapsack variant)

### Input Data

The project uses 40 real locations from Kelantan, Malaysia, each with:
- **Location Name**: Name of the location (e.g., Kota Bharu, Pasir Mas)
- **Fuel Required**: Amount of fuel (in liters) needed to reach the location
- **Urgency Score**: Priority value for rescue operations at that location

## Algorithms Implemented

### 1. Dynamic Programming (FuelRescueDP.java)

**Approach**: 0/1 Knapsack Problem using Dynamic Programming

**Algorithm**:
- Uses a 2D DP table `dp[i][f]` where `i` is the number of locations considered and `f` is the fuel capacity
- State: `dp[i][f]` represents the maximum urgency score achievable with first `i` locations and fuel capacity `f`
- Recurrence relation:
  ```
  dp[i][f] = max(dp[i-1][f], dp[i-1][f-fuel] + urgency)
  ```
- Backtracking to reconstruct the selected locations

**Time Complexity**: O(n × fuelLimit) where n is the number of locations  
**Space Complexity**: O(n × fuelLimit)

**Advantages**:
- Guaranteed optimal solution
- Finds the best possible urgency score

**Disadvantages**:
- Higher memory usage for large fuel limits
- Slower execution time

### 2. Greedy Algorithm (FuelRescueGreedy.java)

**Approach**: Greedy selection based on efficiency ratio

**Algorithm**:
- Calculates efficiency ratio for each location: `urgency / fuelRequired`
- Sorts locations by efficiency ratio in descending order
- Iteratively selects locations that fit within remaining fuel capacity

**Time Complexity**: O(n log n) for sorting + O(n) for selection = O(n log n)  
**Space Complexity**: O(n) for storing locations

**Advantages**:
- Fast execution time
- Low memory usage
- Simple to implement and understand

**Disadvantages**:
- Does not guarantee optimal solution
- May miss better combinations

## Project Structure

```
Algorithm-Based Fuel Allocation for Rescue Vehicles/
├── FuelRescueDP.java          # Dynamic Programming implementation
├── FuelRescueGreedy.java      # Greedy Algorithm implementation
├── DESIGN AND ANALYSIS OF ALGORITHM GROUP PROJECT.pdf
├── DESIGN AND ANALYSIS OF ALGORITHM GROUP PROJECT SLIDES.pdf
└── README.md                  # This file
```

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Java compiler and runtime environment

### Compilation

Compile the Java files:
```bash
javac FuelRescueDP.java
javac FuelRescueGreedy.java
```

### Execution

Run the Dynamic Programming solution:
```bash
java FuelRescueDP
```

Run the Greedy Algorithm solution:
```bash
java FuelRescueGreedy
```

## Output Format

Both programs output:
1. **Selected Locations**: A table showing all locations selected for rescue operations
   - Location name
   - Fuel required (in liters)
   - Urgency score

2. **Performance Summary**: A summary table containing:
   - Fuel limit used
   - Average execution time (in milliseconds, averaged over 5 runs)
   - Total urgency score achieved
   - Total fuel used

### Example Output

```
Selected Locations:
Location                       Fuel (L)     Urgency   
-------------------------------------------------------------
Gua Musang                     3            100       
...

----------------------------------------------------------------------------------------------
| Fuel Limit     | Average Execution Time (ms) | Total Urgency Score | Total Fuel Used  |
----------------------------------------------------------------------------------------------
| 100            | 0.123456                    | 850                 | 98               |
----------------------------------------------------------------------------------------------
```

## Test Configuration

The programs test the algorithms with three different fuel limits:
- **100 liters**
- **200 liters**
- **300 liters**

Each configuration runs **5 times** to calculate average execution time for performance comparison.

## Algorithm Comparison

| Aspect | Dynamic Programming | Greedy Algorithm |
|--------|-------------------|------------------|
| **Optimality** | ✅ Guaranteed optimal | ❌ May not be optimal |
| **Time Complexity** | O(n × fuelLimit) | O(n log n) |
| **Space Complexity** | O(n × fuelLimit) | O(n) |
| **Execution Speed** | Slower | Faster |
| **Memory Usage** | Higher | Lower |
| **Best Use Case** | When optimal solution is critical | When speed is prioritized |

## Performance Analysis

The Dynamic Programming approach provides optimal solutions at the cost of increased computational time and memory usage. The Greedy algorithm offers a fast heuristic solution that, while not guaranteed to be optimal, often produces good results for this problem domain.

For emergency scenarios where:
- **Optimality is critical**: Use Dynamic Programming
- **Real-time decisions are needed**: Use Greedy Algorithm

## Location Data

The project uses 40 locations from Kelantan, Malaysia including:
- Kota Bharu, Pasir Mas, Tumpat, Bachok
- Tanah Merah, Pasir Puteh, Machang, Kuala Krai
- Gua Musang, Jeli, Rantau Panjang, and many more

Each location has been assigned realistic fuel requirements (1-20 liters) and urgency scores (10-100) for testing purposes.

## Academic Context

This project was developed as part of a Design and Analysis of Algorithms course, demonstrating:
- Implementation of classic optimization algorithms
- Comparison of algorithmic approaches (optimal vs. heuristic)
- Performance analysis and time complexity evaluation
- Real-world application of knapsack problem variants

## Authors

Group Project - Design and Analysis of Algorithms Course

## License

This project is for educational purposes.

