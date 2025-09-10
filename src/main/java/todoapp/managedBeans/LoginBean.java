package todoapp.managedBeans;


import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import todoapp.dao.UserDao;
import todoapp.entity.User;

import java.io.Serializable;
import java.util.Optional;

@Named("loginBean")
@SessionScoped
public class LoginBean implements Serializable {

    @Inject
    UserDao userDao;


    private String username;
    private String password;
    private User currentUser;
    private int CountTrial;



    public String login(){

        setCountTrial(getCountTrial()+1);

        Optional<User> user = userDao.findUserByUserName(username);
        boolean isUser = user.isPresent();

        if(!isUser){
            FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"login failed","Failed to login"));
            return null;
        }

        if(!(user.get().getPassword().equals(password))){
            FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"login failed","Failed to login"));
            return null;
        }

        currentUser = user.get();

        setCountTrial(0);
        return "dashboard?faces-redirect=true";
    }


    public String logout(){
        username = null;
        password = null;
        currentUser = null;
        setCountTrial(0);

        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "login?faces-redirect=true";
    }


    public boolean isLoggedIn(){
        return currentUser != null;
    }

    public User getCurrentUser(){
        return currentUser;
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

    public int getCountTrial() {
        return CountTrial;
    }

    public void setCountTrial(int countTrial) {
        CountTrial = countTrial;
    }
}
