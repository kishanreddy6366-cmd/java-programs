package Day4;
import java.io.FileReader;
import java.io.IOException;
public class checkeduncheckedexample {
    public static void main(String[] args){
        try{
            FileReader reader=new FileReader("data.txt");
            reader.close();
        }catch(IOException e){
            System.out.println("checked exception: file problem.");
        }
        try{
            int result=10/0;
            System.out.println(result);

        }catch(ArithmeticException e){
            System.out.println("unchecked exceptin: division by zero");
        }
    }
}
