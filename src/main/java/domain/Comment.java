//Comment.java
package domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    private int cno;          // 댓글 번호 (PK, auto_increment)
    private int bno;          // 게시글 번호 (FK로 쓰일 수 있음)
    private String writer;    // 작성자
    private String contents;  // 댓글 내용
    private String regdate;   // 등록일
	
     
    
    
    
    
}
