package todoapp.managedBeans;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named // Makes this class a "Managed Bean" that JSF can see.
@RequestScoped // This bean lives for only one HTTP request-response cycle.
public class GreeterBean {  // the name here will be found by our JSF using small letter at first "greeterBean"

    // Notepad #1: To store the user's name from the form.
    private String name;


    // Notepad #2: To store the final greeting message.
    private String message;

    // Task: The action to perform when the button is clicked.
    public void createGreeting() {
        message = "Hello, " + name + "!";
    }

    // --- Getters and Setters ---
    // These are crucial! JSF needs them to read and write to the "notepads".

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}