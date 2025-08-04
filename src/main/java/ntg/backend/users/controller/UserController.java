package ntg.backend.users.controller;
import java.util.List;
import ntg.backend.users.model.User;
import ntg.backend.users.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

@PostMapping
public String addNewUser(@RequestBody User user) {
    userService.addNewUser(user);
    return "User added successfully";
}

@GetMapping("/{id}")
public User getUserById(@PathVariable int id) {
    return userService.getUserById(id);
}

@GetMapping("/username/{username}")
public User getUserByUsername(@PathVariable String username) {
    return userService.getUserByUsername(username);
}

@PutMapping("/{id}")
public String updateUser(@PathVariable int id, @RequestBody User user) {
    user.setId(id);
    userService.updateUser(user);
    return "User updated successfully";
}

@DeleteMapping("/{id}")
public String deleteUser(@PathVariable int id) {
    userService.deleteUser(id);
    return "User soft-deleted successfully";
}

@GetMapping
public List<User> getAllUsers() {
    return userService.getAllUsers();
}

@PostMapping("/login")
public User login(@RequestParam String username, @RequestParam String password) {
    return userService.login(username, password);
}
}