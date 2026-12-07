public class Main {
    public static void main(String[] args) {
        DataTypes printDatatypes= new DataTypes();//object creation
        printDatatypes.dataTypes();//method calling

        //Conditionals
        Conditionals obj=new Conditionals();
        obj.grade();//if condition

        Conditionals obj1=new Conditionals();
        obj1.grade1();//if else condition

        Conditionals obj2=new Conditionals();
        obj2.BMIClassifier();//else if ladder

        Conditionals obj3=new Conditionals();
        obj3.signal();//else if ladder signal

        Conditionals obj4=new Conditionals();
        obj4.week();//switch case

        //Loops
        Loops objForLoop=new Loops();
        objForLoop.forLoop();//for loop

        Loops objWhileLoop=new Loops();
        objWhileLoop.whileLoop();//while loop

        Loops objDoWhileLoop=new Loops();
        objDoWhileLoop.doWhileLoop();//do while loop

    }
}