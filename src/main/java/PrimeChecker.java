package src.main.java;
 public class PrimeChecker {

    // phương thức kiểm tra số nguyên tố
    public static boolean isPrime(int n) {
        if (n < 2) {   // rẽ nhánh
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {  // vòng lặp
            if (n % i == 0) {  // rẽ nhánh
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int number = 7;
        if (isPrime(number)) {
            System.out.println(number + " la so nguyen to");
        } else {
            System.out.println(number + " khong phai la so nguyen to");
        }
    }
}