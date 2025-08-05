package com.example.SpringDemo.Service;


import com.example.SpringDemo.Entity.Employees;
import com.example.SpringDemo.Entity.Salaries;
import com.example.SpringDemo.Repo.EmployeesRepo;
import com.example.SpringDemo.searchFilter.SearchFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class EmployeeService {


    @Autowired
    private EmployeesRepo employeesRepo;

    @Autowired
    private EntityManager entityManager;

    public Employees getEmployeeById(Integer id){

//       employeesRepo.findAllEmployee("j").forEach(it ->
//               System.out.println("it = " + it)
//       );

        return employeesRepo.findByEmployeeId(id);



    }


    public List<Employees> getEmployeeWithFilters(List<SearchFilter> searchFilters, Pageable pageable){


        CriteriaBuilder cb = entityManager.getCriteriaBuilder();

        CriteriaQuery<Employees> cq = cb.createQuery(Employees.class);

        Root<Employees> root = cq.from(Employees.class);

        Join<Employees,Salaries> salariesJoin = root.join("salaries",JoinType.LEFT);

       List< Predicate> predicates = new ArrayList<>();


        for(SearchFilter searchFilter : searchFilters){

            switch (searchFilter.getKey()) {

                case "lname":{
                    predicates.add(cb.equal(root.get("lastName"),searchFilter.getValue()));
                    break;
                }
                case "fname":{
                    predicates.add(cb.equal(root.get("firstName"),searchFilter.getValue()));
                    break;
                }
                case "salary" : {
                    predicates.add(cb.equal(salariesJoin.get("salary"),searchFilter.getValue()));
                    break;
                }
                case "fromDate" : {
                    predicates.add(cb.equal(salariesJoin.get("from_date"),LocalDate.parse(searchFilter.getValue())));
                    break;
                }

                case "firstOrLast" : {

                    predicates.add(
                      cb.or(
                              cb.equal(root.get("lastName"),searchFilter.getValue()),
                              cb.equal(root.get("firstName"),searchFilter.getValue())
                      )
                    );
                    break;
                }
                case "nameLike":{
                    predicates.add(cb.like(root.get("firstName"), searchFilter.getValue()+"%"));
                }
            }

        }

        cq.where(predicates.toArray(new Predicate[0]));

        List<Employees> result = entityManager.createQuery(cq).setFirstResult((int) pageable.getOffset()).setMaxResults(pageable.getPageSize()).getResultList();
        int total = result.size();
        Page<Employees> page = new PageImpl<>(result, pageable, total);
        return page.getContent();
    }







    public Boolean saveEmployee(Employees employees){
        Employees employees1 = employeesRepo.save(employees);
        return employees1 != null;
    }


    @Transactional
    public Boolean deleteEmployee(Integer id){
        try {
            employeesRepo.deleteByEmployeeId(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }


}
