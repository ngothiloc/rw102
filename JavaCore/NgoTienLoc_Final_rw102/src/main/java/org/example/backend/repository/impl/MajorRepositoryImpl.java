package org.example.backend.repository.impl;

import org.example.backend.repository.IMajorRepository;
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

public class MajorRepositoryImpl implements IMajorRepository {
    @Override
    public List<Major> findMajorAll() {
        Connection connection= null;
        List<Major> majors = new ArrayList<>();
        try {
            connection = JDBCUtils.getConnection();
            String sql = "SELECT * FROM Major order by major_id ASC ";

            Statement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()){
                int id = resultSet.getInt("major_id");
                String majorName = resultSet.getString("major_name");

                Major major = new Major(id, majorName);
                majors.add(major);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            JDBCUtils.closeConnection(connection);
        }
        return majors;
    }

    @Override
    public boolean checkIdMajorExists(int id) {
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "select * from Major where major_id = ?";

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
}
