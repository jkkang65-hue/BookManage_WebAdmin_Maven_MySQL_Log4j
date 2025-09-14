<%@ page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>대출관리</title>

<script type="text/javascript" src="./js/bookmanage.js"></script>
<script type="text/javascript" src="./js/script.js"></script>
<script src="https://code.jquery.com/jquery-1.12.4.min.js"></script>

<link rel="stylesheet" href="./css/table.css" type="text/css">

<script>

$(document).ready(function() {
	
	// Start of 갯수보기 설정 (3, 5, 10, 20)	
	var cnt = ${paging.recordsPerPage};
	
	initSelectOption(cnt);

	$("#select_count").change(function() {

// 		alert("선택값 : " + $(this).val());
		
		// Javascript style
		// var loc = window.location.pathname;
		
		// jQuery style
		var loc = $(location).attr('pathname');
		
// 		alert("jQuery loc : " + loc + "\n" + "loc.lastIndexOf('/') : " + loc.lastIndexOf('/'));
// 		alert("str : " + loc.substring(loc.lastIndexOf('/')+1));
// 		var pathName = loc.substring(0, loc.pathname.lastIndexOf('/') + 1);
		
// 		alert("window.location.pathname : " + window.location.pathname);		
// 		window.location = 'BookCheckInAdmin?lines=' + $(this).val();
		window.location = loc.substring(loc.lastIndexOf('/')+1) + "?lines=" + $(this).val();

// 		alert("선택값 " + $("#select_count option:selected").val());
// 		alert("$(this).id : " + $(this).attr('id') + "\n" +
// 		"$(this).name : " + $(this).attr('name'));
	});
});

</script>

</head>
<body>

<table border=2 bordercolor=red width=98% align=center>
	<tr>
		<td align=left colspan=3><jsp:include page="menu.jsp"/><br><br></td>
	</tr>
	<tr valign="top">
		<td width=15% align=center>
			<br><br>
			<a href='StatisticsByMemberAdminServlet'>회원별 통계</a><br><br>
			<a href="StatisticsByBookAdminServlet">도서별 통계</a><br><br>
		</td>
		<td width=70% align=center>
			<table width=100%>
				<tr>
					<td align="left" colspan=7><b>회원별통계 (총 ${paging.numberOfRecords} 건)</b></td>
<!-- 					<td align="right"> -->
<!-- 						<input type="button" value="회원추가" onclick="return memberInsertFormServlet();"> -->
<!-- 					</td> -->
					<td align="right">
						<jsp:include page="select_count.jsp"/>					
<!-- 						<select id="select_count" name="select_count_name"> -->
<!-- 							<option value=3>3개 보기</option> -->
<!-- 							<option value=5>5개 보기</option> -->
<!-- 							<option value=10>10개 보기</option> -->
<!-- 							<option value=20>20개 보기</option> -->
<!-- 						</select> -->
					</td>
				</tr>
			</table>		
		    <table width=100% class="table8_12">
				<tr>
					<th align="center"><b>순번</b></th>
					<th align="center"><b>회원코드</b></th>
					<th align="center"><b>성명</b></th>
					<th align="center"><b>도서코드</b></th>
					<th align="center"><b>도서명</b></th>
					<th align="center"><b>출판사</b></th>
					<th align="center"><b>저자</b></th>
					<th align="center"><b>가격</b></th>
					<th align="center"><b>대여일</b></th>
					<th align="center"><b>반납일</b></th>
					<th align="center"><b>연체여부</b></th>

				</tr>
				<c:forEach items="${requestScope.memberList}" var="list" varStatus="index">
					<tr>
<%-- 						<td align="center">${index.count}</td> --%>
					<td align="center">${(paging.currentPageNo - 1) * paging.recordsPerPage + index.count}</td>
						<td align="center">${list.member_code}</td>
						<td align="center">${list.member_name}</td>
						<td align="center">${list.book_code}</td>
						<td align="center">${list.book_name}</td>
						<td align="center">${list.book_made}</td>
						<td align="center">${list.book_author}</td>
						<td align="center"><fmt:formatNumber type="currency" value="${list.book_price}" pattern="###,###" /></td>
						<td align="center">${list.lending_date}</td>
						<td align="center">${list.return_date}</td>
						<td align="center">${list.overdue}</td>

<!-- 						<td align="center"> -->
<%-- 							<input type="button" value="대출" onclick="return bookCheckOutFormServlet('${list.bookCode}');"> --%>
<!-- 						</td> -->
					</tr>
				</c:forEach>
			</table>
			
			<!-- Paging -->
			<table border='0' width='100%'>
				<tr>
					<td>&nbsp;</td>
				</tr>
				<tr>
					<td  align="center">
						<jsp:include page="paging.jsp" flush="true">
							<jsp:param name="servletPath" value="${servletPath}" />
							<jsp:param name="recordsPerPage" value="${paging.recordsPerPage}" />
						    <jsp:param name="firstPageNo" value="${paging.firstPageNo}" />
						    <jsp:param name="prevPageNo" value="${paging.prevPageNo}" />
						    <jsp:param name="startPageNo" value="${paging.startPageNo}" />
						    <jsp:param name="currentPageNo" value="${paging.currentPageNo}" />
						    <jsp:param name="endPageNo" value="${paging.endPageNo}" />
						    <jsp:param name="nextPageNo" value="${paging.nextPageNo}" />
						    <jsp:param name="finalPageNo" value="${paging.finalPageNo}" />
						</jsp:include>
					</td>
				</tr>
			</table>
		</td>
<!-- 		<td width=15% align=center> ADVT </td> </tr> <tr><td align=center colspan=3> <br><br> FOOTER <br><br> </td> -->
		<td width=15% align=center> ADVT </td> </tr> <tr><td align=center colspan=3><br> FOOTER <br></td>
	</tr>
</table>

</body>
</html>