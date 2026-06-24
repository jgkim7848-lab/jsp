<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!-- list.jsp -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>게시글 리스트</title>
<style>
table {
	border-collapse: collapse;
	width: 80%;
	margin: 20px auto;
}

th, td {
	border: 1px solid #ccc;
	padding: 8px 12px;
	text-align: center;
}

th {
	background-color: #f2f2f2;
}

h1 {
	text-align: center;
}
</style>
</head>
<body>
	<h1>게시글 리스트 보기</h1>

	<!-- search Line -->
	<div>
		<form action="/brd/list" method="get">
			<select name="type">
				<option value="">Choose</option>
				<option value="t">title</option>
				<option value="w">writer</option>
				<option value="c">contents</option>
				<option value="twc">all</option>
			</select>
			
			<input type="text" name="keyword"placeholder="keyword...">
			
			<input type="hidden" name="pageNo" value="1">
			<input type="hidden" name="qty" value="10">
			<button type="submit">검색</button>
		</form>
	</div>
	
	
	
	<table>
		<tr>
			<th>번호</th>
			<th>제목</th>
			<th>작성자</th>
			<th>등록일</th>
			<th>수정일</th>
		</tr>
		<c:forEach var="board" items="${list}">
			<tr>
				<td>${board.bno}</td>
				<td>
					<a href="/brd/detail?bno=${board.bno }">
						<img alt="" src="/_fileUpload/th_${board.imagefile }">
					</a>
					<a href="/brd/detail?bno=${board.bno}">${board.title}</a>
				</td>
				<td>${board.writer}</td>
				<td>${board.regdate}</td>
				<td>${board.moddate}</td>
			</tr>
		</c:forEach>
	</table>
	${ph }

	<!-- paging line -->
	<div>
		<!-- 이전  11 ~ 20-->
		<c:if test="${ph.prev }">
			<a href="/brd/list?pageNo=${ph.startPage-1 }&qty=${10 }&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}"> < </a>
		</c:if>
		
		<!-- 1~10 -->
		<c:forEach begin="${ph.startPage }" end="${ph.endPage }" var="i">
			<a href="/brd/list?pageNo=${i }&qty=${10}&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}">${i } </a>
		</c:forEach>
		
		<!-- 다음 -->
		<c:if test="${ph.next }">
			<a href="/brd/list?pageNo=${ph.endPage+1 }&qty=${10 }&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}"> > </a>
		</c:if>
	
	</div>

	${ph.totalCount}여개 이하 검색 결과 출토(?)

	
</body>
</html>




















