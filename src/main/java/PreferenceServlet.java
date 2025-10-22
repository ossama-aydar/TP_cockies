import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/PreferenceServlet")
public class PreferenceServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if cookies exist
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

        // If all preferences exist, show the page with preferences applied
        if(bgcol != null && police != null && livre != null && nombre != null) {
            out.println("<html><body style='background-color:" + bgcol + "; color:" + police + ";'>");
            out.println("<h2>Bienvenue ! Voici vos préférences :</h2>");
            out.println("<p>Type de livre préféré : " + livre + "</p>");
            out.println("<p>Nombre préféré : " + nombre + "</p>");
            out.println("<a href='tar.html'>Acuil</a>");
            out.println("</body></html>");
        } else {
            // If no preferences, show the form
            showForm(out);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    // Get form data
    String bgcol = request.getParameter("bgcol");
    String police = request.getParameter("police");
    String livre = request.getParameter("livre");
    String nombre = request.getParameter("nombre");

    // Save preferences in cookies (7 days)
    Cookie c1 = new Cookie("bgcol", bgcol);
    Cookie c2 = new Cookie("police", police);
    Cookie c3 = new Cookie("livre", livre);
    Cookie c4 = new Cookie("nombre", nombre);
    c1.setMaxAge(7*24*60*60);
    c2.setMaxAge(7*24*60*60);
    c3.setMaxAge(7*24*60*60);
    c4.setMaxAge(7*24*60*60);
    response.addCookie(c1);
    response.addCookie(c2);
    response.addCookie(c3);
    response.addCookie(c4);

    // Redirect to tar.html to show preferences
    response.sendRedirect("tar.html");
    }

    private void showForm(PrintWriter out) {
    out.println("<html><body>");
    out.println("<form method='POST' action='PreferenceServlet'>");
    out.println("<h1 align='center'>Nouveau Utilisateur</h1>");
    out.println("<table align='center'>");
    out.println("<tr><td>Couleur de fond preferee</td><td>");
    out.println("<select name='bgcol'>");
    out.println("<option value='yellow'>yellow</option>");
    out.println("<option value='red'>red</option>");
    out.println("<option value='blue'>blue</option>");
    out.println("</select></td></tr>");

    out.println("<tr><td>Couleur de police preferee</td><td>");
    out.println("<select name='police'>");
    out.println("<option value='green'>green</option>");
    out.println("<option value='red'>red</option>");
    out.println("<option value='blue'>blue</option>");
    out.println("</select></td></tr>");

    out.println("<tr><td>Types de livres preferee</td><td>");
    out.println("<select name='livre'>");
    out.println("<option value='programmation'>programmation</option>");
    out.println("<option value='securite'>securite</option>");
    out.println("<option value='ingenierie'>ingenierie</option>");
    out.println("</select></td></tr>");

    out.println("<tr><td>Votre nombre preferee</td><td>");
    out.println("<input name='nombre' type='number'></td></tr>");

    out.println("<tr><td colspan='2' align='center'>");
    out.println("<input type='submit' value='Valider'></td></tr>");
    out.println("</table></form></body></html>");
    }
}
