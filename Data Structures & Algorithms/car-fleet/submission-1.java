class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        
        int n = position.length;
        List<Pair> carsList = new ArrayList<>();

        for(int i = 0; i < n; i++){
            int p = position[i];
            int s = speed[i];
            double t = (double)(target - p)/s;

            Pair pair = new Pair(p, s, t);
            carsList.add(pair);
        }

        carsList.sort(Comparator.comparing(Pair::getPos).reversed());

        Stack<Double> stack = new Stack<>();

        for(int i = 0; i < carsList.size(); i++){
            Pair car = carsList.get(i);
            if(i == 0){
                stack.push(car.getTimeToTarget());
                continue;
            }

            if(car.getTimeToTarget() > stack.peek()){
                stack.push(car.getTimeToTarget()); // a new fleet is formed
            }
        }

        return stack.size();
    }
}

    class Pair{
        int position;
        int speed;
        double timeToTarget;

        int getPos(){
            return this.position;
        }

        double getTimeToTarget(){
            return this.timeToTarget;
        }

        public Pair(int position, int speed, double timeToTarget){
            this.position=position;
            this.speed=speed;
            this.timeToTarget=timeToTarget;
        }
    }