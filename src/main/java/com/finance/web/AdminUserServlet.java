package com.finance.web;

import com.finance.dao.UserDAO;
import com.finance.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/user")
public class AdminUserServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws IOException{
        try{
            if("delete".equals(req.getParameter("action"))){int id=Integer.parseInt(req.getParameter("id"));if(id!=((User)req.getSession().getAttribute("user")).getId())new UserDAO().delete(id);resp.sendRedirect("../admin.jsp?msg=User+deleted");return;}
            User u=new User(0,req.getParameter("name"),req.getParameter("email"),req.getParameter("password"),
                    req.getParameter("role"),"ACTIVE");
            new UserDAO().save(u);
            resp.sendRedirect("../admin.jsp?msg=User+created");
        }catch(Exception e){resp.sendRedirect("../admin.jsp?error=Could+not+create+user");}
    }
}
