public class marsweight {
    static float earthWeightStudent;
    static float marsGravityRatioStudent;
    static double marsWeightStudent;
    static int marsWeightIntStudent;
    static char marsWeightCharStudent;
    static int mathResultStudent;

    public static void main(String[] args) {

        earthWeightStudent = 70.0f;
        marsGravityRatioStudent = 0.38f;

        System.out.println("My Earth weight (float): " + earthWeightStudent + " kg");

        marsWeightStudent = earthWeightStudent * marsGravityRatioStudent;

        System.out.println("My Mars weight (double, 4 decimal places): " +
                String.format("%.4f", marsWeightStudent) + " kg");

        marsWeightIntStudent = (int) marsWeightStudent;
        System.out.println("Mars weight cast to int: " + marsWeightIntStudent);

        marsWeightCharStudent = (char) marsWeightIntStudent;
        System.out.println("Mars weight cast to char: " + marsWeightCharStudent);

        mathResultStudent = marsWeightCharStudent + 10;
        System.out.println("Char value + 10 = " + mathResultStudent);
    }
}
