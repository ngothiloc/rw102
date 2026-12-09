package org.example.backend.repository.impl;

import org.example.backend.repository.ILectuterRepository;
import org.example.entity.Lecturer;
import org.example.entity.Major;
import org.example.entity.Student;
import org.example.utils.JDBCUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class LectuterRepositoryImpl implements ILectuterRepository {
    @Override
    public boolean checkIdIdTeacherExists(int id) {
        Connection connection = null;

        try {
            connection = JDBCUtils.getConnection();
            String sql = "select * from Lecturer where lecturer_id = ?";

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
    public List<Lecturer> findTeacherById(int id) {
        Connection connection= null;
        List<Lecturer> lecturers = new ArrayList<>();
        try {
            connection = JDBCUtils.getConnection();
            String sql = "SELECT * FROM Lecturer " +
                    "where lecturer_id = ?;";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()){
                int idSql = resultSet.getInt("lecturer_id");
                String fullName = resultSet.getString("full_name");
                String email = resultSet.getString("email");
                String department = resultSet.getString("department");

                Lecturer lecturer = new Lecturer(idSql, fullName, email, department);
                lecturers.add(lecturer);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            JDBCUtils.closeConnection(connection);
        }
        return lecturers;
    }
}
