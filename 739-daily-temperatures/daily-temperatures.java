// import java.util.ArrayDeque;
// import java.util.Deque;
// class Solution {
//     public int[] dailyTemperatures(int[] temperatures) {
//         int n = temperatures.length;
//         int[] answer = new int[n];
//         Deque<Integer> s = new ArrayDeque<>();

//         for (int i = 0; i < n; i++) {
//             while (!s.isEmpty() && temperatures[i] > temperatures[s.peek()]) {
//                 int p = s.pop();
//                 answer[p] = i - p;
//             }
//             s.push(i);
//         }
//         return answer;
//     }
// }



// class Solution {
//     public int[] dailyTemperatures(int[] temperatures) {
//         int n = temperatures.length;
//         int[] answer = new int[n];
//         int[] stack = new int[n];
//         int top = -1;

//         for (int i = 0; i < n; i++) {
//             while (top >= 0 && temperatures[i] > temperatures[stack[top]]) {
//                 int idx = stack[top--];
//                 answer[idx] = i - idx;
//             }
//             stack[++top] = i;
//         }

//         return answer;
//     }
// }




class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        int hottest = 0;
        for (int i = n - 1; i >= 0; i--) {
            int currentTemp = temperatures[i];
            
            if (currentTemp >= hottest) {
                hottest = currentTemp;
                continue;
            }

            int days = 1;
            while (temperatures[i + days] <= currentTemp) {
                days += answer[i + days];
            }
            answer[i] = days;
        }

        return answer;
    }
}