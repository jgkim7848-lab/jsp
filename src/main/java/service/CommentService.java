//CommentService.java
package service;

import domain.Comment;

public interface CommentService {

	int insert(Comment comment);

	java.util.List<Comment> getList(int bno);

	int modify(Comment comment);

	int delete(int cno);
	
}
