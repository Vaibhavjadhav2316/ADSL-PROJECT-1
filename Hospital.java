import java.sql.*;
import java.util.*;

public class Hospital {

    public void addPatient() throws Exception {
        Scanner sc = new Scanner(System.in);

        int p_id, d_id, age;
        String disease, name;

        System.out.println("Enter patient id, Doctor Id, Name, Disease and Age:");

        p_id = sc.nextInt();
        d_id = sc.nextInt();
        name = sc.next();
        disease = sc.next();
        age = sc.nextInt();

        String sql = "Insert into patients values(?,?,?,?,?)";

        try (Connection con = dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p_id);
            ps.setInt(2, d_id);
            ps.setString(3, name);
            ps.setString(4, disease);
            ps.setInt(5, age);

            ps.executeUpdate();
        }
        sc.close();
    }

    public void merge(Vector<Integer> arr, int low, int mid, int high) {
        Vector<Integer> temp = new Vector<>();

        int i = low;
        int j = mid + 1;

        while (i <= mid && j <= high) {
            if (arr.get(i) <= arr.get(j)) {
                temp.add(arr.get(i));
                i++;
            } else {
                temp.add(arr.get(j));
                j++;
            }
        }

        while (i <= mid) {
            temp.add(arr.get(i));
            i++;
        }

        while (j <= high) {
            temp.add(arr.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            arr.set(low + k, temp.get(k));
        }
    }

    public void mergeSort(Vector<Integer> arr, int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;
            mergeSort(arr, low, mid);
            mergeSort(arr, mid + 1, high);
            merge(arr, low, mid, high);
        }
    }

    public int binarySearch(Vector<Integer> arr, int key) {
        int low = 0;
        int high = arr.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr.get(mid).equals(key))   // FIX: was == (Integer reference compare)
                return mid;
            else if (arr.get(mid) < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

   // Hospital.java — pass Scanner in, don't create/close your own
public void addPatient(Scanner sc) throws Exception {
    int p_id, d_id, age;
    String disease, name;

    System.out.println("Enter patient id, Doctor Id, Name, Disease and Age:");

    p_id = sc.nextInt();
    d_id = sc.nextInt();
    name = sc.next();
    disease = sc.next();
    age = sc.nextInt();

    String sql = "Insert into patients values(?,?,?,?,?)";

    try (Connection con = dbconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, p_id);
        ps.setInt(2, d_id);
        ps.setString(3, name);
        ps.setString(4, disease);
        ps.setInt(5, age);

        ps.executeUpdate();
    }
}

public void searchPatient(Scanner sc) throws Exception {
    Vector<Integer> ids = new Vector<>();
    String sql = "Select p_id from patients";

    try (Connection con = dbconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            ids.add(rs.getInt("p_id"));
        }
    }

    mergeSort(ids, 0, ids.size() - 1);

    System.out.println("Enter patient id to search:");
    int key = sc.nextInt();

    int index = binarySearch(ids, key);

    if (index != -1)
        System.out.println("Patient found at index: " + index);
    else
        System.out.println("Patient not found.");
}

public void deletePatient(Scanner sc) throws Exception {
    Vector<Integer> ids = new Vector<>();
    String sql = "Select p_id from patients";

    try (Connection con = dbconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            ids.add(rs.getInt("p_id"));
        }

        mergeSort(ids, 0, ids.size() - 1);

        System.out.println("Enter patient id to delete:");
        int pid = sc.nextInt();

        int index = binarySearch(ids, pid);

        if (index != -1) {
            String deleteSql = "DELETE FROM patients WHERE p_id = ?";
            try (PreparedStatement ps2 = con.prepareStatement(deleteSql)) {
                ps2.setInt(1, pid);
                ps2.executeUpdate();
            }
            System.out.println("Patient deleted.");
        } else {
            System.out.println("Patient not found.");
        }
    }
}

    public void displayPatients() throws Exception {
        String sql = "Select * from patients";

        try (Connection con = dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("Patient ID\tDoctor ID\tName\tDisease\tAge");
            while (rs.next()) {
                System.out.println(rs.getInt("p_id") + "\t\t" + rs.getInt("d_id") + "\t\t"
                        + rs.getString("name") + "\t" + rs.getString("disease") + "\t" + rs.getInt("age"));
            }
        }
    }
}