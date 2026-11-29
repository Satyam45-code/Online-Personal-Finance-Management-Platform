package com.finance.security;
import com.finance.model.User;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebFilter; import jakarta.servlet.http.*;
import java.io.IOException; import java.security.SecureRandom; import java.util.Base64; import java.util.Set;
/** Enforces login, admin roles and synchronizer-token CSRF checks. */
@WebFilter("/*") public class SecurityFilter implements Filter {
 private static final Set<String> PUBLIC=Set.of("/","/index.jsp","/login.jsp","/login","/css/style.css","/favicon.ico"); private final SecureRandom random=new SecureRandom();
 @Override public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain)throws IOException,ServletException {
  HttpServletRequest req=(HttpServletRequest)request; HttpServletResponse resp=(HttpServletResponse)response; String path=req.getRequestURI().substring(req.getContextPath().length()); HttpSession session=req.getSession(false);
  if(session==null && "GET".equalsIgnoreCase(req.getMethod()) && "/login.jsp".equals(path)) session=req.getSession(true);
  if(session!=null){Cookie cookie=new Cookie("JSESSIONID",session.getId());cookie.setHttpOnly(true);cookie.setSecure(req.isSecure());cookie.setPath(req.getContextPath().isEmpty()?"/":req.getContextPath());cookie.setAttribute("SameSite","Lax");resp.addCookie(cookie);}
  resp.setHeader("X-Content-Type-Options","nosniff");resp.setHeader("X-Frame-Options","DENY");resp.setHeader("Referrer-Policy","same-origin");
  if(!PUBLIC.contains(path)){User user=session==null?null:(User)session.getAttribute("user");if(user==null){resp.sendRedirect(req.getContextPath()+"/login.jsp");return;}if((path.startsWith("/admin")||path.equals("/admin.jsp"))&& !"ADMIN".equals(user.getRole())){resp.sendError(403);return;}}
  if("GET".equalsIgnoreCase(req.getMethod())&&session!=null&&session.getAttribute("csrfToken")==null){byte[] b=new byte[32];random.nextBytes(b);session.setAttribute("csrfToken",Base64.getUrlEncoder().withoutPadding().encodeToString(b));}
  if("POST".equalsIgnoreCase(req.getMethod())){String expected=session==null?null:(String)session.getAttribute("csrfToken"),actual=req.getParameter("csrfToken");if(expected==null||actual==null||!java.security.MessageDigest.isEqual(expected.getBytes(java.nio.charset.StandardCharsets.UTF_8),actual.getBytes(java.nio.charset.StandardCharsets.UTF_8))){resp.sendError(403,"Invalid CSRF token");return;}}
  chain.doFilter(request,response);
 }
}
