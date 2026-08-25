package Day4;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class Finally {
    public static void main(String[] args){
        Scanner fileScanner=null;
        try{
            File file=new File("src/Day3/data.txt");
            System.out.println(file.getAbsolutePath());
            fileScanner=new Scanner(file);
            System.out.println("\nfile content:");
            while(fileScanner.hasNext()){
                System.out.println(fileScanner.nextLine());
            }
        }catch(FileNotFoundException e)
        {
            System.out.println("exception"+e);
        }finally{
            if(fileScanner !=null)
            {
                fileScanner.close();
            }
            System.out.println("closed file successfully");
        }
    }

}
