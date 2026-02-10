package com.test.test.mapper;

import com.test.test.domain.Customer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CustomerMapper {

    @Select("""
        SELECT
          customer_id   AS customerId,
          customer_name AS customerName,
          manager_name  AS managerName,
          cubrid_version AS cubridVersion
        FROM customers
        ORDER BY customer_id
        """)
    List<Customer> findAll();

    @Select("""
        SELECT
          c.customer_id   AS customerId,
          c.customer_name AS customerName,
          c.manager_name  AS managerName,
          c.cubrid_version AS cubridVersion
        FROM customers c
        JOIN user_customers uc ON uc.customer_id = c.customer_id
        JOIN users u ON u.user_id = uc.user_id
        WHERE u.login_id = #{loginId}
        ORDER BY c.customer_id
        """)
    List<Customer> findByLoginId(String loginId);
}
