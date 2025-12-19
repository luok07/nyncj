package com.zdww.agro.iotserver.service.impl;

import com.zdww.agro.iotserver.entity.DataSyncTask;
import com.zdww.agro.iotserver.mapper.DataSyncTaskMapper;
import com.zdww.agro.iotserver.qo.TaskUpdateQO;
import com.zdww.agro.iotserver.service.DataSyncTaskService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-19
 */
@Service
public class DataSyncTaskServiceImpl extends ServiceImpl<DataSyncTaskMapper, DataSyncTask> implements DataSyncTaskService {

    @Override
    public void updateTask(TaskUpdateQO taskUpdateQO) {
        this.lambdaUpdate().eq(DataSyncTask::getId, taskUpdateQO.getId())
                .set(DataSyncTask::getRemark, taskUpdateQO.getRemark())
                .set(DataSyncTask::getCrons, taskUpdateQO.getCrons())
                .update();
    }
}
