<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%-- param.currentPageNo = ${param.currentPageNo} --%>
<!-- <br> -->
<%-- firstPageNo = ${param.firstPageNo} --%>
<!-- <br> -->
<%-- servletPath = ${servletPath} --%>
<!-- <br>   -->

<div class="container">
	<ul class="pagination pagination-lg">

<c:if test="${param.currentPageNo ne param.firstPageNo}">
		<li class="page-item">
		    <a class="page-link" href="javascript:goPage('${servletPath}', ${param.prevPageNo}, ${param.recordsPerPage})">&laquo;</a>
		</li>
</c:if>		


<c:forEach var="i" begin="${param.startPageNo}" end="${param.endPageNo}" step="1">
	<c:choose>
		<c:when test="${i eq param.currentPageNo}">
			<li class="page-item active">
<%-- 				<a class="page-link" href="javascript:goPage('${servletPath}', ${i}, ${param.recordsPerPage})">${i}</a> --%>
				<a class="page-link" href="#">${i}</a>
			</li>
		</c:when>
		<c:otherwise>
			<li class="page-item">
				<a class="page-link" href="javascript:goPage('${servletPath}', ${i}, ${param.recordsPerPage})">${i}</a>
		</c:otherwise>
	</c:choose>
</c:forEach>		

<c:if test="${param.currentPageNo ne param.finalPageNo}">
		<li class="page-item">
			<a class="page-link" href="javascript:goPage('${servletPath}', ${param.nextPageNo}, ${param.recordsPerPage})">&raquo;</a>
		</li>
</c:if>

	</ul>
</div>




<!-- <div class="paginate"> -->

<%-- 	<c:if test="${param.currentPageNo ne param.firstPageNo}"> --%>
<%--     	<a href="javascript:goPage('${servletPath}', ${param.prevPageNo}, ${param.recordsPerPage})" class="prev">이전</a> --%>
<%-- 	</c:if> --%>
	
<!--     <span> -->
<%--         <c:forEach var="i" begin="${param.startPageNo}" end="${param.endPageNo}" step="1"> --%>
<%--             <c:choose> --%>
<%--                 <c:when test="${i eq param.currentPageNo}"> --%>
<%-- 					<b><font size=+1><a href="javascript:goPage('${servletPath}', ${i}, ${param.recordsPerPage})" class="choice">${i}</a></font></b> --%>
<%--                 </c:when> --%>
<%--                 <c:otherwise> --%>
<%--                 	<a href="javascript:goPage('${servletPath}', ${i}, ${param.recordsPerPage})">${i}</a> --%>
<%--                 </c:otherwise> --%>
<%--             </c:choose> --%>
<%--         </c:forEach> --%>
<!--     </span> -->
    
<%-- 	<c:if test="${param.currentPageNo ne param.finalPageNo}"> --%>
<%-- 	    <a href="javascript:goPage('${servletPath}', ${param.nextPageNo}, ${param.recordsPerPage})" class="next">다음</a> --%>
<%-- 	</c:if> --%>
<!-- </div> -->

