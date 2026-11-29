public class title {
    public static void main(String[] args) {
        String expectedTitle = "Home Page";
        String actualTitle = "Login Page";

        if (actualTitle.equals(expectedTitle)) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL (Expected: " + expectedTitle + ", Actual: " + actualTitle + ")");
        }
    }
}

