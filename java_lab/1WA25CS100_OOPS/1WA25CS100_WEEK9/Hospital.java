import java.io.*;
import java.util.*;

class PatientRecord<T1, T2> {
    ArrayList<String> records = new ArrayList<>();

    void addRecord(T1 patientID, T2 doctorAssigned) {
        records.add("Patient ID: " + patientID +
                    ", Doctor: " + doctorAssigned);
    }

    void displayRecord() {
        for (String record : records) {
            System.out.println(record);
        }
    }
}

public class Hospital {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        PatientRecord<String, String> p1 =
            new PatientRecord<>();

        PatientRecord<String, String> p2 =
            new PatientRecord<>();

        System.out.println("Enter Alphanumeric Patient ID:");
        String id1 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doctor1 = br.readLine();

        p1.addRecord(id1, doctor1);

        System.out.println("Enter Numeric Patient ID:");
        String id2 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doctor2 = br.readLine();

        p2.addRecord(id2, doctor2);

        System.out.println("\n--- Patient Records ---");

        p1.displayRecord();
        p2.displayRecord();
    }
}
