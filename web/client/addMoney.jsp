<%-- 
    Document   : addMoney
    Created on : Jun 19, 2023, 10:49:14 PM
    Author     : hieub
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
       


    </head>
    <body>
        <div id="showmon"  style="font-family: 'Roboto', sans-serif; margin-left: 65%; position: relative; z-index: 99999; margin-top: -4%; position: fixed;"class="">
            <div class="card mt-5 p-3" style="	width: 350px; height: 90px;border: none;border-radius: 20px;background-color: #597AFD;">
                <div class="media">
                    <img src="https://imgur.com/3UmlFEf.png" class="mr-3">
                    <div style="" class="media-body">
                        <h6 id="money" style="color: #E5F3FF;" class="mt-2 mb-0">You have received</h6>
                        <small id="datem" style="color: #B2C9FF;" class="text">Mar 20,2020</small>
                    </div>
                </div>
            </div>
        </div>
        <script>
            // var adm = document.getElementById("adm").value;
            var money = document.getElementById("money");
            var datem = document.getElementById("datem");
            var currentdate = new Date();
            var datetime = currentdate.getDate() + "/"
                    + (currentdate.getMonth() + 1) + "/"
                    + currentdate.getFullYear() + " @ "
                    + currentdate.getHours() + ":"
                    + currentdate.getMinutes() + ":";
            money.innerHTML = "Nạp thành công 300000 vnđ";
            datem.innerHTML = currentdate;
            var showmon = document.getElementById("showmon");
            setTimeout(function (){
                showmon.setAttribute("hidden");
            },3000);
        </script>
    </body>

</html>
