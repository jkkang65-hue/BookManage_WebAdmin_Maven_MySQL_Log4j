// 시간 Delay
function delay(gap){ /* gap is in millisecs */ 

	var then, now; 

	then = new Date().getTime(); 

	now = then; 

	while ((now-then) < gap) { 
	    now = new Date().getTime();  // 현재시간을 읽어 함수를 불러들인 시간과의 차를 이용하여 처리 
	} 
}

function editRow() {
	
// 	alert("editRow() is clicked...");
	
	// Get the currently selected row
	var row = jQuery("#jqGrid").jqGrid('getGridParam', 'selrow');
	
	if (row != null)
		jQuery("#jqGrid").jqGrid('editGridRow', row,
		{
			url: "./MemberUpdateProServlet",			// url: "/crud/edit"
			modal: true,
			editData: {},
//			saveData: "Data has been changed! Save Changes?",
			recreateForm: true,
			closeAfterEdit: true,
			reloadAfterSubmit: true,					// 첨엔 false
			checkOnUpdate : true,
			checkOnSubmit : true,
			beforeShowForm: function (form) {
//				alert("###");
				
//				$("#editmod" + jqGrid).addClass("centered");
//				form.closest(".ui-jqdialog").position({
//                    of: window,
//                    my: "center center",
//                    at: "center center"
//                });
//				var grid = $("#jqGrid");
//				//$("#editmod" + grid[0].id).addClass("centered");
//				$("#editmodjqGrid").addClass("centered");
				
//				var grid = $("#jqGrid");
//				
//                // "editmodlist"
//                var dlgDiv = $("#editmod" + grid[0].id);		// jQuery("#jqGrid") = $("#jqGrid")
//                var parentDiv = dlgDiv.parent();
//                var dlgWidth = dlgDiv.width();
//                var parentWidth = parentDiv.width();
//                var dlgHeight = dlgDiv.height();
//                var parentHeight = parentDiv.height();
//                dlgDiv[0].style.top = Math.round((parentHeight-dlgHeight)/2) + "px";
//                dlgDiv[0].style.left = Math.round((parentWidth-dlgWidth)/2) + "px";
                
			},
			afterShowForm: function(form) {
				
				// 대화상자를 화면 중앙에 위치
				form.closest(".ui-jqdialog").position( {
					of: window,
					my: "center center",
					at: "center center"
				});	
				
				$("#memberName").focus();
				
				$("#pData").hide();
				$("#nData").hide();
				
				$('.ui-jqdialog-content td.EditButton').css('text-align','center');
				
				$('#memberCode').attr("readonly", true);
				$('#memberLendingCount').attr("readonly", true);
				
				$('#memberCode').css('width', '80px');
				$('#memberLendingCount').css('width', '30px');
				
				setTimeout(function () {
			        $form.closest(".ui-jqdialog").closest(".ui-jqdialog").position({
			            my: 'center',
			            at: 'center',
			            of: window
			        });
			    }, 50);
			}
//			,			
//			afterSubmit : function(response, postdata) 
//			{
//				var result = eval('(' + response.responseText + ')');
//				var errors = "";
//					
//				if (result.success == false) {
//					for (var i = 0; i < result.message.length; i++) {
//						errors +=  result.message[i] + "<br/>";
//					}
//				}
//				else {
//					jQuery("#dialog").text('Entry has been edited successfully');
//					jQuery("#dialog").dialog( 
//					{	title: 'Success',
//						modal: true,
//						buttons: {"Ok": function()  {
//							jQuery(this).dialog("close");} 
//						}
//					});
//				}
//		        	
//				return [result.success, errors, null];
//			}
		});
	else {
		jQuery("#dialogSelectRow").dialog();
	}
}


