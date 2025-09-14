<%-- <%@ page import="java.util.ArrayList"%> --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>전체 회원정보 조회결과</title>

<script type="text/javascript" src="./js/member_common.js"></script>

<!-------------------------------------------------------------------------------------------------------------->
<!-- jQuery, jQuery-UI, jqGrid, Bootstrap                             -->
<!-- 1. The jQuery library is a prerequisite for all jqSuite products -->
<!-- <script src="./resources/jqgrid_5.1.1/js/jquery-1.11.0.min.js"></script> -->
<script src="./resources/jquery-1.12.4/jquery-1.12.4.js"></script>
<script src="./resources/jquery-ui-1.11.4/jquery-ui.js"></script>

<!-- 2. We support more than 40 localizations -->
<script src="./resources/jqgrid_5.1.1/js/i18n/grid.locale-kr.js"></script>

<!-- 3. This is the Javascript file of jqGrid -->   
<script src="./resources/jqgrid_5.1.1/js/jquery.jqGrid.min.js"></script>
<script src="./resources/bootstrap-3.3.4/dist/js/bootstrap.min.js"></script>

<!-- 4. This is the localization file of the grid controlling messages, labels, etc. -->
<link rel="stylesheet" type="text/css" href="./resources/bootstrap-3.3.4/dist/css/bootstrap.css">

<!-- 5. The link to the CSS that the grid needs -->
<link rel="stylesheet" type="text/css" href="./resources/jqgrid_5.1.1/css/ui.jqgrid-bootstrap.css" />
    


<!-- 6. The link to the CSS that the grid needs -->
<!-- <link rel="stylesheet" type="text/css" href="./resources/jquery-ui-themes-1.12.0/jquery-ui.css" /> -->
<link rel="stylesheet" type="text/css" href="./resources/jquery-ui-1.11.4/jquery-ui.css" />
<!-------------------------------------------------------------------------------------------------------------->


<style>
	.ui-th-column
	{
	  text-align: center;
	  vertical-align: middle;
	}
	
div.centered {
    position: fixed;
    top: 50%;
    left: 50%;
    margin-top: -50px;
    margin-left: -100px;
}
	
	
/* 	th.ui-th-column div { */
/* 	    word-wrap: break-word; /* IE 5.5+ and CSS3 */ */
/* 	    white-space: pre-wrap; /* CSS3 */ */
/* 	    white-space: -moz-pre-wrap; /* Mozilla, since 1999 */ */
/* 	    white-space: -pre-wrap; /* Opera 4-6 */ */
/* 	    white-space: -o-pre-wrap; /* Opera 7 */ */
/* 	    overflow: hidden; */
/* 	    height: auto !important; */
/* 	    vertical-align: middle; */
/* 	}	 */
</style>	
</head>

