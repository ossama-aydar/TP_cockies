import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Acuil")
public class Acuil extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Cookie[] cookies = request.getCookies();
        
        
        String bgcol = null, police = null, livre = null, nombre = null;
        if (cookies != null) {
            for (Cookie c : cookies) {
                switch(c.getName()) {
                    case "bgcol": bgcol = c.getValue(); break;
                    case "police": police = c.getValue(); break;
                    case "livre": livre = c.getValue(); break;
                    case "nombre": nombre = c.getValue(); break;
                }
            }
        }
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body style='" +
            (bgcol != null ? ("background-color:" + bgcol + ";") : "") +
            (police != null ? ("color:" + police + ";") : "") +
            "'>");
        if(livre != null && nombre != null) {
            out.println("<h2 style=\"text-align: center;\">Bienvenue á votre page d'accueil :</h2>");
            out.println("<p style=\"text-align: center;\">Type de livre préféré : " + livre + "</p>");
            out.println("<p style=\"text-align: center;\">Nombre préféré : " + nombre + "</p>");
        } else {
            out.println("<h2 style=\"text-align: center;\">Aucune préférence trouvée.</h2>");
        }
        out.println("<a href='tar.html' style=\"display: block; text-align: center;\" >Retour</a>");
        out.println("</body></html>");
    }
}