function addRow()
{
	// Get the currently selected row
// 	alert("addRow() is clicked...");
	
	jQuery("#jqGrid").jqGrid('editGridRow', 'new',
	{
		url: "./MemberInsertProServlet",			// url: "/crud/add"
		editData : {},
		recreateForm : true,
		beforeShowForm : function(form) {
//			var columnField = $('#tr_memberCode', form).show();
			
			var columnField = $('#tr_msg', form).show();
//			alert('columnField = ' + columnField);
//			$('<tr class="FormData" id="tr_msg"><td class="CaptionTD ui-widget-content"><b>Additional Information:</b></td></tr>').insertAfter(columnField);
			
//			$("#tr_msg").hide();
			$("#tr_memberLendingCount").hide();
			
//			var insTag = " <label for='tr_msg'>중복체크                 </label>";
			var insTag = "<label for='tr_msg'><font color='white'>--</font><font color='white'>이미 사용중인 코드입니다</font></label>";
			
			$(insTag).insertAfter("#memberCode");	
		},
		afterShowForm: function(form) {
			
			// 대화상자를 화면 중앙에 위치
			form.closest(".ui-jqdialog").position( {
				of: window,
				my: "center center",
				at: "center center"
			});	
			
			$("#pData").hide();
			$("#nData").hide();
			
//			var insTag = "<label for='tr_msg'> 중복체크</label>";
//			$(insTag).insertAfter("#memberCode");
						
			$('.ui-jqdialog-content td.EditButton').css('text-align','center');
						
			$('#memberCode').css('width', '80px');
			$('#memberLendingCount').css('width', '30px');
		},					
		closeAfterAdd : true,
		afterSubmit : function(response, postdata) 
		{ 
			//alert("response : " + response);
			
			// response.responseText : {"total":1024,"records":20,"page":"10"}
			// response.responseText 에는 Text 형태로 저장됨
			// JSON.parse 또는 eval()을 사용해서 json 형태로 분리해 내야 함
			console.log("console> response.responseText : " + response.responseText);
			
			// 보안때문에 eval()은 사용하지말것, JSOn.parse를 사용 
			var result = JSON.parse(response.responseText);
			//var result = eval('(' + response.responseText + ')');
			
//			alert("####");
			
			//alert("result.page : " + result.page);			
//			console.log("console> result.page : " + result.page);
//			console.log("console> result.total : " + result.total);
//			console.log("console> result.records : " + result.records);
			console.log("console> result.success : " + result.success);
			console.log("console> result.msg : " + result.msg);
			
			//var result = eval('(' + response.responseText + ')');
			
//		    var myInfo = '<div class="ui-state-highlight ui-corner-all">'+
//		    	'<span class="ui-icon ui-icon-info" ' +
//                'style="float: left; margin-right: .3em;"></span>' +
//                result.msg +
//                '</div>',
//                $infoTr = $("#TblGrid_" + $.jgrid.jqID(this.id) + ">tbody>tr.tinfo"),
//                $infoTd = $infoTr.children("td.topinfo");
//		    
//		    $infoTd.html(myInfo);
//		    $infoTr.show();
			
//			$(".tinfo").empty();
			
			if (result.success == false) {
				console.log("console> 실패하였습니다.");
				
//				$(".tinfo").html(result.msg);
//				
//				var tinfoel = $(".tinfo").show();
//				tinfoel.delay(3000).fadeOut();
//				
				return [result.success, result.msg, ""];
				
//				console.log("console> " + result.msg);
//				alert(result.msg);
			}
			else {		// in success
				console.log("console> " + result.msg);

//				$(".topinfo").html(result.msg);
				$(".tinfo").html(result.msg);				
//				var tinfoel = $(".tinfo").show();
//				console.log("console> tinfoel : " + tinfoel);
				
//				tinfoel.delay(3000).fadeOut();
				
//				delay(3000);
//				setTimeout(function() {
//					var tinfoel = $(".tinfo").show();
//					
//					console.log("console> ### tinfoel : " + tinfoel);
//				}, 3000);
				
				alert("Successs");
				
				return [result.success, "", ""];
			}
				
//			    // display status message to 3 sec only
//			    setTimeout(function () {
//			        $infoTr.slideUp("slow");
//			    }, 3000);				
//			var errors = "";
//				
//			if (result.success == false) {
//				for (var i = 0; i < result.message.length; i++) {
//					errors +=  result.message[i] + "<br/>";
//				}
//			}
//			else {
//               	jQuery("#dialog").text('Entry has been deleted successfully');
//               	jQuery("#dialog").dialog( 
//				{
//					title: 'Success',
//					modal: true,
//					buttons:
//					{
//						"Ok": function() {
//										jQuery(this).dialog("close");
//							  } 
//					}
//				});
//            }
            
			// only used for adding new records
//            var new_id = null;
//            	
//			return [result.success, errors, new_id];
//			console.log("Console> response.status : " + response.status);
			
//			return [result.success, result.msg, ""];		    
//			return [result.success, "", ""];
		},
		reloadAfterSubmit : true			// 첨엔 false
	});
}

