//BoardController
package controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Board;
import domain.PagingVO;
import handler.PagingHandler;
import net.coobird.thumbnailator.Thumbnails;
import service.BoardService;
import service.BoardServiceImpl;

@WebServlet("/brd/*")
public class BoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	// 로그 객체. > log.info("string객체가 보통 여기 쓰여짐.")
	// String 객체가 아니라 변수명이 나왔으면 좋겠어 하면....?????
	// log.info(">> {}", object)
	private static final Logger log = LoggerFactory.getLogger(BoardController.class);

	// servlet에서 request, response객체를 보내주는 역할을 하는 객체
	// RequestDispatcher 객체란?
	// servlet과 jsp를 오가면서 데이터를 움직임.
	private RequestDispatcher rdp;
	// 어느jsp로갈지 주소를 저장하는 변수 destPage
	private String destPage;

	private BoardService bsv;

	public BoardController() {
		// 생성자
		bsv = new BoardServiceImpl();
	}

	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// get, post 둘다 퉁쳐서 여기서 처리하겠다는 뜻.
		log.info(">>>> BoardController service method in Test");
		System.out.println("Asdgihafoiadfafd");

		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		// 6/18-1
		response.setContentType("text/html; charset=UTF-8");

		String uri = request.getRequestURI();
		log.info(">>>> uri >> {}", uri);

		String path = uri.substring(uri.lastIndexOf("/") + 1);
		log.info(">>>> path >>> {}", path);

		// 6/18-2
		switch (path) {
		case "register":
			destPage = "/board/register.jsp";
			break;

		case "insert":
			try {
//				String title = request.getParameter("title");
//				String writer = request.getParameter("writer");
//				String contents = request.getParameter("contents");
//
//				// db로 등록할 객체
//				// Board board = new Board(title, writer, contents);
//				Board board = new Board();
//				board.setTitle(title);
//				board.setWriter(writer);
//				board.setContents(contents);
				
				
				//위는 첨부파일 없을경우 코드고
				//아래 코드는 첨부파일이 있을경우의 코드
				//이미지 저장 + db저장 둘다 해야되는데
				//파일 업로드시 사용할 물리적인 경로 설정
				String savePath = getServletContext().getRealPath("/_fileUpload");
				File fileDir = new File(savePath);
				//파일객체 생성 완료.
				
				
				log.info(">> fileDir>>{}", fileDir.toString());
				DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
				//실제 저장할 파일 경로
				//파일 저장시 사용할 메모리 공간(넉넉하게 임시로)
				fileItemFactory.setRepository(fileDir);
				fileItemFactory.setSizeThreshold(1024*1024*3);
				
				
				
				
				Board board = new Board(); //DB저장객체
				
				//form태그에서 넘어온 multipart/form-data에 변환을 줄거임.
				//개발자가 다루기 쉽게 변환해주는클래스
				ServletFileUpload fileupload = new ServletFileUpload(fileItemFactory);
				
				List<FileItem> fileItem = fileupload.parseRequest(request);
				//import 중요.  commons에서.
				
				log.info(">>>> list file item >> {}", fileItem);
				
				for(FileItem item : fileItem) {
					log.info(">>> item >> {}", item);
					//title, writer, contents는 우리 입장에선 string임.
					//imagefile => image (file
					//fieldName => form name="";
					switch(item.getFieldName()) {
					
					
					case "title":
						//byte형태로 풀어져서 전송 => 다시 텍스트로 조합 => utf-8로 인코딩해서 조립
						String title = item.getString("UTF-8");
						board.setTitle(title);
					break;
						
					case "writer": 
						board.setWriter(item.getString("UTF-8"));
					break;
					
					case "contents": 
						board.setContents(item.getString("UTF-8"));

					break;
					
					case "imagefile": 
						if(item.getSize() > 0) {
							String fileName = item.getName();
							//파일의 이름은 일반적으로 내부에서 중복확인 혹은 구분을 쉽게하기위해 고유번호를 븉여서 관리함.
							//일반적으로 UUID라고 하긴함. 혹은 시스템의 현재시간을 이용하기도하고
							//
							fileName = System.currentTimeMillis() + "_" + fileName;
							
							log.info(">>>>> fileName >> {}", fileName);
							
							
							//파일객체 생성
							//경로  +파일구분자 + 파일이름.확장자
							//파일구분자(경로기호)  이게 운영체제마다 다름.
							//File.Separator: 파일 경로 기호   운영체제에 맞는 기호를 넣어줌.
							File uploadFile = new File(fileDir + File.separator + fileName);
							log.info(">>>> uploadFile >>{}", uploadFile.toString());
							
							
							//저장
							try {
								item.write(uploadFile);
								board.setImagefile(fileName); //저장경로는 동일
								
								//썸네일 작업
								//list페이지에서 트래픽 과다 사용의 방지를 위한 연결시간 지연방식
								Thumbnails.of(uploadFile).size(75,75).toFile(new File(fileDir + File.separator+ "th_" + fileName));
								
								
								
							} catch (Exception e) {
								// TODO: handle exception
								log.info(">>>> file upload on disk error");
								e.printStackTrace();
							}
							
							
							
						} //item 내부 for 안 switch의 끝자락
					break;
						
						
					}// 내부 for end
				}//
				//11:40:09.255 [http-nio-8099-exec-10] INFO  controller.BoardController - >> fileDir>>C:\web_260315_kim\jsp_workspace\.metadata\.plugins\org.eclipse.wst.server.core\tmp0\wtpwebapps\jsp_project\_fileUpload
				//아마도 이게 실제 파일이 저장되는 위치????
				
				
				
				
				
				// boardservice에게 해당 객체 전달
				int isOk = bsv.insert(board);
				log.info(">>>> insert ()", (isOk == 1) ? "성공" : "실패");

				destPage = "list";

			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;

		case "list":
			try {
				// db에서 전체 리스트를 요청해서 list.jsp 페이지로 전송.
//				List<Board> list = bsv.getList();
//				log.info("테스트");
//				log.info(list.toString());    >>> 이건 paging 없을때 이렇게 걍 한번에 전체 갖고온거임. 임시 주석처리ㅣ.

				PagingVO pagingVO = new PagingVO();

				if(request.getParameter("pageNo") != null) {
					int pageNo = Integer.parseInt(request.getParameter("pageNo"));
					int qty = Integer.parseInt(request.getParameter("qty"));
					String type = request.getParameter("type");
					String keyword = request.getParameter("keyword");
					
					pagingVO = new PagingVO(pageNo, qty, type, keyword);
				}
				
				
				List<Board> list = bsv.getList(pagingVO);

				// totalCount => db에서 미리 꼐산해오기
				int totalCount = bsv.getTotal(pagingVO);

				PagingHandler ph = new PagingHandler(pagingVO, totalCount);
				log.info(">>>> ph >> {} ", ph);

				request.setAttribute("ph", ph);
				request.setAttribute("list", list);
				destPage = "/board/list.jsp";
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;

		case "detail":
		case "modify":
			try {
				int bno = Integer.parseInt(request.getParameter("bno"));
				Board board = bsv.getDetail(bno);
				request.setAttribute("board", board);
				destPage = "/board/" + path + ".jsp";
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;

		case "update":
			try {
				int bno = Integer.parseInt(request.getParameter("bno"));
				String title = request.getParameter("title");
				String contents = request.getParameter("contents");

				Board board = new Board();
				board.setBno(bno);
				board.setTitle(title);
				board.setContents(contents);

				log.info(">>>> update board {}", board);

				int isOk = bsv.update(board);

				log.info(">>>> update ()", (isOk > 0) ? "성공" : "실패");

				// 보낼 페이지 주소
				destPage = "detail?bno=" + bno;

			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;

		case "delete":
			try {
				int bno = Integer.parseInt(request.getParameter("bno"));

				int isOk = bsv.delete(bno);

				destPage = "list";

				// log.info(">>>> delete board {}", board);

			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;

		}
		// 처리가 완료된 응답 객체를 보내기를 하는게
		// RequestDispatcher 응답객체를 전달하는 역할을 함.
		// 어디로??? destPage위치로.
		rdp = request.getRequestDispatcher(destPage);
		rdp.forward(request, response);// 전송

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// jsp에서 method가 get인 놈들 처리하는 영역
		service(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// jsp에서 method가 post인 놈들 처리하는 영역
		service(request, response);
	}

}
