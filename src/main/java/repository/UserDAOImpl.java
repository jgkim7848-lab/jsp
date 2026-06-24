//UserDAOImpl.java
package repository;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.User;
import orm.DatabaseBuilder;
import service.UserServiceImpl;

public class UserDAOImpl implements UserDao {
	private static final Logger log = LoggerFactory.getLogger(UserDAOImpl.class);
	
	private SqlSession sql;
	
	public UserDAOImpl() {
		new DatabaseBuilder();
		sql = DatabaseBuilder.getFactory().openSession();
	}

	@Override
	public int insert(User user) {
		// TODO Auto-generated method stub
		log.info(">>>> insert UdaoImple in");
		int isOk = sql.insert("userMapper.add", user);
		if(isOk>0) {
			sql.commit();
		}
		return isOk;
	}

	@Override
	public User getUser(User user) {
		return sql.selectOne("userMapper.login", user);
	}

	@Override
	public int lastloginUpdate(String id) {
		// TODO Auto-generated method stub
		int isOk = sql.update("userMapper.lastLogin", id);
		if(isOk>0) sql.commit();
		return isOk;
	}

	@Override
	public int update(User user) {
	    int isOk = sql.update("userMapper.update", user);
	    if(isOk > 0) {
	        sql.commit();
	    }
	    return isOk;
	}

	@Override
	public int delete(String id) {

	    int isOk = 0;

	    try {
	        isOk = sql.delete("userMapper.delete", id);
	        sql.commit();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return isOk;
	}
  
}
