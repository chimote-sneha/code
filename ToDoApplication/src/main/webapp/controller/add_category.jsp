<%@ page import="dao.CategoryDAO" %>
<jsp:useBean id="category" class="entity.Category" />
<jsp:setProperty property="*" name="category" />

<%
if(request.getMethod().equalsIgnoreCase("POST")){
    try {
        if (CategoryDAO.save(category)) {
%>
            <script>
                window.alert("Category saved successfully...");
                window.location.href="../add_category.jsp";
            </script>
<%
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
} else {
    response.sendRedirect("../error.jsp");
}
%>
