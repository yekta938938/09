public class Main {
    public static void main(String[]args){
        for (int t = -6; t <= 6; t++){

            double x1 = t;
            double y1 = t*t ;
            double x2 = -t;
            double y2 = t*t ;
            double x3 = -t/0.2 ;
            double y3 = t*t/0.4 ;

            System.out.println("t = " + t);
            System.out.println("particle1: [\" + x1 + \",\" + y1 + \"]" );
            System.out.println("Particle 2: [" + x2 + "," + y2 + "]");
            System.out.println("Particle 3: [" + x3 + "," + y3 + "]");
            System.out.println("---------------------------");



        }




    }
}
