package College_Project;

import java.io.Serializable;
import java.util.Comparator;

public class LecturerNameComparator implements Comparator<Lecturer>, Serializable {
    @Override
    public int compare(Lecturer l1, Lecturer l2) {
        return l1.getLecturerName().compareTo(l2.getLecturerName());
    }
}

