import java.util.Scanner;

public class Faktorijel {
    public static void main(String...args){
        int fakt=1;
        Scanner in=new Scanner(System.in);
        System.out.print("Upiši broj: ");
        int broj=in.nextInt();
        for(int i=1;i<broj+1;i++){
            fakt*=i;
        }
        System.out.printf("%d!=%d",broj,fakt);
    }
}
