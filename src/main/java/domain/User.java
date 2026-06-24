//User.java
package domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor 
public class User {
    private String id;        // varchar(100) not null
    private String pw;        // varchar(100) not null
    private String email;     // varchar(100) not null
    private String phone;     // varchar(100)
    private String regdate;    // datetime default now()
    private String lastlogin;  // datetime default now()
	
    
    
    public User(String id, String pw) {
		super();
		this.id = id;
		this.pw = pw;
	}
    
    
}












