package handler;

import domain.PagingVO;
import lombok.Getter;
import lombok.ToString;


@Getter
@ToString
public class PagingHandler {
	//db제외 화면에 필요한 정보를 계산해주는곳
	
	//db에서 필요한 객체 Vo는 domain에 넣넣
	//데이터 전달용 DTO   >  domain
	//그 외 화면에서 필요한 처리는 handler 패키지로 저장.
	 
	private int startPage; //현재 페이지 네이션의 시작번호 1
	private int endPage; // 끝번호. 10 20 30....시작페이지는 1 11 21 31이겠제??
	private boolean prev;  //이전 페이지의 존재여부.
	private boolean next; //다음 페이지의 존재여부.
	
	private int realEndPage; //찐막페이지. 근데 이거 진짜 어케암?  게시글 수가 있어야겠네???
	private PagingVO pagingVO; //컨트롤러에서 받아오기.
	private int totalCount;//전체 게시글수 DB에서 검색해오기
	
	public PagingHandler(PagingVO pagingVO, int totalCount) {
		this.pagingVO = pagingVO;
		this.totalCount = totalCount;
		
		this.endPage = (int)Math.ceil((double)pagingVO.getPageNo() / 10)*10;
		this.startPage = this.endPage-9;
		
		//남는값을 버리지않기위해 ceil을 박아야함.
		this.realEndPage = (int)Math.ceil((double)totalCount / pagingVO.getQty());
		//소수점값이 남으면 무조건 한 페이지 더 필요하기때문에 이렇게됬다는데
		
		if(this.realEndPage < this.endPage) {
			this.endPage = this.realEndPage;
		}
		
		//이전과 다음 여부.
		this.prev = this.startPage > 1;
		this.next = this.endPage < this.realEndPage;
	
	}
	

	
	
}
