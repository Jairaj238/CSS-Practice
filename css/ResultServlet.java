import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ResultServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String gradeInput = request.getParameter("grades");
        String[] gradeStrings = gradeInput.split(",");
        int total = 0, highest = 0, lowest = 100, pass = 0, fail = 0;

        for (String s : gradeStrings) {
            int grade = Integer.parseInt(s.trim());
            total += grade;
            if (grade > highest) highest = grade;
            if (grade < lowest) lowest = grade;
            if (grade >= 40) pass++;
            else fail++;
        }

        double average = (double) total / gradeStrings.length;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body style='font-family:sans-serif;'>");
        out.println("<h2>Grade Summary</h2>");
        out.println("<p>Average: " + average + "</p>");
        out.println("<p>Highest: " + highest + "</p>");
        out.println("<p>Lowest: " + lowest + "</p>");
        out.println("<p>Passed: " + pass + "</p>");
        out.println("<p>Failed: " + fail + "</p>");
        out.println("</body></html>");
    }
}
