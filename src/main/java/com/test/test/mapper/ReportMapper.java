package com.test.test.mapper;

import com.test.test.domain.Report;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ReportMapper {

    @Select("""
        SELECT
          report_id AS reportId,
          customer_id AS customerId,
          author_user_id AS authorUserId,
          report_title AS reportTitle,
          report_status AS reportStatus,
          pdf_path AS pdfPath
        FROM reports
        WHERE customer_id = #{customerId}
        ORDER BY report_id DESC
        """)
    List<Report> findByCustomerId(int customerId);
}
