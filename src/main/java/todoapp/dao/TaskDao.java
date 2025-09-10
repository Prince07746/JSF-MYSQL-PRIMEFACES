package todoapp.dao;


import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import todoapp.entity.Task;
import todoapp.entity.User;

import java.util.Collections;
import java.util.List;

@Stateless // Marks this as a stateless EJB, perfect for our DAO
public class TaskDao {

   @PersistenceContext(unitName = "MyPU")
   private EntityManager em;

    public List<Task> findAll() {
        // Uses JPQL (Jakarta Persistence Query Language) to select all tasks
        return em.createQuery("SELECT t FROM Task t", Task.class).getResultList();
    }

    public void save(Task task) {
        // Saves a new task to the database
        em.persist(task);
    }

    public void update(Task task) {
        // Updates an existing task in the database
        em.merge(task);
    }

    public void delete(Task task) {
        // Deletes a task from the database
        // We must merge the task first to make sure it's managed by the EntityManager
        if (em.contains(task)) {
            em.remove(task);
        } else {
            Task managedTask = em.merge(task);
            em.remove(managedTask);
        }
    }

    /**
     * Finds all tasks for a specific user.
     * @param user The user whose tasks to find.
     * @return A list of tasks.
     */
    public List<Task> findByUser(User user) {
        if (user == null || user.getId() == null) {
            return Collections.emptyList(); // Return an empty list if user is not valid
        }
        TypedQuery<Task> query = em.createQuery(
                "SELECT t FROM Task t WHERE t.owner.id = :userId", Task.class);
        query.setParameter("userId", user.getId());
        return query.getResultList();
    }





}
