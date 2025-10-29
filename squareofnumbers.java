package operators.loops.assignment;


public class squareofnumbers {
    public static void main(String[] args) {
        System.out.println("squareof the number from 555 to 777 is");

        for(int i=555;i<=999;i++){
            if (i%4==0 && i%7==0) {
                int square= i*i;
                System.out.println(square);

                
            }
        }
    }
    
}
