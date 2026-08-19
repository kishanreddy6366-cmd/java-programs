package Day2;

public class Studentdata {
        String name;int age;
        Studentdata(String name,int age)
        {
            this.name=name;
            this.age=age;
        }
        public static void main(String[]args){
            Studentdata d1=new Studentdata( "virat" , 25);
            System.out.println("the name of student is:"+d1.name);
            System.out.println("the age of the student is:"+d1.age);

            Studentdata d2=new Studentdata( "sam" , 24);
            System.out.println("student name:"+d2.name);
            System.out.println("student age:"+d2.age);

        }
}
