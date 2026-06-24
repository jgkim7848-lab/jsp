//CommentController.java
package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Comment;
import service.CommentService;
import service.CommentServiceImpl;


@WebServlet("/cmt/*")
public class CommentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(CommentController.class);

	
	
	private CommentService csv;

    public CommentController() {
        csv = new CommentServiceImpl();
    }


	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		String uri = request.getRequestURI();
		log.info(">>> comment uri >> {}", uri);
		
		String path = uri.substring(uri.lastIndexOf("/")+1);
		
		switch(path) {
		case "post":
			try {
				BufferedReader br = request.getReader();
				
				
				//동기 방식 = request.getParameter("name);  파라미터 객체를 읽어들임
				//비동기방식 > 파일 입출력처럼 읽고 쓰기
				//갖고올때는 request에서 .getReader()이 있으니까 달려있는 body를 읽을수있다.
				JSONParser parser = new JSONParser();
				
				JSONObject jsonobj = (JSONObject)parser.parse(request.getReader());
				log.info(">>>> jsonobj>>{}", jsonobj);
				
				int bno = Integer.parseInt(jsonobj.get("bno").toString());
				String writer = jsonobj.get("writer").toString();
				String contents = jsonobj.get("contents").toString();
				Comment comment = new Comment();
				comment.setBno(bno);
				comment.setWriter(writer);
				comment.setContents(contents);
				int isOk = csv.insert(comment);
				
				log.info(">>> comment insert >>{}", (isOk>0)? "성공" : "실패");
				
				PrintWriter pw = response.getWriter();
				pw.print(isOk);
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		case "list":
			try {
				//bno에 해당하는 리스트를 가져오기 해야됨.
				// /cmt/list?bno=1234번
				int bno = Integer.parseInt(request.getParameter("bno"));
				
				List<Comment> list = csv.getList(bno);
				log.info(">>>> comment List >> {}", list);
				JSONArray jsonArray = new JSONArray();
				for(Comment c : list) {
					JSONObject obj = new JSONObject();
					obj.put("cno", c.getCno());         // 댓글 번호
					obj.put("bno", c.getBno());         // 게시글 번호
					obj.put("writer", c.getWriter());   // 작성자
					obj.put("contents", c.getContents());// 댓글 내용
					obj.put("regdate", c.getRegdate()); // 등록일
					
					jsonArray.add(obj);
				}
				
				log.info(">>>> json array > {}", jsonArray);
				
				//네트워크로 가는 데이터는 String 으로 변환해야 전송이 가능하다.
				
				String jsonData = jsonArray.toJSONString();
				
				PrintWriter pw = response.getWriter();
				
				pw.print(jsonData);
				
				
				
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;
		
		case "modify":
		    try {
		        // 요청 body 읽기
		        BufferedReader br = request.getReader();
		        JSONParser parser = new JSONParser();
		        JSONObject jsonobj = (JSONObject)parser.parse(br);
		        log.info(">>>> jsonobj>>{}", jsonobj);


		        int cno = Integer.parseInt(jsonobj.get("cno").toString());
		        String contents = jsonobj.get("contents").toString();


		        Comment comment = new Comment();
		        comment.setCno(cno);
		        comment.setContents(contents);

		        
		        int isOk = csv.modify(comment);

		        log.info(">>> comment modify >>{}", (isOk>0)? "성공" : "실패");

		        // 결과 응답
		        PrintWriter pw = response.getWriter();
		        pw.print(isOk);

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    break;

		case "delete":
			try {
				
				int cno = Integer.parseInt(request.getParameter("cno"));

				int isOk = csv.delete(cno);
				
				log.info(">>> comment delete >>{}", (isOk>0)? "성공" : "실패");

		        // 결과 응답
		        PrintWriter pw = response.getWriter();
		        pw.print(isOk);
				
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
			
			break;
			
		
		}
		
	}


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
