public abstract class Print_odd_numbers {
    public static void main(String[] args) {
        System.out.print("The odd numbers are : ");
        for(int i = 0 ; i<100 ; i++){
            if(i % 2 != 0){
                System.out.print("Numbers are : " + i);
                System.out.println();
            }
            }
        }
    }

