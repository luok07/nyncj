package com.zdww.agro.governanceserver.service;

import cn.hutool.http.HttpResponse;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.governanceserver.entity.SspProblem;
import com.zdww.agro.governanceserver.qo.ProblemCheckQO;
import com.zdww.agro.governanceserver.qo.ProblemSubmitQO;
import com.zdww.agro.governanceserver.qo.ProblemUpdateQO;
import com.zdww.agro.governanceserver.vo.CensusVO;
import com.zdww.agro.governanceserver.vo.CommonVo;

import javax.servlet.http.HttpServletResponse;
import java.util.List;


/**
 * 随手拍问题表 服务类
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
public interface ISspProblemService extends IService<SspProblem> {

    String createProblem(SspProblem sspProblem);

    Page<SspProblem> pageHandleProblem(Long pageNo, Long pageSize, String userKey, String handleState, String areaCode);

    String checkProblem(ProblemCheckQO problemCheckVO);

    Page<SspProblem> pageCheckProblem(Long pageNo, Long pageSize, String userKey,String checkState, String areaCode);

    Page<SspProblem> pageCheck2Problem(Long pageNo, Long pageSize, String userKey, String state, String areaCode);

    String createProblems(ProblemSubmitQO problemSubmitQO);

    SspProblem getProblem(String problemId);

    List<CommonVo> censusByType(String userKey,String areaCode);

    List<CensusVO> censusByDay(String userKey, String areaCode);

    String export(String userKey, String areaCode, String quarter, String month, String problemType, HttpServletResponse response);

    List<CensusVO> census(String userKey, String areaCode, String quarter, String month, String problemType);

    String updateProblem(ProblemUpdateQO qo);
}