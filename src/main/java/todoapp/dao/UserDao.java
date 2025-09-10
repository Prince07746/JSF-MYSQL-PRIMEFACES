package todoapp.dao;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import todoapp.entity.User;

import java.util.Optional;

@Stateless
public class UserDao {

    @PersistenceContext(unitName = "MyPU")
    private EntityManager em;

    public void saveUser(User user){
        em.persist(user);
    }

    public User find(Long id) {
        return em.find(User.class, id);
    }

    public Optional<User> findUserByUserName(String username){
        TypedQuery<User> query = em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class);
        query.setParameter("username", username);
        try {
            return Optional.of(query.getSingleResult());
        } catch (jakarta.persistence.NoResultException e) {
            return Optional.empty();
        }
    }


}
