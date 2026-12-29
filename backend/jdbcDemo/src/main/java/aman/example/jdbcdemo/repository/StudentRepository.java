package aman.example.jdbcdemo.repository;

import aman.example.jdbcdemo.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    String url =  "jdbc:mysql://localhost:3306/jdbc_demo";
    String user = "root";
    String password = "aman@2005";

//     Connection conn = null;
//     PreparedStatement preparedStatement;

    
     /*
    public void createStudent(Student student){      // create,update,delete ke liye apan createStatement ka use karte  h
        try {
            Connection conn = DriverManager.getConnection(url,user,password);

            Statement statement = conn.createStatement(); // DEKHO YE JO %d ,%s YE SAB SAHI NHI H ISLIYE EK AU METHOD INSERT KARNE KA
            String sql = """
                            INSERT INTO students(name,email,age)
                            values('%s','%s','%d')
                           """.formatted
                              (student.getName(),student.getEmail(),student.getAge());
          int result =  statement.executeUpdate(sql);
            if (result == 1) {
                System.out.println("create operation successfully");
            }
            else{
                System.out.println("create operation failed");
            }
              conn.close();
        }
        catch (SQLException e){
            System.out.println("Error connecting to database");
            e.printStackTrace();
        }
    }

      */
    // ALT WAY OF INSERT
    /*
     public void createStudent(Student student){      // create,update,delete ke liye apan createStatement ka use karte  h
         try {
              conn = DriverManager.getConnection(url,user,password);

            // YHA PREPARED STATEMENT KA USE HOGA
             String sql = """                  
                            INSERT INTO students(name,email,age)  
                            values(?,?,?)                          
                           """;
              preparedStatement = conn.prepareStatement(sql);
             preparedStatement.setString(1, student.getName()); // 1 basically means First index par name hoga ,2 means 2nd index par email hoga and so on
             preparedStatement.setString(2, student.getEmail());
             preparedStatement.setInt(3, student.getAge());

             int result =  preparedStatement.executeUpdate();
             if (result == 1) {
                 System.out.println("create operation successfully");
             }
             else{
                 System.out.println("create operation failed");
             }
         }
         catch (SQLException e){
             System.out.println("Error connecting to database");
             e.printStackTrace();
         }
         finally {        // *********** LEKIN AB AISE HAR EK EXCEPTION KO TRY CATCH KARENEGE TO LENGHTY HOGA ISLIYE (TRY WITH RESOURCES ) KA USE NICHE TARAF KARENE ************
             try {
                 preparedStatement.close();
             }
             catch (SQLException e){
                 e.printStackTrace();
             }
             try{
                 conn.close();
             }
             catch (SQLException e){
                 e.printStackTrace();
             }
         }
     }

     */

    // TRY WITH RESOURCES KA USE KARKE
    // **** CREATE STUDENT ********
    public void createStudent(Student student) {
        String sql = """
                         INSERT INTO students(name, email, age)
                         VALUES(?, ?, ?)
                         """;
        try (
                Connection connection = DriverManager.getConnection(url, user, password); // try ke andar dalne se jaise hi yw method complete hongi waise hi automatic close() ho jayega hame manually karne ki need nhi h

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());

            int rowAffected = preparedStatement.executeUpdate();

            if(rowAffected == 1) {
                System.out.println("Create Student successful");
            }
            else {
                System.out.println("Create Student failed");
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }

    }


    // **** UPDATE STUDENT ********
    public void updateStudent(Student student, Long id) {
        String sql = """
                     UPDATE students
                     SET name = ?,
                         email = ?,
                         age = ?
                     WHERE id = ?
                     """;
        try(
                Connection connection = DriverManager.getConnection(url, user, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setLong(4, id);

            int rowAffected =  preparedStatement.executeUpdate(); // inke andar (sql) nhi aayega

            if(rowAffected == 1) {
                System.out.println("Update operation successful");
            }
            else {
                System.out.println("Updation failed");
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }


    // **** DELETE STUDENT ********
    public void deleteStudent(Long id) {
        String sql = """
            DELETE from students WHERE id = ?
        """;

        try(
                Connection connection = DriverManager.getConnection(url, user, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setLong(1, id);

            int rowAffected = preparedStatement.executeUpdate();

            if(rowAffected == 1) {
                System.out.println("Delete operation successful");
            }
            else {
                System.out.println("Deletion failed");
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    // **** GET STUDENT ********
    public void getStudentById(Long id) {

        String sql = """
                SELECT id, name, email, age FROM students
                WHERE id = ?
                """;

        try(
                Connection connection = DriverManager.getConnection(url, user, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setLong(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()) {
                    Student student = mapRow(resultSet);
                    System.out.println(student);
                }
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }



    // **** GET ALL STUDENT ********
    public void getStudent() {

        String sql = """
                SELECT id, name, email, age FROM students
                """;

        try(
                Connection connection = DriverManager.getConnection(url, user, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                List<Student> studentList = new ArrayList<>();

                while(resultSet.next()) {
                    Student student = mapRow(resultSet);
                    studentList.add(student);
                    System.out.println(student);
                }
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    // ****  COMPLETE STUDENT ********
    public void completeCRUD() {
        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();

            String sql = "SELECT id, name, email, age " +
                    "FROM students where id = 7";

            boolean result = statement.execute(sql);

            if(result) {
                ResultSet resultSet = statement.getResultSet();
            }
            else {
                int rowAffected = statement.getUpdateCount();
            }

            connection.close();
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    // **** MAP ROW ********
    private Student mapRow(ResultSet resultSet) throws SQLException {
        Student student = new Student();
        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));
        return  student;
    }
}
