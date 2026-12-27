class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        double[][] cars = new double[n][2];

        for(int i = 0; i < n; i++){
            cars[i][0] = position[i];
            cars[i][1] = (target-position[i])/(double)speed[i]; //time to target
        }

        // a and b are now 1D arrays
        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0])); // sort the 2d array desc based on positon

        int fleetCount = 0;
        double timeForNextCar = 0;
        for(double[] car : cars){
            if(car[1] > timeForNextCar){
                fleetCount++;
                timeForNextCar = car[1];
            }
        }

        return fleetCount;
    }
}
