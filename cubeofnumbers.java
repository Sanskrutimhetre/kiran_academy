package operators.loops.assignment;

public class cubeofnumbers {
    public static void main(String[] args) {
        System.out.println("cube of the number from 555 to 777 is");

        for(int i=555;i<=999;i++){
            if (i%4==0 && i%7==0) {
                int cube= i*i*i;
                System.out.println(cube);
            }
        }
    }

    
}
