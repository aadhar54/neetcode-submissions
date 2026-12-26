class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer> stack = new Stack<>();
        int[] result = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {

            int currTemp = temperatures[i];

            // Resolve previous days waiting for a warmer day
            while (!stack.isEmpty() &&
                    currTemp > temperatures[stack.peek()]) {

                int prevIndex = stack.pop();
                result[prevIndex] = i - prevIndex;
            }

            // Current day starts waiting
            stack.push(i);
        }

        return result;
    }
}