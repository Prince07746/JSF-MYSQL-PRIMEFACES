package todoapp.managedBeans;


import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import todoapp.dao.UserDao;
import todoapp.entity.User;
import java.io.Serializable;

@Named("registrationBean")
@ViewScoped  // Lives as long as the user is on the registration page.
public class SignUpBean implements Serializable {

    @Inject
    private UserDao userDao;

    private String username;
    private String password;
    private String confirmPassword;


    public String register(){

        FacesContext context =  FacesContext.getCurrentInstance();

        if(!(password.equals(confirmPassword))){
            context.addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"Registration Failed","password should be equal to confirm password"));
            return null;
        }
        if(userDao.findUserByUserName(username).isPresent()){
            context.addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"Registration Failed","username exist try another"));
            return null;
        }

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(password);

        userDao.saveUser(newUser);


        return "registerSuccess?faces-redirect=true";
    }



    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
