public class evenornoteven {
    public static void main(String[] args) {

        int randomNumber = 1 + (int)(Math.random() * 100);
        System.out.println("Generated random number between 1-100: " + randomNumber);

        int remainder = randomNumber % 2;
        System.out.println("Remainder when divided by 2 (modulo): " + remainder);

        if (remainder == 0) {
            System.out.println("The number " + randomNumber + " is EVEN");
        } else {
            System.out.println("The number " + randomNumber + " is ODD");
        }
    }
}
