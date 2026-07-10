import java.util.Scanner;

public class NajvecaZnamenka {
    public static void main(String...args){
        Scanner in=new Scanner(System.in);
        System.out.print("Unesi broj ");
        int broj=in.nextInt();
        int najvecaZnamenka=broj%10;
        while(broj>0){
            int znamenka=broj%10;
            if(znamenka>najvecaZnamenka){
                najvecaZnamenka=znamenka;
            }
            broj/=10;
        }
        System.out.println("Najveća znamenka  je "+najvecaZnamenka);
    }

}
