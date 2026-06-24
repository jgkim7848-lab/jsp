//DatabaseBuilder.java
package orm;


import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class DatabaseBuilder {
//	String resource = "org/mybatis/example/mybatis-config.xml";
//	InputStream inputStream = Resources.getResourceAsStream(resource);
//	SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

	private static SqlSessionFactory factory;
	
	private static final String CONFIG = "orm/mybatisConfig.xml";
	
	static {
		//초기화 블록
		try {
			factory = new SqlSessionFactoryBuilder().build(
					Resources.getResourceAsReader(CONFIG)
					//import에서 ibatis가 안적혀있으면 오류남.
					);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}
	
	public static SqlSessionFactory getFactory() {
		return factory;
	}
	
	
	
	
	
	
}







































