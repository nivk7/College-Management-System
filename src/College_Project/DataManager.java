package College_Project;

import java.io.*;


public class DataManager {
    private static final String FILE_NAME = "data.ser";

    public DataManager() {
    }

    public void save(College college) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(college);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public College load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (College) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found. Starting new.");
            return null;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
