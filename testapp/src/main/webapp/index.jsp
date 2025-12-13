<%@page import="utility.JSPUtil"%>
<%@page import="jakarta.persistence.EntityManagerFactory"%>

<html>
<head>
<%@include file="__bootstrap_link.jsp"%>

<style>
.form-container{
    width: 50%;
    min-height: 30vh;
    box-shadow: 10px 10px 10px 10px grey;
}
.h1 {
    color: blue;
    font-weight: bold;
    justify-content: center;
    align-items: center;
}
.h2 {
    color: #92a8d1;
    font-weight: bold;
    justify-content: center;
    align-items: center;
}
</style>

</head>



<body>
<% EntityManagerFactory factory = JSPUtil.getFactory(); %>
    <div class="container d-flex justify-content-center align-items-center">
        <div class="form-container">
            <div class="form-header d-flex justify-content-center align-items-center">
                <h2 class="h1">TO-Do Application</h2>
            </div>

            <div class="form-header d-flex justify-content-center align-items-center">
                <h4 class="h2">Sign-In</h4>
            </div>

            <form action="controller/admin_login.jsp" method="post" class="p-3">
                <div class="form-group">
                    <input type="email" name="email" class="form-control" placeholder="Enter email id"/>
                </div>
                <div class="form-group">
                    <input type="password" name="password" class="form-control" placeholder="Enter password"/>
                </div>                        
                <div class="mt-2 d-flex justify-content-center">
                    <button type="submit" class="btn btn-secondary text-white">Submit</button>
                </div>
            </form>

        </div>
    </div>
</body>
</html>
