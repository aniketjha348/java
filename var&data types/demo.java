public class demo {
    public static void main(String[] args) {
      //Intergers --> byte, short, int, long
      // Binarry(2), octa(8), hexadecimal(16) number system
      //byte b = 5;
      //byte b = 0b101; //binnary
      //byte b = 07; // 0-7 --> octal
      byte b = 0XA; // hexadecimal (0-15) ---> 0-9, A,B,C,D,E,F
      short s = 10;
      int i = 4000;
      int l = 10000;

      //real numbers
      float f = 10.5_4f; //single precision
      //double d = 23.0987; //double precision
      double d = 6.022e23; //6.022 + 10^23
      
      //charcters
      char c = 'a'; // 'a' ---> integer --> binary --> store

      //boolean
      boolean bool = false;

    
      System.out.println("Integer values --->" + b + "," + s + "," + i +"," + l);
      System.out.println("flaoating values --->" + f + ", "+ d);
      System.out.println("char values --->" + c );
      System.out.println("boolean values --->" + bool);   
    }

}   


