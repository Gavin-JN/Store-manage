import domain.User

public interface userDao {
    boolean insertUser(User user);
    boolean deleteUser(User user)
}