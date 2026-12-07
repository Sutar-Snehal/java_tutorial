public class Loops {
    //for loop
    void forLoop(){
        int i=0;
        for(i=0;i<=5;i++){
            System.out.println(i);
        }
    }
    //while loop
    void whileLoop(){
        int i=10;
        while(i>=1){
            System.out.print(i+" ");
            i--;
        }
    }

    //do while loop
    void doWhileLoop(){
        int i=1;
        do{
            System.out.println(i*2+"");
            i++;
        }while(i<=5);
    }
}