function delRow()
{
	// Get the currently selected row
// 	alert("delRow() is clicked...");
	
	// Get the currently selected row
	var row = jQuery("#jqGrid").jqGrid('getGridParam', 'selrow');
	
	// Get the currently selected row
//    var rowids = jQuery("#grid").jqGrid('getGridParam','selarrrow');
//    var	delDatas = "";
    
//    for (var i=0; i<rowids.length; i++) {
//    	var rowdata = jQuery("#grid").jqGrid('getRowData', rowids[i]);
//    	delDatas += rowdata.ipAddress + ",";
//    }
    
	var rowdata = jQuery("#jqGrid").jqGrid('getRowData', row);
	var delDatas = rowdata.memberCode;
	
	console.log("console> delDatas : " + delDatas);
	
    // A pop-up dialog will appear to confirm the selected action
	if (row != null) {
		
		jQuery("#jqGrid").jqGrid('delGridRow', row,
        {
			url: './MemberDeleteProServlet',
			delData: {memberCode: delDatas},	          	
//						recreateForm: true,
//			            beforeShowForm: function(form) {
//			              //change title
//			              ipLists = delDatas.split(",");
//			              var ips = "";
//			              
//			              for (var i=0; i<ipLists.length-1; i++)
//			            	  ips = ips + (i+1) + '. ' + ipLists[i] + '\n';
//			              
//			              //alert("ips : " + ips);
//			              
//			              jQuery(".delmsg").replaceWith('<span style="white-space: pre;">' +
//			            		  'Delete selected record(s)?' + '\n\n' +
//			            			ips + '</span>');
//	            		  
//						  //hide arrows
//			              jQuery('#pData').hide();  
//			              jQuery('#nData').hide();  
//			            },
          				reloadAfterSubmit:true,		// 처음엔 false
          				closeAfterDelete: true,
//          				beforeShowForm : function(form) {
//          					var grid = $("#jqGrid");
//          					
//          					var delDiv = $("#delmod" + grid[0].id);
//          					delDiv.center();
//          				},
          				afterShowForm : function(form) {
          					
          					// 대화상자를 화면 중앙에 위치
          					form.closest(".ui-jqdialog").position( {
          						of: window,
          						my: "center center",
          						at: "center center"
          					});	
          				},
          				afterSubmit : function(response, postdata)
          				{
          					console.log("console> response.responseText : " + response.responseText);
          					
          					// 보안때문에 eval()은 사용하지말것, JSOn.parse를 사용 
          					var result = JSON.parse(response.responseText);

          					alert(result.msg);

          					if (result.success == true) {
          						return [result.success, result.msg, ""];
          					}
          					else
          						return [true, result.msg, ""];
          				}
//          				afterSubmit : function(response, postdata) 
//						{ 
//			                var result = eval('(' + response.responseText + ')');
//							var errors = "";
//							
//			                if (result.success == false) {
//								for (var i = 0; i < result.message.length; i++) {
//									errors +=  result.message[i] + "<br/>";
//								}
//			                }  else {
//			                	jQuery("#dialog").text('Entry has been deleted successfully');
//			                	jQuery("#dialog").dialog( 
//										{	title: 'Success',
//											modal: true,
//											buttons: {"Ok": function()  {
//												jQuery(this).dialog("close");} 
//											}
//										});
//			                }
//		                	// only used for adding new records
//		                	var new_id = null;
//		                	
//							return [result.success, errors, new_id];
//						}
         });
	}
	else
	{
		jQuery("#dialogSelectRow").dialog();
	}
}

