public class Operators {
    int a=10;
    int b=20;
    int x=10;

    void arithOperations(){
        System.out.println("Addition: "+(a+b));
        System.out.println("Subtraction: "+(a-b));
        System.out.println("Multiplication: "+(a*b));
        System.out.println("Division: "+(a/b));
        System.out.println("Modulus: "+(a%b));
    }

    void relationalOp(){
        System.out.println("Equal to: "+(a==b));// comparison operator
        System.out.println("Not Equal to: "+(a!=b));// not equal to operator
        System.out.println("Greater than: "+(a>b));// greater than operator
        System.out.println("Less than: "+(a<b));// less than operator
        System.out.println("Greater than or equal to: "+(a>=b));// greater than or equal to operator
        System.out.println("Less than or equal to: "+(a<=b));// less than or equal to operator
    }

    void logicalOperator(){
        System.out.println("Logical AND: "+(a>5 && b>15));// logical AND operator
        System.out.println("Logical OR: "+(a>5 || b<15));// logical OR operator
        System.out.println("Logical NOT: "+!(a>b));// logical NOT operator

        System.out.println(true && true);
        System.out.println(true && false);
        System.out.println(false && true);
        System.out.println(false && false);

        System.out.println(true || true);
        System.out.println(true || false);
        System.out.println(false || true);
        System.out.println(false || false);
    }

    void assignmentOperator(){

        System.out.println(x);
        System.out.println(++x);
        System.out.println(--x);
        System.out.println(x++);
        System.out.println(x--);
        System.out.println(x);
        System.out.println("Assignment Operator: "+(x+=10));
        System.out.println("Assignment Operator: "+(x-=5));
        System.out.println("Assignment Operator: "+(x*=5));
        System.out.println("Assignment Operator: "+(x/=5));
        System.out.println("Assignment Operator: "+(x%=5));
    }

    void checkLogicalNot(){
        String name="Snehal";
        int i=6;
        if (!(i==5) && name=="Snehal"){
            System.out.println("This is my name");
        }
    }
}
