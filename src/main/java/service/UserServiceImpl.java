//UserServiceImpl.java
package service;

import org.slf4j.LoggerFactory;

import domain.User;
import repository.UserDao;
import repository.UserDAOImpl;

import org.slf4j.Logger;

public class UserServiceImpl implements UserService {
	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
	
	private UserDao udao;
	
	public UserServiceImpl() {
		udao = new UserDAOImpl();
	}

	@Override
	public int insert(User user) {
		// TODO Auto-generated method stub
		return udao.insert(user);
	}

	@Override
	public User getUser(User user) {
		// TODO Auto-generated method stub
		return udao.getUser(user);
	}

	@Override
	public int lastloginUpdate(String id) {
		// TODO Auto-generated method stub
		return udao.lastloginUpdate(id);
	}

	@Override
	public int update(User user) {
		// TODO Auto-generated method stub
		return udao.update(user);
	}

	@Override
	public int delete(String id) {
		// TODO Auto-generated method stub
		return udao.delete(id);
	}
}
