package Day2;

public class Patternpy {
    public static void main(String[]args){
        int row=5;
        for(int i=1;i<=row;i++){
            for(int s=1;s<=row-i;s++){
                System.out.print(" ");
            }
            for(int j=1;j<=(2*i-1);j++){
                System.out.print("*");
            }
            System.out.println("");

        }
    }
}
