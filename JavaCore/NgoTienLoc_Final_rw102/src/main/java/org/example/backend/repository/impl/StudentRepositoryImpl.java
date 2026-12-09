package org.example.backend.repository.impl;

import org.example.backend.repository.IStudentRepository;
import org.example.entity.Major;
import org.example.entity.Student;
import org.example.utils.JDBCUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class StudentRepositoryImpl implements IStudentRepository {
    @Override
    public List<Student> findStudentAll() {
        Connection connection= null;
        List<Student> students = new ArrayList<>();
        try {
            connection = JDBCUtils.getConnection();
            String sql = "SELECT student_id, full_name, email, date_of_birth, Student.major_id, major_name FROM Student " +
                    "left join Major on Student.major_id = Major.major_id;";

            Statement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()){
                int id = resultSet.getInt("student_id");
                String fullName = resultSet.getString("full_name");
                String email = resultSet.getString("email");
                Date dateOfBirth = resultSet.getDate("date_of_birth");
                int majorId = resultSet.getInt("major_id");
                String majorName = resultSet.getString("major_name");

                Major major = new Major(majorId, majorName);

                Student student = new Student(id, fullName, email, dateOfBirth, major);
                students.add(student);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            JDBCUtils.closeConnection(connection);
        }
        return students;
    }

    @Override
    public List<Student> findStudentByMajor(int id) {
        Connection connection= null;
        List<Student> students = new ArrayList<>();
        try {
            connection = JDBCUtils.getConnection();
            String sql = "SELECT student_id, full_name, email, date_of_birth, Student.major_id, major_name FROM Student " +
                    "left join Major on Student.major_id = Major.major_id " +
                    "where Student.major_id = ?;";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()){
                int idSql = resultSet.getInt("student_id");
                String fullName = resultSet.getString("full_name");
                String email = resultSet.getString("email");
                Date dateOfBirth = resultSet.getDate("date_of_birth");
                int majorId = resultSet.getInt("major_id");
                String majorName = resultSet.getString("major_name");

                Major major = new Major(majorId, majorName);

                Student student = new Student(idSql, fullName, email, dateOfBirth, major);
                students.add(student);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            JDBCUtils.closeConnection(connection);
        }
        return students;
    }

    @Override
    public boolean checkIdStudentExists(int id) {
        Connection connection = null;

        try {
            connection = JDBCUtils.getConnection();
            String sql = "select * from Student where student_id = ?";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);

            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }

    @Override
    public boolean deleteStudentById(int id) {
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "delete from Student where student_id = ?";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);

            int c = statement.executeUpdate();
            JDBCUtils.closeConnection(connection);
            return c > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }

    @Override
    public boolean updateStudentMajor(int id, int idMajor) {
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "UPDATE Student SET major_id = ? WHERE student_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, idMajor);
            statement.setInt(2, id);
            int result = statement.executeUpdate();
            if (result > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }

    @Override
    public boolean createStudent(String fullName, String email, Date dateOfBirth, int majorId) {
        Connection connection = null;

        try {
            connection = JDBCUtils.getConnection();
            String sql = "INSERT INTO Student " +
                    "(full_name, email, date_of_birth, major_id) " +
                    "VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setDate(3, new java.sql.Date(dateOfBirth.getTime()));
            statement.setInt(4, majorId);
            int result = statement.executeUpdate();
            if (result > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }
}
