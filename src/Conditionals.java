public class Conditionals {

    void grade(){
        int score=90;

        if (score>=90){
            System.out.println("First class with Distinction");
        }

    }
    //if else condition8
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
    //else if ladder signal
    public void signal() {
        String signal="Pink";

        if (signal=="Red"){
            System.out.println("Stop");
        }
        else if (signal=="Yellow"){
            System.out.println("Ready");
        }
        else if(signal=="Green"){
            System.out.println("Go");
        }
        else {
            System.out.println("Invalid signal");
        }

    }

    //switch case
    void week(){
        int day=3;

        switch (day){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Invalid day");
        }

    }
}
