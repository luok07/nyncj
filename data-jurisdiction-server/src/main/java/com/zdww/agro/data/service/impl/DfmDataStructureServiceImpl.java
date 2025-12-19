package com.zdww.agro.data.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import com.zdww.agro.data.entity.DbSource;
import com.zdww.agro.data.util.DynamicDBUtil;
import com.zdww.agro.data.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.zdww.agro.data.mapper.DfmDataStructureMapper;
import com.zdww.agro.data.entity.DfmDataStructure;
import com.zdww.agro.data.service.IDfmDataStructureService;

/**
 * 数据访问>数据结构配置Service业务层处理
 * 
 * @author
 * @date 2021-07-24
 */
@Service
public class DfmDataStructureServiceImpl implements IDfmDataStructureService 
{
    @Autowired
    private DfmDataStructureMapper dfmDataStructureMapper;
    @Autowired
    private RedisTemplate redisTemplate;
    /**
     * 查询数据访问>数据结构配置
     * 
     * @param id 数据访问>数据结构配置ID
     * @return 数据访问>数据结构配置
     */
    @Override
    public DfmDataStructure selectDfmDataStructureById(Long id)
    {
        return dfmDataStructureMapper.selectDfmDataStructureById(id);
    }

    /**
     * 查询数据访问>数据结构配置列表
     * 
     * @param dfmDataStructure 数据访问>数据结构配置
     * @return 数据访问>数据结构配置
     */
    @Override
    public List<DfmDataStructure> selectDfmDataStructureList(DfmDataStructure dfmDataStructure)
    {
        List<DfmDataStructure> dfmDataStructureList=(List<DfmDataStructure>)redisTemplate.opsForValue().get("dfmDataStructureList_"+dfmDataStructure.getInterfaceId());
        if (dfmDataStructureList==null){
            dfmDataStructureList=dfmDataStructureMapper.selectDfmDataStructureList(dfmDataStructure);
            //放入缓存中
            redisTemplate.opsForValue().set("dfmDataStructureList_"+dfmDataStructure.getInterfaceId(), dfmDataStructureList, 5, TimeUnit.MINUTES);
        }
        return dfmDataStructureList;
    }

    /**
     * 新增数据访问>数据结构配置
     * 
     * @param dfmDataStructure 数据访问>数据结构配置
     * @return 结果
     */
    @Override
    public int insertDfmDataStructure(DfmDataStructure dfmDataStructure)
    {
        redisTemplate.delete("dfmDataStructureList_"+dfmDataStructure.getInterfaceId());
        return dfmDataStructureMapper.insertDfmDataStructure(dfmDataStructure);
    }

    /**
     * 修改数据访问>数据结构配置
     * 
     * @param dfmDataStructure 数据访问>数据结构配置
     * @return 结果
     */
    @Override
    public int updateDfmDataStructure(DfmDataStructure dfmDataStructure)
    {
        redisTemplate.delete("dfmDataStructureList_"+dfmDataStructure.getInterfaceId());
        return dfmDataStructureMapper.updateDfmDataStructure(dfmDataStructure);
    }


    /**
     * 删除数据访问>数据结构配置信息
     * 
     * @param id 数据访问>数据结构配置ID
     * @return 结果
     */
    public int deleteDfmDataStructureById(Long id)
    {
        DfmDataStructure dfmDataStructure=dfmDataStructureMapper.selectDfmDataStructureById(id);
        redisTemplate.delete("dfmDataStructureList_"+dfmDataStructure.getInterfaceId());
        return dfmDataStructureMapper.deleteDfmDataStructureById(id);
    }

