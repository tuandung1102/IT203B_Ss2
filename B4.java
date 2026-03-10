import java.util.*;
import java.util.function.*;

class User {
    private String username;

    public User() {
        this.username = "default";
    }

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class B4 {
    public static void main(String[] args) {

        List<User> users = Arrays.asList(
                new User("An"),
                new User("Binh"),
                new User("Cuong")
        );

        Function<User, String> getName = User::getUsername;

        Consumer<String> print = System.out::println;

        Supplier<User> createUser = User::new;

        users.stream()
                .map(getName)
                .forEach(print);

        User u = createUser.get();
        System.out.println(u.getUsername());
    }
}