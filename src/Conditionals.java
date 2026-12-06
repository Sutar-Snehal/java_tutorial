public class Conditionals {

    void grade(){
        int score=90;

        if (score>=90){
            System.out.println("First class with Distinction");
        }

    }
    //if else condition
    void grade1(){
        int score=89;

        if (score>=90){
            System.out.println("First class with Distinction");
        }
        else {
            System.out.println("Pass class");
        }

    }

    //if else ladder
    void BMIClassifier(){
        int bmi=20;

        if (bmi<18){
            System.out.println("Underweight");
        }
        else if (bmi<25){
            System.out.println("Normal weight");
        }
        else if (bmi <30){
            System.out.println("Overweight");
        }
    }
}
