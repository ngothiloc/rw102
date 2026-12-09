package com.vti.spring_buoi1.controller;

import com.vti.spring_buoi1.entity.Department;
import com.vti.spring_buoi1.service.IDepartmentService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.lang.module.FindException;
import java.util.List;

@RestController
@CrossOrigin("*") //cho cac api khac khac call toi
//@RequestMapping("api/v1/departments")

public class DepartmentController {

//    @PathVariable: biến nằm sau dấu gạch cháo, sẽ nhìn thấy ở url (id, unique)
//    @RequestParam: biến nằm sau dấu ? (name, email,..)
//    @RequestBody: dùng để chứa Object (JSON), không bị lộ ở url (pass, cccd,...)

//    RestfulAPI? quy chuẩn viết api
//            là cách viết API mà khi người khác nhìn vào sẽ biết được tác dụng của API đó
//            dựa vào phương thức + url => ẽ biết được API đó có nhiệm vụ gì
//        url khong duoc chua dong tu phai la danh tu va phai them "s"

//    Cách đặt tên:
//        chỉ danh từ (không động từ)

//    enum
//        ordinal: luu theo index
//        string: luu theo
//
//    Tim kiem: fin + ten thuoc tinh + hau to (contrains,...)
//
//    kiem tra ton tai: existBy + ten thuoc tinh
    @Autowired
    private IDepartmentService departmentService;

    @GetMapping("api/v1/departments")
    public List<Department> findAll(){
        return departmentService.findAll();
    }

    @GetMapping("api/v1/departments/{id}")
    public Department findById(@PathVariable Integer id){
        return departmentService.findById(id);
    }

    @GetMapping("api/v1/departments/search")
    public Department findByName(@RequestParam(name = "name") String name){
        return departmentService.findByName(name);
    }

    @DeleteMapping("api/v1/departments/{id}")
    public void DeleteById(@PathVariable Integer id){
        departmentService.DeleteById(id);
    }

    @PostMapping("api/v1/departments")
    public void create(@RequestBody Department department){
        departmentService.create(department);
    }

    @PutMapping("api/v1/departments/{id}")
    public void update(@PathVariable Integer id, @RequestBody Department departmentUpdate){
        departmentService.update(id, departmentUpdate);
    }
}
