$(document).ready(function(){
	
//	$("#selectchoice").change(function(){
//		
//		//alert($("#selectchoice").val())
//		var dropval=$("#selectchoice").val();
//		
//		if($("#selectchoice").val()=='BO Run'){
//			
//			$.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
//			type:"GET",
//			url:"/Payoutprocess/exportExcepFile/spooltime",
//			data:dropval,
//		    catche:false,
//			success:function(data){
//				var spoldetails="";
//				$.each(data,function(key,value){
//					spoldetails+="<option>"+value.spool+"<option>"
//					
//				});
//				
//				$("#splname option").remove();
//				$("#splname").append(spoldetails);
//				
//				//alert('insuc')
//			},
//			error:function(e){
//				
//			}
//		})
//		}
//});

              // Vendor code
/*$("#selectchoice").change(function(){
		
		//alert($("#selectchoice").val())
		var dropval=$("#selectchoice").val();
		
		if($("#selectchoice").val()=='BO Run'){
			
			$.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.Vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
		}
});*/









$("#selectchoice").change(function(){
    var dropval = $("#selectchoice").val();
    
    switch(dropval) {
        case 'BO Run':
            $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
            
            $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
            
        case 'Assignee Attached CPD & ELE_LOAN CASES':
            $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
            
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
        case 'Assignee Attached_CPD & ELE_IPRU':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
            
             case 'Confirmation Required_ELE & CPD LN LO':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
             case 'Confirmation required_Employer Employee':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
             case 'CPD DATA':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
             case 'EFT controls to be implemented at Exception Level':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
             case 'ELE DATA':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
             case 'Exception above ₹1.00 Lakhs checking _CLAIM CASE':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
            case 'Exception above ₹1.00 Lakhs checking_PRODATA':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
                $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
            
            case 'Exception Cordys Report':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            
            break;
            case 'Exception Discrepancy Report.PRODATA':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
            case 'EXCEPTION FINAL REPORT ELE & CPD Cordys':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
             case 'EXCEPTION FINAL REPORT ELE & CPD':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
            
              case 'Medical Charges not deducted':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
            
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
              case 'Servicing of Policies tagged under MWPA':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
              case 'Stamp duty not deducted':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
              case 'UploadSingleExceptionBulkFile':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
               case 'Process confirmation - NPS EXCEPTION':
             $.ajax({
                type: "GET",
                url: "/Payoutprocess/exportExcepFile/spooltime",
                data: dropval,
                cache: false,
                success: function(data) {
                    var spoldetails = "";
                    $.each(data, function(key, value) {
                        spoldetails += "<option>" + value.spool + "<option>";
                    });
                    
                    $("#splname option").remove();
                    $("#splname").append(spoldetails);
                },
                error: function(e) {
                
                }
            });
              $.ajax({    //controller vr use karto ahe mhnun ajax cha use kartat
			type:"GET",
			url:"/Payoutprocess/exportExcepFile/vendor",
			data:dropval,
		    catche:false,
			success:function(data){
				var vendordetails="";
				$.each(data,function(key,value){
					vendordetails+="<option>"+value.vendor+"<option>"
					
				});
				
				$("#vendname option").remove();
				$("#vendname").append(vendordetails);
				
				//alert('insuc')
			},
			error:function(e){
				
			}
		})
            break;
    }
});

//---------------------------------------------------------------------------------------------------------------------------//




//
//    $.ajax({
//        url: "<c:url value='/Exfileupload/fileDetailsJson'/>",
//        type: "GET",
//        dataType: "json",
//
//        success: function (response) {
//
//            var tbody = $("#fileTable tbody");
//            tbody.empty();
//
//            if (response.length === 0) {
//                tbody.append("<tr><td colspan='2'>No Data Found</td></tr>");
//                return;
//            }
//
//            $.each(response, function (index, obj) {
//                tbody.append(
//                    "<tr>" +
//                    "<td>" + obj.fileName + "</td>" +
//                    "<td>" + obj.recordCount + "</td>" +
//                    "</tr>"
//                );
//            });
//        },
//
//        error: function () {
//            alert("Error while fetching file count data");
//        }
//    });





	
});