/*
function delRow()
{
	// Get the currently selected row
	var row = jQuery("#jqGrid").jqGrid('getGridParam', 'selrow');
	
	// Get the currently selected row
//    var rowids = jQuery("#grid").jqGrid('getGridParam','selarrrow');
//    var	delDatas = "";
    
    for (var i=0; i<rowids.length; i++) {
    	var rowdata = jQuery("#grid").jqGrid('getRowData', rowids[i]);
    	delDatas += rowdata.ipAddress + ",";
    }
    
    // A pop-up dialog will appear to confirm the selected action
	if (rowids != "" ) {
		jQuery("#grid").jqGrid('delGridRow', rowids,
          	{ url: '/IpmsSpringMVC/crud/delete',
						delData: {ipAddress: delDatas},	          	
						recreateForm: true,
			            beforeShowForm: function(form) {
			              //change title
			              ipLists = delDatas.split(",");
			              var ips = "";
			              
			              for (var i=0; i<ipLists.length-1; i++)
			            	  ips = ips + (i+1) + '. ' + ipLists[i] + '\n';
			              
			              //alert("ips : " + ips);
			              
			              jQuery(".delmsg").replaceWith('<span style="white-space: pre;">' +
			            		  'Delete selected record(s)?' + '\n\n' +
			            			ips + '</span>');
	            		  
						  //hide arrows
			              jQuery('#pData').hide();  
			              jQuery('#nData').hide();  
			            },
          				reloadAfterSubmit:true,		// 처음엔 false
          				closeAfterDelete: true,
          				afterSubmit : function(response, postdata) 
						{ 
			                var result = eval('(' + response.responseText + ')');
							var errors = "";
							
			                if (result.success == false) {
								for (var i = 0; i < result.message.length; i++) {
									errors +=  result.message[i] + "<br/>";
								}
			                }  else {
			                	jQuery("#dialog").text('Entry has been deleted successfully');
			                	jQuery("#dialog").dialog( 
										{	title: 'Success',
											modal: true,
											buttons: {"Ok": function()  {
												jQuery(this).dialog("close");} 
											}
										});
			                }
		                	// only used for adding new records
		                	var new_id = null;
		                	
							return [result.success, errors, new_id];
						}
          	});
	}
	else
	{
		jQuery("#dialogSelectRow").dialog();
	}
}
*/

function viewRow()
{
// 	alert("viewRow() is clicked...");
	
	$("#view_click").dialog();
}

function refreshRow()
{
//	alert("refreshRow() is clicked...");
	jQuery('#jqGrid').trigger('reloadGrid');
	
//	jQuery('#jqGrid').jqGrid('clearGridData');
//	jQuery('#jqGrid').jqGrid('setGridParam', {data: dataToLoad});
}

function onKeyUpMemberCode()
{
	alert("onKeyUp() is ocurred...");
}

function myelem (value, options) {

	var el = document.createElement("input");
	
	el.type="text";
	el.value = value;
	
	return el;
}
	 
function myvalue(elem, operation, value)
{

	if(operation === 'get') {

		return $(elem).val();
	}
	else if(operation === 'set') {
	       $('input',elem).val(value);
	}
}

	/*
    var result = eval("("+res.responseText+")");              

    if(result.msg!='fail'){ 

        alert("성공적으로 추가하였습니다."); 

        return true;          

    } else { 

        alert("코드가 중복됩니다."); 

        return false; 

    } 
*/