<!--
$(document).ready(function() {
	
	// Start of 갯수보기 설정 (3, 5, 10, 20)
	initSelectOption();

	$("#select_count").change(function() {

// 		alert("선택값 : " + $(this).val());
		
		// Javascript style
		// var loc = window.location.pathname;
		
		// jQuery style
		var loc = $(location).attr('pathname');
		
//		alert("jQuery loc : " + loc + "\n" + "loc.lastIndexOf('/') : " + loc.lastIndexOf('/'));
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
-->

<!-- 	<script> -->
<!--  		$.jgrid.defaults.width = 780; -->
<!-- 	</script> -->
	
<script>
$(document).ready(function () {

	selRowData = null;
	
//     $("#jqGrid").jqGrid({
	jQuery("#jqGrid").jqGrid(
	{	
    	caption: "도서관리 프로그램 for jQgrid (Ver 1.11a)",
        url: 'LoadMemberJsonGridDataServlet',
        mtype: "POST",
		styleUI : 'Bootstrap',
        datatype: "json",
        colNames: [	'회원코드', '이름', 'E-Mail', '전화번호', '대출횟수' ],
        colModel: [
            { name: 'memberCode', align: 'center', editable: true, edittype: 'text',	
				editoptions:{	size: "11", readonly: "readonly",
								defaultValue: function() {
									return selRowData == null ?	'' : selRowData.memberCode;
								}
				}            
            },
            { name: 'memberName', align: 'center', editable: true, edittype: 'text',
            	editoptions:{	size: 10,
								defaultValue: function() {
									return selRowData == null ?	'' : selRowData.memberName;
								}
            	}
            },
            { name: 'memberEmail', align: 'center', editable: true, edittype: 'text',
            	editoptions:{	size: 20,
								defaultValue: function() {
									return selRowData == null ?	'' : selRowData.memberEmail;
								}
            	}
            },
            { name: 'memberTel', align: 'center', editable: true, edittype: 'text',
            	editoptions:{	size: 13,
								defaultValue: function() {
									return selRowData == null ?	'' : selRowData.memberTel;
								}
            	}
            },
            { name: 'memberLendingCount', align: 'center', editable: true, edittype: 'text',
            	editoptions:{	size: 13, readonly: "readonly",
								defaultValue: function() {
									return selRowData == null ?	'' : selRowData.memberLendingCount;
								}
            	}
            }
        ],
        pager: '#jqGridPager',
		viewrecords: true,
		width: 1000,
        height: 370,
        rowNum: 5,
        rowList: [ 3, 5, 10, 20, 100, 200, 500, 1000 ],		// 한페이지에 보여주는 갯수
        rownumbers:	true,									// row 숫자를 보여줌
		gridComplete: function() {							// 실행완료시 load time가져오기
			var	tm = jQuery("#jqGrid").jqGrid('getGridParam', 'totaltime');
			
			$("#load_time").html("<br><I><font size=-1>Rendered  time  :  " + tm + " ms<font><I>");
		}
    });
	// ---------------------------------------------------------------------------------------------------------
	// End of jQuery("#jqGrid").jqGrid(	
    
    jQuery("#jqGrid").jqGrid('navGrid', '#jqGridPager',
    {
    	edit:false, add:false, del:false, search:false, view:false, refresh:false,
    	edittext: "수정",
    	edittitle: "레코드 수정",
    	addtext: "추가",
    	addtitle: "레코드 추가",
    	viewtext: "조회",
    	viewtitle: "레코드 조회",
    	deltext: "삭제",
    	deltitle: "레코드 삭제",
    	refreshtext: "갱신",
    	refreshtitle: "그리드 갱신"
    },
    { 
// 		url: "./MemberUpdateProServlet",
//     	editCaption: "The Edit Dialog!!!",
//         recreateForm: true,
// 		checkOnUpdate : true,
// 		checkOnSubmit : true,
//         closeAfterEdit: true,
//         errorTextFormat: function (data) {
//             return 'Error: ' + data.responseText
//         }				// edit options, use default
    },
    {},				// add options,
    {},				// del options,
    {},				// search options,
    {},				// refresh options,
    {}				// view options
	);
    
	jQuery("#jqGrid").jqGrid('navButtonAdd', '#jqGridPager',		// Edit form
	{
		id: "edit_grid",
		caption: "수정",
		buttonicon: "ui-icon ui-icon-pencil",						// ui-corner-all 
		onClickButton: editRow,
		position: "last",
		title: "레코드 수정",
		cursor: "pointer"
	});
	
    jQuery("#jqGrid").jqGrid('navButtonAdd', '#jqGridPager', 		// Add form
    {
		id: "add_grid",
		caption: "추가",
		buttonicon: "ui-icon ui-icon-plus",
		onClickButton: addRow,
		position: "last",
		title: "레코드 추가",
		cursor: "pointer"    
    });
    
	jQuery('#jqGrid').jqGrid('navButtonAdd', '#jqGridPager',		// Del form
	{
		id: "del_grid",
		caption: "삭제",
		buttonicon: "ui-icon ui-icon-trash",
		onClickButton: delRow,
		position: "last",
		title: "레코드 삭제",
		cursor: "pointer"
	});
	
	jQuery('#jqGrid').jqGrid('navButtonAdd', '#jqGridPager',		// view form
	{
		id: "view_grid",
		caption: "조회",
		buttonicon: "ui-icon ui-icon-document",
		onClickButton: viewRow,
		position: "last",
		title: "레코드 조회",
		cursor: "pointer"
	});	
	
	jQuery('#jqGrid').jqGrid('navButtonAdd', '#jqGridPager',		// refresh form
	{
		id: "refresh_grid",
		caption: "갱신",
		buttonicon: "ui-icon ui-icon-refresh",
		onClickButton: refreshRow,
		position: "last",
		title: "레코드 갱신",
		cursor: "pointer"
	});	
	
//  	jQuery("#view_jqGrid").insertAfter("#del_grid");
// 	jQuery("#refresh_grid").insertAfter("#view_jqGrid");
// 	jQuery("#refresh_jqGrid").insertAfter("#view_jqGrid");
	
	jQuery("#jqGrid").jqGrid('navSeparatorAdd', '#jqGridPager',
	{
		id: "separator",
		sepclass: "ui-separator",
		sepcontent: "",
		position: "last"
	});		

// 	jQuery("#refresh_jqGrid").removeClass('glyphicon glyphicon-refresh').addClass('ui-icon ui-icon-document');
    
//     $('#jqGrid').navGrid('#jqGridPager',
// 			// the buttons to appear on the toolbar of the grid
// 	{
//     	edit: true, add: true, del: true, search: false, refresh: false, view: false, position: "left", cloneToTop: false },
// 			// options for the Edit Dialog
// 		{
// 			editCaption: "The Edit Dialog",
// 			recreateForm: true,
// 			checkOnUpdate : true,
// 			heckOnSubmit : true,
// 			closeAfterEdit: true,
// 			errorTextFormat: function (data) {
// 				return 'Error: ' + data.responseText
// 			}
// 		},
// 			// options for the Add Dialog
// 		{
// 			closeAfterAdd: true,
// 			recreateForm: true,
// 			errorTextFormat: function (data) {
// 				return 'Error: ' + data.responseText
// 			}
// 		},
//             // options for the Delete Dailog
// 		{
// 			errorTextFormat: function (data) {
// 				return 'Error: ' + data.responseText
// 			}
// 		});

    
	jQuery(".ui-jqgrid-title").replaceWith('<div style="text-align:center; font-size:20px;'	+
			'margin:10px"><span>' +	jQuery(".ui-jqgrid-title").text() +	'</span></div>');
});
	
//end of jQuery().ready()	




</script>
<body bgcolor="white" onload="window.resizeTo(960, 640)">

			    <table id="jqGrid"></table>
			    <div id="jqGridPager"></div>
			    <div id="dialogSelectRow" title="Warning" style="display:none">
					<p>Please select row</p>
				</div>
			    <div id="view_click" title="Warning" style="display:none">
					viewRow() is clicked...
				</div>				
				
				<div id="load_time"></div>
</body>
</html>