import java.util.Scanner;

public class CALC{//initcap 1st letter uppercase
    final static char PREDEFINED_CHAR='w';
    private static boolean isCharSame(char character){
            
            return character==PREDEFINED_CHAR ;
    }


        public static void main(String[] args) {
            System.out.println(isCharSame('r'));//only
            Scanner scan=new Scanner(System.in);
            System.out.println("Enter Your Name1:");
            String name1=(scan.next()).toLowerCase();
            System.out.println("Enter Your Name2:");
            String name2=(scan.next()).toLowerCase();

            int name1Len=name1.length(),name2Len=name2.length();
            int commonLettrs=0;
           

        for (int i = 0; i < name1Len; i++) {
            for (int j = 0; j < name2Len; j++) {
                
                if(name1.charAt(i)==name2.charAt(j)){
                    commonLettrs++;
                    break;
                }
      
            }
        }
        float combinedLen=(name1Len+name2Len)/2F,commonPercentage=(commonLettrs/combinedLen)*100F;
        
        if(commonPercentage>=80){
            System.out.println("🔥 Strong connection");
        }else if(commonPercentage>=50){
            System.out.println("😊 Good Connection!");
        }else
             System.out.println("😅 Could work with efforts!");
        System.out.println("Your commmon percentage is:"+commonPercentage);
    }
}