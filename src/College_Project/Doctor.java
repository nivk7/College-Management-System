package College_Project;

import java.io.Serializable;
import java.util.*;

public class Doctor extends Lecturer implements Publishable, Serializable {

    private Set<String> articles = new HashSet<>();

    public Doctor(int lecturerID, String lecturerName, DegreeLvl lvlDegree, String degreeName, int salary, String department) {
        super(lecturerID, lecturerName, lvlDegree, degreeName, salary, department);
    }

    @Override
    public int getAmountOfArticles() {
        return articles.size();
    }

    @Override
    public void addArticles(String article) {
        if (article != null) {
            articles.add(article);
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", articles=" + _stringOfArticles();
    }

    private String _stringOfArticles() {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (String article : articles) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(article);
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
}

