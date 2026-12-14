package College_Project;

import java.io.Serializable;
import java.util.*;

public class Committee implements Serializable {
    private String committeeName;
    private Set<Lecturer> lecturers = new HashSet<>();
    private Lecturer chairman;
    private DegreeLvl degreeLvl;

    public Committee(String committeeName, Lecturer chairman, DegreeLvl dg) throws Exception {
        setChairman(chairman);
        setCommitteeName(committeeName);
        setDegreeLvl(dg);
    }

    public String getCommitteeName() {
        return committeeName;
    }

    public void setCommitteeName(String committeeName) {
        this.committeeName = committeeName;
    }

    public Lecturer getChairman() {
        return chairman;
    }

    public Set<Lecturer> getLecturers() {
        return lecturers;
    }

    public void setChairman(Lecturer chairman) throws Exception {
        if (chairman == null) {
            throw new Exception("Chairman cannot be null");
        }
        if (chairman.getLvlDegree() != DegreeLvl.PROFESSOR && chairman.getLvlDegree() != DegreeLvl.PHD) {
            throw new Exception("This lecturer does not have the required degree level for chairman");
        }
        this.chairman = chairman;
    }

    public DegreeLvl getDegreeLvl() {
        return degreeLvl;
    }

    private void setDegreeLvl(DegreeLvl dg) {
        this.degreeLvl = dg;
    }

    public void addLecturer(Lecturer l) throws Exception {
        if (l == null) {
            throw new Exception("Lecturer is null");
        }
        if (!lecturers.add(l)) {
            throw new Exception("Lecturer is already in the committee");
        }
    }

    public void removeLecturer(Lecturer l) {
        lecturers.remove(l);
    }

    public int getAmountOfLecturers() {
        return lecturers.size();
    }

    public int getAmountOfArticlesInTheCommittee() {
        int counter = 0;
        for (Lecturer lecturer : lecturers) {
            if (lecturer instanceof Publishable) {
                counter += ((Publishable) lecturer).getAmountOfArticles();
            }
        }
        return counter;
    }

    @Override
    public String toString() {
        return "committee " + committeeName + ", type: " + getDegreeLvl() + " : " + "\n" +
                "chairman : " + "\n" +
                "    " + chairman + "\n" +
                "lecturers :" + getAllLecturersAsString();
    }

    private String getAllLecturersAsString() {
        StringBuilder sb = new StringBuilder();
        for (Lecturer l : lecturers) {
            sb.append("\n    ").append(l.toString());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Committee committee = (Committee) o;
        return Objects.equals(committeeName, committee.committeeName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(committeeName);
    }
}
