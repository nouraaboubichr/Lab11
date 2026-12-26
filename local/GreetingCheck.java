import com.example.demo.GreetingMessages;

public class GreetingCheck {
    public static void main(String[] args) {
        if (!GreetingMessages.hello().equals("Bonjour depuis Spring Boot!")) throw new AssertionError("hello");
        System.out.println("PASS : message /hello");
        if (!GreetingMessages.greet("Salut").equals("Salut depuis Spring Boot!")) throw new AssertionError("greet");
        System.out.println("PASS : GREETING=Salut");
    }
}
