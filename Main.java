import java.sql.*;
import java.util.*;

class DBConnection{
    static String url="jdbc:mysql://localhost:3306/stud_db";
    static String username="root";
    static String password="mysql@123Karanam";
    public static Connection DBC(){
    try{
        Connection con=DriverManager.getConnection(url,username,password);
        System.out.println("Database Connected!");
        return con;
    }
    catch(Exception e){
        System.out.println("Error!");
        return null;
    }
}

    public static void addStudent(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();
            System.out.print("Enter Student ID: ");
            int id=sc.nextInt();
            System.out.print("Enter Student Name: ");
            String name=sc.nextLine();
            sc.nextLine();
            System.out.print("Enter Age: ");
            int age=sc.nextInt();
            System.out.print("Enter Department: ");
            String dept=sc.nextLine();
            sc.nextLine();
            System.out.print("Enter Marks: ");
            double marks=sc.nextDouble();
            String query="INSERT INTO students VALUES(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setInt(3,age);
            ps.setString(4,dept);
            ps.setDouble(5,marks);
            ps.executeUpdate();
            System.out.println("Student Added Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void viewStudents(){
        try{
            Connection con=DBConnection.DBC();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("SELECT * FROM students");
            while(rs.next()){
                System.out.println(
                    rs.getInt("student_id")+" "+
                    rs.getString("student_name")+" "+
                    rs.getInt("age")+" "+
                    rs.getString("department")+" "+
                    rs.getDouble("marks"));
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void updateStudent(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();
            System.out.print("Enter Student ID: ");
            int id=sc.nextInt();
            System.out.print("Enter New Marks: ");
            double marks=sc.nextDouble();
            String query="UPDATE students SET marks=? WHERE student_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setDouble(1,marks);
            ps.setInt(2,id);
            ps.executeUpdate();
            System.out.println("Student Updated Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void deleteStudent(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();
            System.out.print("Enter Student ID: ");
            int id=sc.nextInt();
            String query="DELETE FROM students WHERE student_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("Student Deleted Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        DBC();
        while(true){
            System.out.println("1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Update Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");
            System.out.println("Enter your choice:");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}