package

        com.zdww.agro.governanceserver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.governanceserver.entity.SspProblem;
import com.zdww.agro.governanceserver.vo.CensusVO;
import com.zdww.agro.governanceserver.vo.CommonVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 随手拍问题表 Mapper 接口
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@Mapper
public interface SspProblemMapper extends BaseMapper<SspProblem> {

    List<SspProblem> getByProblemIds(@Param("problemIds") String[] problemIds);

    /**
     * 统计分析
     *
     * @param villageCode
     * @return
     */
    CensusVO census(@Param("villageCode") String villageCode, @Param("beginDate") Date beginDate, @Param("endDate") Date endDate, @Param("problemType") String problemType);

    /**
     * 根据类型统计分析
     *
     * @param villageCode
     * @return
     */
    List<CommonVo> censusByType(@Param("villageCode") String villageCode, @Param("beginDate") Date beginDate);

    /**
     * 根据天统计分析
     *
     * @param villageCode
     * @return
     */
    CensusVO censusByDay(@Param("villageCode") String villageCode, @Param("date") String date);

    /**
     * 统计列表
     *
     * @param pcode
     * @return
     */
    List<CensusVO> listCensus(@Param("pcode") String pcode, @Param("level") String areaCodeLevel, @Param("beginDate") Date beginDate, @Param("endDate") Date endDate, @Param("problemType") String problemType);

    List<String> selectDate();

}
