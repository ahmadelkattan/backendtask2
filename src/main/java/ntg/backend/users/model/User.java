package ntg.backend.users.model;
import lombok.Data;

@Data
public class User {
private int id;
private String firstName;
private String lastName;
private String username;
private String password;
private String email;
private String phoneNumber;
private boolean isDeleted;
}