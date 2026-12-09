package org.example;

import org.example.entity.Account;
import org.example.entity.Department;
import org.example.repository.IAccountRepository;
import org.example.repository.IDepartmentRepository;
import org.example.repository.impl.AccountRepositoryImpl;
import org.example.repository.impl.DepartmentRepositoryImpl;
import org.example.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        IDepartmentRepository departmentRepository = new DepartmentRepositoryImpl();
        IAccountRepository accountRepository = new AccountRepositoryImpl();


        List<Department> departments = departmentRepository.findAll();
        List<Account> accounts = accountRepository.findAll();

        for (Department department : departments){
            System.out.println(department);
        }
//        SessionFactory factory = HibernateUtils.getSessionFactory();
//        Session session = factory.openSession();//ket noi === connector jdbc
//
//
//        List<Department> departments = new ArrayList<>();
//

        //tim kiem theo ten
//        try {
//            String hql = "From Department Where name like :search";
//            Query<Department> query = session.createQuery(hql, Department.class);// thuc thi cau querry tren
//            query.setParameter("search", "%12%"); // truyen tham so
//            departments = query.list();
//        } catch (Exception e){
//            e.printStackTrace();
//        } finally {
//            session.close();
//        }

        //time kiem theo id
        // do id la khoa chinh ma 1 id thi chi co 1 nhieu nhat la 1 department
//        Department department = new Department();
//        try {
//            String hql = "From Department Where id = :searchId";
//            Query<Department> query = session.createQuery(hql, Department.class);// thuc thi cau querry tren
//            query.setParameter("searchId", 79); // truyen tham so
//            department = query.uniqueResult();
//        } catch (Exception e){
//            e.printStackTrace();
//        } finally {
//            session.close();
//        }
//
//         System.out.println(department);


//        Department department = new Department();
//        try {
//           //chi dung cho id
//            department = session.find(Department.class, 62);//tham so dau tien: class muon tim , tham so t2: gia tri muon tim
//        } catch (Exception e){
//            e.printStackTrace();
//        } finally {
//            session.close();
//        }

//        //them moi
//        session.beginTransaction();
//        try {
//            Department newDepartment = new Department();
//            newDepartment.setName("New Department 111231233");
//            session.persist(newDepartment);
//            System.out.println("them thanh cong");
//            session.getTransaction().commit();
//        } catch (Exception e){
//            session.getTransaction().rollback();
//            System.out.println("them moi that bai");
//            e.printStackTrace();
//        } finally {
//            session.close();
//        }

//        xoa
//        session.beginTransaction();
//        try {
////            Department newDepartment = session.find(Department.class, 21); // tim ra department co id = 22
////            if (department !=) {
////                session.remove(department);// xoa depaertment do neu nhu ton tai
////                System.out.println("xoa thanh cong!");
////            } else {
////                System.out.println("khong ton tai");
////            }
//
//            String hql = "DELETE FROM Department d WHERE d.id = :deleteId";
//            int c = session.createQuery(hql).setParameter("deleteId", 75).executeUpdate();
//            if (c > 0) {
//                System.out.println("xoa thanh cong!");
//            } else {
//                System.out.println("khong ton tai");
//            }
//            session.getTransaction().commit();
//        } catch (Exception e){
//            session.getTransaction().rollback();
//            System.out.println("xoa that bai");
//            e.printStackTrace();
//        } finally {
//            session.close();
//        }

        //update theo id
//        session.beginTransaction();
//        try {
//            Department department = session.find(Department.class, 79);
//
//            //update ten
//            if (department != null){
//                department.setName("department Uodate");
//                System.out.println("update thanh cong");
//            } else {
//                System.out.println("khong tim thay id");
//            }
//            session.getTransaction().commit();
//        } catch (Exception e){
//            session.getTransaction().rollback();
//            System.out.println("update that bai");
//            e.printStackTrace();
//        } finally {
//            session.close();
//        }


////       xem ds Department
//        try {
//            session = factory.openSession();
//            String hql = "From Department";
//            Query<Department> query = session.createQuery(hql, Department.class);// thuc thi cau querry tren
//            departments = query.list(); // lay ra ds department
//        } catch (Exception e){
//            e.printStackTrace();
//        } finally {
//            session.close();
//        }
//        System.out.println("Danh sach trong DB la");
//        for (Department department : departments){
//            System.out.println(department);
//        }
//        System.out.println(department);
    }
}
