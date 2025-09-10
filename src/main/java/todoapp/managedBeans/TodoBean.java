package todoapp.managedBeans;


import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import todoapp.dao.TaskDao;
import todoapp.dao.UserDao;
import todoapp.entity.Task;
import todoapp.entity.User;

import java.io.Serializable;
import java.util.List;

@Named("todoBean")
@ViewScoped
public class TodoBean implements Serializable {

    private List<Task> tasks;
    private String newTask;


    @Inject
    private TaskDao taskDao;

    @Inject
    private LoginBean loginBean;  // Inject the session-scoped LoginBean

    @Inject
    private UserDao userDAO; // We need this to call the find method



    @PostConstruct
    public void init() {
        // Load tasks for the currently logged-in user
        tasks = taskDao.findByUser(loginBean.getCurrentUser());
    }

    public void addNewTask(){
        if(newTask != null && !newTask.isEmpty()){
            User loggeduser = userDAO.find(loginBean.getCurrentUser().getId());
            Task task = new Task(newTask);
            task.setOwner(loggeduser);
            taskDao.save(task);
            tasks = taskDao.findByUser(loginBean.getCurrentUser());
        }
    }

    public void updateTask(Task task){
       taskDao.update(task);
    }

    public void deleteTask(Task task){
        taskDao.delete(task);
        tasks = taskDao.findAll();
    }


    // --- Getters and Setters ---

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public String getNewTask() {
        return newTask;
    }

    public void setNewTask(String newTask) {
        this.newTask = newTask;
    }


}
