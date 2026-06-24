//UserDao.java
package repository;

import domain.User;

public interface UserDao {

	int insert(User user);

	User getUser(User user);

	int lastloginUpdate(String id);

	int update(User user);

	int delete(String id);

	

}
