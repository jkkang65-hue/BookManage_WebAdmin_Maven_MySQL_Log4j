<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!-- <a href='index.jsp'>메인페이지</a>&nbsp;&nbsp; -->
<font size=+2>도서관리 프로그램 (기본형) Ver 1.14 &nbsp;(Programmed by Kang, JulKi,</font>
	<font size=+1> &nbsp;&nbsp;Last updated in 2016-08-22</font><font size=+2>)</font>
<br><br>

<c:choose>
	<c:when test="${sessionScope.memberVO == null}">
		<a href='basic_book_admin.jsp'>기초자료관리</a>&nbsp;&nbsp;
		<a href="book_loan_admin.jsp">도서대출관리</a>&nbsp;&nbsp;
		<a href="book_loan_statistics.jsp">도서대출통계</a>&nbsp;&nbsp;
	</c:when>
	<c:otherwise>
		<a href='Logout'>로그아웃</a>&nbsp;&nbsp;
		<a href="GetLoginMemberInfo">회원정보조회</a>&nbsp;&nbsp;
		<a href="ModifyForm">회원정보 수정</a>&nbsp;&nbsp;
		<a href="RemoveMember">회원 탈퇴</a>&nbsp;&nbsp;
<!-- 		<a href="controller?command=member_remove">회원 탈퇴</a>&nbsp;&nbsp; -->
<%--   <a href="/${initParam.context_root }/controller?command=member_remove">회원 탈퇴</a>&nbsp;&nbsp;  --%>

	</c:otherwise>
</c:choose>

<!-- <a href="GetAllMemberInfo">전체 회원정보 조회</a> -->
<!-- <hr width="700" align="left" noshade="noshade"> -->