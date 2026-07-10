import java.util.Scanner;

public class Ocjena {
    public static void main(String...args){
        Scanner in=new Scanner(System.in);
        String opisnaOcjena="";
        System.out.print("Unesi brojkom ocjenu od 1 do 5: ");
        int ocjena=in.nextInt();

        switch (ocjena){
            case 1:
                opisnaOcjena="nedovoljan";
                break;
            case 2:
                opisnaOcjena="dovoljan";
                break;
            case 3:
                opisnaOcjena="dobar";
                break;
            case 4:
                opisnaOcjena="vrlodobar";
                break;
            case 5:
                opisnaOcjena="odlican";
                break;

        }
        System.out.println(opisnaOcjena);



    }
}
