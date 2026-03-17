public class LargestNubers {
    public static void main(String[] args) {
        int a= 10 , b = 50 , c= 59;

        if(a>= b && a>=c) {
            System.out.println("largest =" +a);
        }

        else if (b>=a && b>= c) {
            System.out.println("largest =" +b);

        }
        else{
            System.out.println("largest =" +c);
        }
    }
}
