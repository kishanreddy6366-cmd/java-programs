package Day4;

public class multiplecatch {
    public static void main(String[] args)
    {
        try{
            int[] number={10,20,30};
            int a= Integer.parseInt("100");
            int b=0;
            System.out.println("the division by"+a/b);
            System.out.println("print the number array"+ number[5]);
        }catch(ArithmeticException e)
        {
            System.out.println("arithmetic exception"+e.getMessage());
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("array out of bound"+e.getMessage());
        }catch(NumberFormatException e)
        {
            System.out.println("arithmetic exception"+e.getMessage());

        }
        System.out.println("program execute successfully");
    }
}