    @Override
    public List<Map<String, Object>> getSqlFields(DbSource dbSource,String tableName) throws SQLException {
        if(StringUtils.isEmpty(tableName)){
            return null;
        }
        StringBuffer sb = new StringBuffer();

        if("mysql".equals(dbSource.getDatabaseType())){
            sb.append(" SELECT ");
            sb.append("  t.COLUMN_NAME AS NAME, ");
            sb.append("  ( ");
            sb.append("   CASE ");
            sb.append("   WHEN t.IS_NULLABLE = 'YES' THEN ");
            sb.append("    '1' ");
            sb.append("   ELSE ");
            sb.append("    '0' ");
            sb.append("   END ");
            sb.append("  ) AS isNull, ");
            sb.append("  (t.ORDINAL_POSITION * 10) AS sort, ");
            sb.append("  t.COLUMN_COMMENT AS comments, ");
            sb.append("  t.COLUMN_TYPE AS jdbcType ");
            sb.append(" FROM ");
            sb.append("  information_schema.COLUMNS t ");
            sb.append(" WHERE ");
            sb.append("  t.TABLE_SCHEMA = (SELECT DATABASE()) ");
            sb.append(" AND t.TABLE_NAME = '"+tableName+"'   ");
            sb.append(" ORDER BY ");
            sb.append("  t.ORDINAL_POSITION ");
        }else if("sqlserver".equals(dbSource.getDatabaseType())){
            sb.append(" SELECT  ");
            sb.append("  t.COLUMN_NAME AS NAME,  ");
            sb.append("  (  ");
            sb.append("   CASE  ");
            sb.append("   WHEN t.IS_NULLABLE = 'YES' THEN  ");
            sb.append("    '1'  ");
            sb.append("   ELSE  ");
            sb.append("    '0'  ");
            sb.append("   END  ");
            sb.append("  ) AS isNull,  ");
            sb.append("  (t.ORDINAL_POSITION * 10) AS sort,  ");
            sb.append("  CONVERT(nvarchar(250),isnull(g.[VALUE], '')) AS comments,  ");
            sb.append("  (  ");
            sb.append("   t.DATA_TYPE + CASE  ");
            sb.append("   WHEN t.DATA_TYPE IN (  ");
            sb.append("    'varchar',  ");
            sb.append("    'char',  ");
            sb.append("    'nvarchar',  ");
            sb.append("    'nchar'  ");
            sb.append("   ) THEN  ");
            sb.append("    '(' + CONVERT (  ");
            sb.append("     VARCHAR,  ");
            sb.append("     t.CHARACTER_MAXIMUM_LENGTH  ");
            sb.append("    ) + ')'  ");
            sb.append("   WHEN t.DATA_TYPE IN ('numeric', 'decimal') THEN  ");
            sb.append("    '(' + CONVERT (  ");
            sb.append("     VARCHAR,  ");
            sb.append("     t.NUMERIC_PRECISION_RADIX  ");
            sb.append("    ) + ',' + CONVERT (  ");
            sb.append("     VARCHAR,  ");
            sb.append("     ISNULL(t.NUMERIC_SCALE, 0)  ");
            sb.append("    ) + ')'  ");
            sb.append("   ELSE  ");
            sb.append("    ''  ");
            sb.append("   END  ");
            sb.append("  ) AS jdbcType  ");
            sb.append(" FROM  ");
            sb.append("  INFORMATION_SCHEMA. COLUMNS t  ");
            sb.append(" INNER JOIN sys.sysobjects o ON t.TABLE_NAME = o. NAME  ");
            sb.append(" AND SCHEMA_NAME (o.uid) = t.TABLE_SCHEMA  ");
            sb.append(" LEFT JOIN sys.extended_properties g ON o.id = g.major_id  ");
            sb.append(" AND t.ORDINAL_POSITION = g.minor_id  ");
            sb.append(" AND g. NAME = 'MS_Description'  ");
            sb.append(" WHERE  ");
            sb.append("  t.TABLE_SCHEMA = (SCHEMA_NAME())  ");
            sb.append(" AND t.TABLE_NAME  = '"+tableName+"'   ");
            sb.append("  ORDER BY  ");
            sb.append("   t.ORDINAL_POSITION  ");

        }else if("oracle".equals(dbSource.getDatabaseType())){
            sb.append(" SELECT  ");
            sb.append("  t.COLUMN_NAME AS NAME  ,(  ");
            sb.append("   CASE  ");
            sb.append("   WHEN t.NULLABLE = 'Y' THEN  ");
            sb.append("    '1'  ");
            sb.append("   ELSE  ");
            sb.append("    '0'  ");
            sb.append("   END  ");
            sb.append("  ) AS isNull,  ");
            sb.append("  (t.COLUMN_ID * 10) AS sort,  ");
            sb.append("  c.COMMENTS AS comments,  ");
            sb.append("  decode(  ");
            sb.append("   t.DATA_TYPE,  ");
            sb.append("   'DATE',  ");
            sb.append("   t.DATA_TYPE || '(' || t.DATA_LENGTH || ')',  ");
            sb.append("   'VARCHAR2',  ");
            sb.append("   t.DATA_TYPE || '(' || t.DATA_LENGTH || ')',  ");
            sb.append("   'VARCHAR',  ");
            sb.append("   t.DATA_TYPE || '(' || t.DATA_LENGTH || ')',  ");
            sb.append("   'NVARCHAR2',  ");
            sb.append("   t.DATA_TYPE || '(' || t.DATA_LENGTH / 2 || ')',  ");
            sb.append("   'CHAR',  ");
            sb.append("   t.DATA_TYPE || '(' || t.DATA_LENGTH || ')',  ");
            sb.append("   'NUMBER',  ");
            sb.append("   t.DATA_TYPE || (  ");
            sb.append("    nvl2 (  ");
            sb.append("     t.DATA_PRECISION,  ");
            sb.append("     nvl2 (  ");
            sb.append("      decode(  ");
            sb.append("       t.DATA_SCALE,  ");
            sb.append("       0,  ");
            sb.append("       NULL,  ");
            sb.append("       t.DATA_SCALE  ");
            sb.append("      ),  ");
            sb.append("      '(' || t.DATA_PRECISION || ',' || t.DATA_SCALE || ')',  ");
            sb.append("      '(' || t.DATA_PRECISION || ')'  ");
            sb.append("     ),  ");
            sb.append("     '(18)'  ");
            sb.append("    )  ");
            sb.append("   ),  ");
            sb.append("   t.DATA_TYPE  ");
            sb.append("  ) AS jdbcType  ");
            sb.append(" FROM  ");
            sb.append("  user_tab_columns t,  ");
            sb.append("  user_col_comments c  ");
            sb.append(" WHERE  ");
            sb.append("  t.TABLE_NAME = c.table_name  ");
            sb.append(" AND t.COLUMN_NAME = c.column_name   ");
            sb.append(" AND t.TABLE_NAME = upper('"+tableName+"'    ");
            sb.append("  )  ");
            sb.append("  ORDER BY  ");
            sb.append("   t.COLUMN_ID  ");
        }
        List<Map<String, Object>> result = DynamicDBUtil.findList(dbSource,"",sb.toString(),new ArrayList<Object>());
        if(result.size()<1){
            throw new RuntimeException("该报表sql没有数据");
        }

        return result;
    }

    @Override
    public Long[] getAllStructureIdByInterfaceId(Long interfaceId) {
        return dfmDataStructureMapper.getAllStructureIdByInterfaceId(interfaceId);
    }

    @Override
    public int delStructureIdByInterfaceId(Long interfaceId) {
        return dfmDataStructureMapper.delStructureIdByInterfaceId(interfaceId);
    }


}
