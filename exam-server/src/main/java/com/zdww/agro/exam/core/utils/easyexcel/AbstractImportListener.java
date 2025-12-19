package com.zdww.agro.exam.core.utils.easyexcel;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.read.listener.ReadListener;
import com.alibaba.excel.util.ListUtils;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import com.zdww.agro.exam.core.exception.UtilException;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author mjl
 */
@Slf4j
public abstract class AbstractImportListener<T extends BaseEntity> implements ReadListener<T> {

    /**
     * 每隔5条存储数据库，实际使用中可以100条，然后清理list ，方便内存回收
     */
    //TODO 需要优化，考虑如何检查异常数据
    private static final int BATCH_COUNT = 10000;

    @Getter
    private long totalCount = 0;

    /**
     * 缓存的数据
     */
    private List<T> cachedDataList = ListUtils.newArrayListWithExpectedSize(batchSaveSize());

    protected int batchSaveSize() {
        return BATCH_COUNT;
    }

    /**
     * 这个每一条数据解析都会来调用
     *
     * @param data    one row value. Is is same as {@link AnalysisContext#readRowHolder()}
     * @param context
     */
    @Override
    public void invoke(T data, AnalysisContext context) {
        log.info("解析到一条数据:{}", JSON.toJSONString(data));
        String msg = validateFieldsAndShowMsg(data, context.readRowHolder().getRowIndex());
        if ("success".equals(msg)) {
            //校验数据是否满足导入要求
            final boolean ifDataValid = checkIfDataValid(data);
            if (!ifDataValid) {
                return;
            }
            data = wrapDataIfNecessary(data);
            totalCount += 1;
            cachedDataList.add(data);
            // 达到BATCH_COUNT了，需要去存储一次数据库，防止数据几万条数据在内存，容易OOM
            if (cachedDataList.size() >= batchSaveSize()) {
                saveData(Lists.newArrayList(cachedDataList));
                // 存储完成清理 list
                cachedDataList = ListUtils.newArrayListWithExpectedSize(batchSaveSize());
            }
        } else {
            throw new UtilException("导入失败：" + msg);
        }
    }

    /**
     * 填充必要字段，比如一些其他表的ID等
     *
     * @param data
     * @return
     */
    protected abstract T wrapDataIfNecessary(T data);

    /**
     * 校验数据是否合法，比如导入数据某些名称是否在本系统中已存在
     *
     * @param data
     * @return
     */
    protected abstract boolean checkIfDataValid(T data);

    /**
     * 所有数据解析完成了 都会来调用
     *
     * @param context
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 这里也要保存数据，确保最后遗留的数据也存储到数据库
        saveData(Lists.newArrayList(cachedDataList));
        AbstractImportListener.log.info("所有数据解析完成！");
    }

    /**
     * 保存数据
     *
     * @param dataList
     */
    protected abstract void saveData(List<T> dataList);

    /**
     * 验证字段并通过异常抛出提示信息
     *
     * @param data   数据实体
     * @param rowNum excel行号
     * @return
     */
    protected String validateFieldsAndShowMsg(T data, int rowNum) {
        return "success";
    }
}
