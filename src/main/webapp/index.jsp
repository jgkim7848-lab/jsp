<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- index.jsp -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>이게되는거냐진짜</h1>
	
	<a href="/brd/register">글쓰기</a>
	<a href="/brd/list">리스트보기</a>
	
	<a href="/user/register">회원가입</a>

	
	
	<c:if test="${ses.id eq null}">
		<a href="/user/login">로그인</a>
	</c:if>
	
	<br>
	
	
	<c:if test="${ses.id ne null}">
		welcom!! ${ses.id}님!! 마지막 접속일: (${ses.lastlogin })
		<br>
		<a href="/user/logout">로그아웃</a>
		<a href="/user/modify">회원정보수정 및 회원탈퇴</a>
	</c:if>
	
	
	<script type="text/javascript">
		const login_msg = `<c:out value="${param.login_msg}"></c:out>`;
		if(login_msg =='notUser'){
			alert('로그인 정보가 일치하지않습니다.');
			location.href="/"
		}
	</script>
</body>
</html>