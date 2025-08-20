public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        printYearsAndDays(525600);
        printYearsAndDays(1051200);
        printYearsAndDays(561600);
        printYearsAndDays(-5);

    }

    public static void printYearsAndDays(long minutes){
        if(minutes < 0) {
            System.out.println("Invalid Value");
       } else {
            long hours = minutes / 60;
            long days = hours / 24;
            long year = days / 365;
            days = days % 365;
            System.out.println(minutes + " min = " + year + " y and " + days + " d");
       }
    }
    
}
