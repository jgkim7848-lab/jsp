<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!-- detail.jsp -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>게시글 상세보기</title>
<style>
body {
	font-family: Arial, sans-serif;
}

h1 {
	text-align: center;
	margin-top: 30px;
}

table {
	border-collapse: collapse;
	width: 60%;
	margin: 20px auto;
	box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
}

th, td {
	border: 1px solid #ddd;
	padding: 12px;
	text-align: left;
}

th {
	background-color: #f9f9f9;
	width: 25%;
}

td {
	background-color: #fff;
}

.btn {
	display: inline-block;
	margin: 20px auto;
	padding: 10px 20px;
	background-color: #4CAF50;
	color: white;
	text-decoration: none;
	border-radius: 4px;
}

.btn:hover {
	background-color: #45a049;
}

.center {
	text-align: center;
}
</style>
</head>
<body>
	<h1>게시글 상세보기</h1>
	
	<table>
		<img alt="" src="/_fileUpload/${board.imagefile }">
	
		<tr>
			<th>번호</th>
			<td>${board.bno}</td>
		</tr>
		<tr>
			<th>제목</th>
			<td>${board.title}</td>
		</tr>
		<tr>
			<th>작성자</th>
			<td>${board.writer}</td>
		</tr>
		<tr>
			<th>내용</th>
			<td>${board.contents}</td>
		</tr>
		<tr>
			<th>등록일</th>
			<td>${board.regdate}</td>
		</tr>
		<tr>
			<th>수정일</th>
			<td>${board.moddate}</td>
		</tr>
	</table>
	
		
	<button type="">
		<a href="/brd/modify?bno=${board.bno}">수정</a>
	</button>
	<button type="delete">
		<a href="/brd/delete?bno=${board.bno}">삭제</a>
	</button>
	<button type="tolist">
		<a href="/brd/list">리스트로</a>
	</button>
	


	<!-- 
    		수정버튼 클릭시 boardController에서 update case로 이동하게 하고싶도
    		해당 bno의 board 객체를 수정페이지(modify.jsp)로 전달
    		modify.jsp에 화면을 수정할수있게 준비.
    		
    	 -->

	<!-- comment input line -->
	<div>
		<h3>댓글 입력</h3>
		<input type="text" id="cmtWriter" value="${ses.id }"
			placeholder="writer..."> <br>
		<textarea rows="5" cols="30" id="cmtText" placeholder="Add Comment..."></textarea>
		<button type="button" id="cmtAddBtn">post</button>

	</div>



	<hr>
	<!-- comment print line -->
	<div id="commentLine">
		<div>
			<div>cno, bno, writer, regdate</div>
		</div>
		<div>
			<input type="text" value="contents...">
			<button type="button">수정</button>
			<button type="button">삭제</button>
		</div>
	</div>
	
	
	
	<script type="text/javascript">
		const bno = `<c:out value="${board.bno}"/>`;
		const sesid = `<c:out value="${ses.id}"/>`;
	</script>

	<script type="text/javascript" src="/resources/boardDetails_comment.js"></script>
	
	<script type="text/javascript">
		printCommentList(bno);
	</script>
	
</body>
</html>


































