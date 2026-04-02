package sit707_week2;

public class Main {
    public static void main(String[] args) {
        String officeworksUrl = "https://www.officeworks.com.au/app/identity/create-account";
        String demoUrl = "https://demo.automationtesting.in/Register.html";

        SeleniumOperations.officeworks_registration_page(officeworksUrl);
        SeleniumOperations.demo_registration_page(demoUrl);
    }
}