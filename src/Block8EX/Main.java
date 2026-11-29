package Block8EX;

public class Main {
    public static void main(String[] args) {
        System.out.println(getDriverName(Browser.CHROME)); // Prints: chromedriver
    }

    // Put the new method right here inside Main!
    public static String getDriverName(Browser browser) {
        return switch (browser) {
            case CHROME -> "chromedriver";
            case FIREFOX -> "geckodriver";
            case EDGE -> "msedgedriver";
        };
    }
}


