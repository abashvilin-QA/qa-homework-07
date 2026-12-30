public class StatusCheck {
    public static void main(String[] args) {
        int status = 403;

        switch (status) {
            case 200 -> System.out.println("OK");
            case 404 -> System.out.println("Not Found");
            case 500 -> System.out.println("Internal Server Error");
            case 403 -> System.out.println("Forbidden");
            default -> System.out.println("Another status");
            }
    }
}
