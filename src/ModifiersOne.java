class ModifiersOne {
    public void main(){
        System.out.println("Hello modifier !");
    }
}

/* What is modifier ??
access modifiers are essential tools that define how the members of a class, like variables, methods, and even the class itself,
can be accessed from other parts of our program.
*/


/*

| Access Level  | Same Class | Same Package (Non-Subclass) | Same Package (Subclass) | Different Package (Subclass) | Different Package (Non-Subclass) |
| ------------- | ---------- | --------------------------- | ----------------------- | ---------------------------- | -------------------------------- |
| **private**   | ✅ Yes      | ❌ No                        | ❌ No                    | ❌ No                        | ❌ No                             |
| **default**   | ✅ Yes      | ✅ Yes                       | ✅ Yes                   | ❌ No                        | ❌ No                             |
| **protected** | ✅ Yes      | ✅ Yes                       | ✅ Yes                   | ✅ Yes                       | ❌ No                             |
| **public**    | ✅ Yes      | ✅ Yes                       | ✅ Yes                   | ✅ Yes                       | ✅ Yes                            |


Note: I've checked that when superclass is public and inside the class method is protected at that time you can't use/access them into a different package.

*/


/*
When to Use Each Access Modifier in Real-World Projects
    Private: The idea should be use as restrictive access as possible, so private should be used as much as possible.
    Default (Package-Private): Often used in package-scoped utilities or helper classes.
    Protected: Commonly used in inheritance-based designs like framework extensions.
    Public: This is used for API endpoints, service classes, or utility methods shared across different parts of an application.
*/


/* 🏗 Real Backend Example (Spring Boot Style)

public class UserService {
    private UserRepository userRepository;  // private field
    public User getUser(Long id) {          // public API
        return findUser(id);
    }
    private User findUser(Long id) {        // internal logic
        return userRepository.findById(id);
    }
}
See:
    public → API
    private → internal logic
This is clean architecture.


Production-Level Best Practice (Very Important for You)

Since you're backend-focused:
✔ Always:
    Fields → private
    Methods → public only if needed
    Internal helper methods → private
    Use protected only for inheritance-based design
    Avoid public variables


Real Project Access Strategy (Clean Architecture):

controller  → public methods
service     → public APIs + private helpers
repository  → public interface methods
entity      → private fields
validator   → default access (package internal)

*/


/* 🎯 Interview Trick Question
❓ Is protected accessible in different package?

Answer:
✔ Yes — only in subclass
❌ No — if accessed via object reference
*/