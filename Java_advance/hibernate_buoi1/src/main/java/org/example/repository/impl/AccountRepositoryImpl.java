package org.example.repository.impl;

import org.example.entity.Account;
import org.example.entity.Department;
import org.example.repository.IAccountRepository;
import org.example.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import java.util.List;

public class AccountRepositoryImpl implements IAccountRepository {

    private SessionFactory factory = HibernateUtils.getSessionFactory();
    private Session session;

    @Override
    public List<Account> findAll() {
        session = factory.openSession();
        try {
            String hql = "From Account";
            Query<Account> query = session.createQuery(hql, Account.class);// thuc thi cau querry tren
            return query.list(); // lay ra ds department
        } catch (Exception e){
            throw new RuntimeException();
        } finally {
            session.close();
        }
    }

    @Override
    public List<Account> findByName(String name) {
        try {
            String hql = "From Account Where username like :search";
            Query<Account> query = session.createQuery(hql, Account.class);// thuc thi cau querry tren
            query.setParameter("search", "%"+ name +"%"); // truyen tham so
            return query.list();
        } catch (Exception e){
            throw new RuntimeException();
        } finally {
            session.close();
        }
    }

    @Override
    public Account findById(int id) {
        return null;
    }

    @Override
    public void create(Account account) {

    }

    @Override
    public void createHql(Account account) {
        session = factory.openSession();
        session.beginTransaction();
        try {
            String hql = "Insert into account (username, fullName, email, department) values (:username, :fullName, :email, :department) ";
            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter("username", account.getUsername());
            query.setParameter("fullName", account.getFull_name());
            query.setParameter("email", account.getEmail());
            query.setParameter("department", account.getDepartment());

            int c = query.executeUpdate();
            if (c > 0 ){
                System.out.println("tao thanh cong");
            } else {
                System.out.println("loi tao");
            }
        } catch (Exception e){
            throw new RuntimeException();
        } finally {
            session.close();
        }
    }

    @Override
    public void update(Account account, int id) {

    }

    @Override
    public void updateHql(Account account, int id) {
        session = factory.openSession();
        session.beginTransaction();
        try {
            String hql = "Update account Set username = :username, email = :email where id = :id";
            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter("username", account.getUsername());
            query.setParameter("email", account.getEmail());
            query.setParameter("id", account.getId());

            int c = query.executeUpdate();
            if (c > 0 ){
                System.out.println("update thanh cong");
            } else {
                System.out.println("loi update");
            }
        } catch (Exception e){
            throw new RuntimeException();
        } finally {
            session.close();
        }
    }

    @Override
    public void delete(int id) {

    }

    @Override
    public void deleteHql(int id) {
        session = factory.openSession();
        session.beginTransaction();
        try {
            String hql = "DELETE FROM Account WHERE id = :id";

            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter("id", account.getId());

            int c = query.executeUpdate();

            transaction.commit();

            if (c > 0) {
                System.out.println("Xoa thanh cong");
            } else {
                System.out.println("Khong tim thay account de xoa");
            }

        } catch (Exception e) {
            transaction.rollback();
            throw new RuntimeException(e);
        } finally {
            session.close();
        }
    }
}
