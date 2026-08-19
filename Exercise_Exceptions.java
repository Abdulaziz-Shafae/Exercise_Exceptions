import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercise_Exceptions {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);


        System.out.println("\n.....................................................");
        System.out.println("Answer 1");

        int num1=0;
        int num2=0;
        try {

            System.out.print("Enter 1st number: ");
            num1 = s.nextInt();
            System.out.print("Enter 2ed number: ");
            num2 = s.nextInt();

            System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
            System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
            System.out.println(num1 + " x " + num2 + " = " + (num1 * num2));
            System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
            System.out.println(num1 + " mod " + num2 + " = " + (num1 % num2));

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        } catch (ArithmeticException o1) {
            System.out.println("# Error # \n" +
                    "cant do this: " + num1 + " / " + num2 +
                    "\nenter number bigger than 0 for number 2");

        } catch (Exception o2) {
            System.out.println("Error # unKnown");
        }

        System.out.println("\n.....................................................");
        System.out.println("Answer 2");

        try {

            System.out.print("Enter a number: ");
            int numMulti = s.nextInt();

            for (int i = 1; i < 11; i++) {
                System.out.println(numMulti + " x " + i + " = " + (numMulti * i));
            }

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        } catch (Exception o1) {
            System.out.println("Error # unKnown");
        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 3");

        try {
            System.out.print("enter the Radius: ");
            double radius = s.nextDouble();

            zero(radius);

            System.out.println("the perimeter is = " + (2 * 3.14 * radius));
            System.out.println("the Area is = " + (3.14 * radius * radius));

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        } catch (Exception o1) {
            System.out.println(o1.getMessage());
        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 4");

        int num;
        int sum = 0;
        int count = 0;

        try {

            System.out.print("enter the count of numbers: ");
            count = s.nextInt();

            zero(count);

            for (int i = 1; i <= count; i++) {
                System.out.print("enter an integer: ");
                num = s.nextInt();
                sum += num;
            }
            double resultAvg = (double) (sum) / (count);
            System.out.println("the average is: " + resultAvg);


        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        } catch (Exception o1) {
            System.out.println(o1.getMessage());
        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 5");

        try {
            System.out.print("enter the 1st number: ");
            int num1st = s.nextInt();

            System.out.print("enter the 2ed number: ");
            int num2ed = s.nextInt();

            System.out.print("enter the 3rd number: ");
            int num3rd = s.nextInt();

            s.nextLine();

            boolean resultA5 = (num1st + num2ed == num3rd);
            System.out.println("the result is: " + resultA5);
        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        } catch (Exception o1) {
            System.out.println("Error # unKnown");
        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 6");

        System.out.print("enter a word: ");
        String word = s.nextLine();
        String reverse = "";
        char temp;
        for (int i = (word.length() - 1); i >= 0; i--) {

            temp = word.charAt(i);
            reverse += temp;

        }

        System.out.println("reverse word is: " + reverse);


        System.out.println("\n.....................................................");
        System.out.println("Answer 7");

        try {
            System.out.print("enter a number: ");
            int oddEven= s.nextInt();

            answer7(oddEven);


        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch ( Exception o1) {
            System.out.println(o1.getMessage());

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 8");

        try {

            System.out.print("enter the temperature in Centigrade: ");
            int centigrade = s.nextInt();

            s.nextLine();

            System.out.println("temperature in Fahrenheit is: " + ((centigrade*1.8)+32) );

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch ( Exception o1) {
            System.out.println("Error # unKnown");

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 9");

        String charat="";

        try {
            System.out.print("enter a string: ");
            charat= s.nextLine();

            System.out.print("enter a number ( 0 - " + (charat.length()-1) + " ): ");
            int at= s.nextInt();
            System.out.println(charat.charAt(at));

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch (StringIndexOutOfBoundsException o1){
            System.out.println("Error # enter number between 0-"+ (charat.length()-1) );

        }catch ( Exception o2) {
            System.out.println("Error # unKnown");

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 10");

        try {
            System.out.print("enter the width: ");
            double width= s.nextDouble();
            System.out.print("enter the height: ");
            double height = s.nextDouble();

            zero(width);
            zero(height);

            System.out.println("the Area is " + width + " * " + height + " = " + (width* height) );

            System.out.println("the perimeter is 2 * (" +  width + " + " + height + ") = " + (2*(width+ height)) );

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch ( Exception o1) {
            System.out.println(o1.getMessage());

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 11");

        try {

            System.out.print("enter the 1st number: ");
            int number1= s.nextInt();
            System.out.print("enter the 2ed number: ");
            int number2= s.nextInt();

            answer11(number1 , number2);

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch ( Exception o1) {
            System.out.println("Error # unKnown");

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 12");

        try {
            System.out.print("enter the seconds: ");
            int seconds=s.nextInt();

            zero(seconds);

            int h =(seconds/3600);
            int m = (seconds%3600)/60;
            int remS = (seconds%3600)%60;
            System.out.print( h + ":" + m + ":" + remS );
        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();
        }catch ( Exception o1) {
            System.out.println(o1.getMessage());

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 13");

        int original=0;
        int last;
        boolean equal= true;
        boolean firstcheck= false;

        try {
            for (int i = 1 ; i<= 4 ; i++){
                System.out.print("enter number " + i + " : ");

                last=original;
                original=s.nextInt();

                if(original!=last && firstcheck) equal=false;

                firstcheck=true;
            }
            answer13(equal);

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch ( Exception o1) {
            System.out.println(o1.getMessage());

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 14");

        try {
            System.out.print("enter a number: ");
            int PN0= s.nextInt();
            answer14(PN0);
        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch ( Exception o1) {
            System.out.println("Error # unKnown");

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 15");

        System.out.println("test data");

        int sumPo=0;
        int sumNeg=0;
        int sumZero= 0;

        int sumNum;

        try {
            do {
                System.out.print("Enter number: -1 for out: ");
                sumNum = s.nextInt();

                if (sumNum > 0) sumPo++;
                else if (sumNum < 0) sumNeg++;
                else sumZero++;

            }while (sumNum != -1);

            System.out.println( sumPo + " positive");
            System.out.println( sumNeg-1 + " negative");
            System.out.println( sumZero + " zero");

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch ( Exception o1) {
            System.out.println(o1.getMessage());

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 16");

        try {
            System.out.print("enter a number: ");
            int numberRI= s.nextInt();

            String numberR= String.valueOf(numberRI);
            String Nreverse="";
            char tempN;
            for(int i = (numberR.length()-1) ; i >= 0 ; i--){

                tempN= numberR.charAt(i);
                Nreverse += tempN;

            }

            System.out.println("reverse number is: " + Nreverse);

        } catch (InputMismatchException o) {
            System.out.println("Error # enter number not a string");
            s.nextLine();

        }catch ( Exception o1) {
            System.out.println("Error # unKnown");

        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 17");

        int smallest=0;
        int largest=0;
        int tempNum;
        boolean check= true;
        boolean firstNum= true;
        int lastNumber=0;
        do{

            try {
                System.out.print("Enter a number ( repeat the number to exit ): ");
                tempNum=s.nextInt();
                if (firstNum){
                    smallest=tempNum;
                    largest = tempNum;
                }
                else if (tempNum>largest) largest = tempNum;
                else if (tempNum<smallest) smallest = tempNum;

                if(!firstNum&&lastNumber==tempNum) check=false;

                lastNumber=tempNum;
                firstNum=false;

            }catch (InputMismatchException o){
                System.out.println("Error # enter number not a string");
                s.nextLine();
            }catch (Exception o1){
                System.out.println("Error # unKnown");
            }

        }while (check);

        if (!firstNum) {
            System.out.println("the large number: " + largest);
            System.out.println("the small number: " + smallest);
        }else {
            System.out.println("no number entered");
        }


        System.out.println("\n.....................................................");
        System.out.println("Answer 18");

        answer18();

    }

    public static void answer7(int oddEven) throws Exception{

        if(oddEven % 2 == 0) throw new Exception("the number is even");
        else throw new Exception("the number is odd");

    }
    public static void answer11(int number1, int number2){

        try {
            if (number1 == number2){

                throw new Exception(number1 +" == " + number2+ "\n"+
                        number1 +" <= " + number2+ "\n"+
                        number1 +" >= " + number2);

            }else {

                if (number1 < number2) {
                    throw new Exception(number1 +" != " + number2+ "\n"+
                            number1 +" < " + number2+ "\n"+
                            number1 +" <= " + number2);

                } else {
                    throw new Exception(number1 +" != " + number2+ "\n"+
                            number1 +" > " + number2+ "\n"+
                            number1 +" >= " + number2);
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public static void answer13(boolean equal) throws Exception {

        if (equal){ throw new Exception("numbers are equal!"); }
        else{ throw new Exception("numbers are not equal!"); }

    }
    public static void answer14(int PN0){

        try {
            if (PN0 > 0) {
                throw new Exception("Number is positive");
            } else if (PN0 < 0) {
                throw new Exception("Number is negative");
            } else {
                throw new Exception("Number is zero");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());

        }
    }
    public static void answer18(){
        Scanner s = new Scanner(System.in);

        try {

            System.out.print("enter a string: ");
            String as=s.nextLine();
            int asNum=0;
            for(int i =0 ; i<as.length() ; i++){
                if (as.charAt(i)=='a') asNum++;
            }

            if (asNum == 0) {
                throw new Exception("There is no A's in the String");

            } else {
                throw new Exception("number of a's: " + asNum);
            }
        }catch (Exception o){
            System.out.println(o.getMessage());
        }
    }
    public static void zero(int number) throws Exception {
        if(number<=0){
            throw new Exception("enter number bigger than 0");
        }
    }
    public static void zero(double number) throws Exception {
        if(number<=0){
            throw new Exception("enter number bigger than 0");
        }
    }


}
