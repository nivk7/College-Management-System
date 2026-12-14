package College_Project;

import java.io.Serializable;
import java.util.Comparator;

public class LecturerSalaryComparator implements Comparator<Lecturer>, Serializable {
    @Override
    public int compare(Lecturer l1, Lecturer l2) {
        return Integer.compare(l2.getSalary(), l1.getSalary());
    }
}

