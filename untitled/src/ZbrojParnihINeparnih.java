public class ZbrojParnihINeparnih {
    public static void main(String...args){
        int zbrojParnih=0,zbrojNeparnh=0;
        for(int i=0;i<100;i++){
            if(i%2==0){
                zbrojParnih+=i;
            }
            else{
                zbrojNeparnh+=i;
            }
        }
        System.out.printf("Zbroj parnih je %d,a zbroj neparnih je %d",zbrojParnih,zbrojNeparnh);
    }
}
