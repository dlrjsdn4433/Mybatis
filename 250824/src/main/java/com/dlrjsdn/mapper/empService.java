package com.dlrjsdn.mapper;

import com.dlrjsdn.common.EmpDTO;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

import static com.dlrjsdn.common.Template.getSqlSession;

public class empService {

    private static empMapper mapper;

    public static void selectAllEmp() {

        SqlSession sqlSession = getSqlSession();

        mapper = sqlSession.getMapper(empMapper.class);

        List<EmpDTO> empList = mapper.selectAllEmp();
        for(EmpDTO emp : empList){
            System.out.println(emp);
        }
        sqlSession.close();


    }
}
