/*
Problem: Number of Students Unable to Eat Lunch (LeetCode 1700)
Category: Stack & Queue / Queue Simulation & Frequency Optimization
Difficulty: Easy

Description:
The school cafeteria offers circular and square sandwiches at lunch break, referred to by numbers 0 and 1 respectively.
All students stand in a queue. Each student either prefers square or circular sandwiches.
The number of sandwiches in the cafeteria is equal to the number of students. The sandwiches are placed in a stack.
At each step:
- If the student at the front of the queue prefers the sandwich on the top of the stack, they will take it and leave the queue.
- Otherwise, they will leave it and go to the queue's end.
This continues until none of the queue students want to take the top sandwich and are thus unable to eat.
Return the number of students that are unable to eat.

Approach:
Order-Invariant Frequency Counting (Queue Simulation Optimization):
1. Since students rotate in the circular queue indefinitely until someone accepts the top sandwich, the relative order of students does not matter—only the remaining counts of circular (`0`) and square (`1`) preferences matter.
2. Count the total students preferring type `0` and type `1` into `count[2]`.
3. Iterate sequentially through the sandwich stack from top to bottom (`sandwiches[0..n-1]`):
   - If `count[sandwich] == 0`, no remaining student in the entire queue wants the top sandwich -> deadlock reached (`break`).
   - Otherwise, serve one student: decrement `count[sandwich]`.
4. Return `count[0] + count[1]`, the total number of unserved students.

Time Complexity: O(n) where n is the number of students/sandwiches
Space Complexity: O(1) constant auxiliary space (2-element frequency array)
*/

class NumberOfStudentsUnableToEatLunch 
{
    public static int countStudents(int[] students, int[] sandwiches) 
    {
        int[] count = new int[2];

        for (int student : students) 
        {
            count[student]++;
        }

        for (int sandwich : sandwiches) 
        {
            if (count[sandwich] == 0) 
            {
                break;
            }

            count[sandwich]--;
        }

        return count[0] + count[1];
    }

    public static void main(String[] args) 
    {
        int[] students1 = {1, 1, 0, 0};
        int[] sandwiches1 = {0, 1, 0, 1};
        System.out.println("Output 1: " + countStudents(students1, sandwiches1)); // Expected: 0

        int[] students2 = {1, 1, 1, 0, 0, 1};
        int[] sandwiches2 = {1, 0, 0, 0, 1, 1};
        System.out.println("Output 2: " + countStudents(students2, sandwiches2)); // Expected: 3
    }
}
