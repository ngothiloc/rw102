package org.example.repository.impl;

import org.example.entity.Department;
import org.example.repository.IDepartmentRepository;
import org.example.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

public class DepartmentRepositoryImpl implements IDepartmentRepository {

    private SessionFactory factory = HibernateUtils.getSessionFactory();
    private Session session;

    @Override
    public List<Department> findAll() {
        session = factory.openSession();
    try {
        String hql = "From Department";
        Query<Department> query = session.createQuery(hql, Department.class);// thuc thi cau querry tren
        return query.list(); // lay ra ds department
        } catch (Exception e){
            throw new RuntimeException();
        } finally {
            session.close();
        }
    }

    @Override
    public List<Department> findByName(String name) {
//        session = factory.openSession();
        try {
            String hql = "From Department Where name like :search";
            Query<Department> query = session.createQuery(hql, Department.class);// thuc thi cau querry tren
            query.setParameter("search", "%"+ name +"%"); // truyen tham so
            return query.list();
        } catch (Exception e){
            throw new RuntimeException();
        } finally {
            session.close();
        }
    }

    @Override
    public Department findById(int id) {
        return null;
    }

    @Override
    public void create(Department department) {

    }

    @Override
    public void update(Department department, int id) {

    }

    @Override
    public void delete(int id) {

    }
}
