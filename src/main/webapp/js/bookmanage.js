function insertBookSave() {
	var form = document.insert_book_form;

	if (!form.bookCode.value) {
		alert("도서코드 입력하세요.");

		form.bookCode.focus();
		
		return false;
	}
	
	if (!form.bookName.value) {
		alert("도서이름을 입력하세요.");
		
		form.bookName.focus();

		return false;
	}
	
	if (!form.bookAuthor.value) {
		alert("저자를 입력하세요.");

		form.bookAuthor.focus();
		
		return false;
	}
	
	if (!form.bookMade.value) {
		alert("출판사를 입력하세요.");

		form.bookMade.focus();
		
		return false;
	}
	
	if (!form.bookPrice.value) {
		alert("가격을 입력하세요.");

		form.bookPrice.focus();
		
		return false;
	}
	
	return true;
}

function updateBookSave() {
	var form = document.update_book_form;

//	if (!update_book_form.bookCode.value) {
//		alert("도서코드 입력하세요.");
//		update_book_form.bookCode.focus();
//		
//		return false;
//	}
	
	if (!form.bookName.value) {
		alert("도서이름을 입력하세요.");
		
		form.bookName.focus();

		return false;
	}
	
	if (!form.bookAuthor.value) {
		alert("저자를 입력하세요.");

		form.bookAuthor.focus();
		
		return false;
	}
	
	if (!form.bookMade.value) {
		alert("출판사를 입력하세요.");

		form.bookMade.focus();
		
		return false;
	}
	
	if (!form.bookPrice.value) {
		alert("가격을 입력하세요.");

		form.bookPrice.focus();
		
		return false;
	}
	
	return true;
}

function bookUpdateFormServlet(bookCode) {

//	alert('bookCode = ' + bookCode);
	
//	document.location.href = "BookUpdateServlet?bookCode=" + bookCode;
//	document.form.action  = "BookUpdateServlet?bookCode=" + bookCode;
//	
//	alert('document.form.action = ' + document.form.action);
//	
//	document.form.submit();
	
	var url = 'BookUpdateFormServlet';
	
	url += '?' + "bookCode=" + bookCode;
	
//	location.href = url;
	
//	alert('url : ' + url);

//	window.open(url, 'update', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	window.open(url, '', 'width=400, height=320, menubar=no, status=no, toolbar=no');
	
	return false;	
}

function bookDeleteFormServlet(bookCode) {

//	alert('memberCode = ' + memberCode);
	
//	document.location.href = "MemberUpdateServlet?memberCode=" + memberCode;
//	document.form.action  = "MemberUpdateServlet?memberCode=" + memberCode;
//	
//	alert('document.form.action = ' + document.form.action);
//	
//	document.form.submit();
	
	if (confirm("삭제하겠습니까?")) {
		
		var url = 'BookDeleteProServlet';
		
		url += '?' + "bookCode=" + bookCode;

//		alert('url : ' + url);
		location.href = url;		
//		
//		window.open(url, '', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	}
	
	return false;	
}

function bookInsertFormServlet() {

	var url = 'BookInsertFormServlet';
	
//	alert('url : ' + url);
	
	// 팝업창 속도를 빠르기 하기 위해서 2번째 인자를 '' 로 한다.
//	window.open(url, 'insert', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	window.open(url, '', 'width=400, height=320, menubar=no, status=no, toolbar=no');
	
	return false;	
}

function bookCheckOutFormServlet(bookCode) {

	var url = 'BookCheckOutFormServlet';
	
	url += '?' + "bookCode=" + bookCode;	
//	location.href = url;	
//	alert('url : ' + url);

//	window.open(url, 'checkout', 'width=400, height=320, menubar=no, status=no, toolbar=no');
	window.open(url, '', 'width=400, height=320, menubar=no, status=no, toolbar=no');
	
	return false;	
}

function bookCheckInFormServlet(bookCode) {

	var url = 'BookCheckInFormServlet';
	
	url += '?' + "bookCode=" + bookCode;	
//	location.href = url;	
//	alert('url : ' + url);

//	window.open(url, 'checkin', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	window.open(url, '', 'width=400, height=320, menubar=no, status=no, toolbar=no');
	
	return false;	
}