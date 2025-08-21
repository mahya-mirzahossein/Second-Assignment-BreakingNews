package AP;

public class Main {
    public static void main(String[] args) {
        String apiKey = "bc792b2f89364684972886329d03bd48";
        Infrastructure infrastructure = new Infrastructure(apiKey);
        infrastructure.displayNewsList();

    }
}