package com.zdww.agro.iotserver.service;

import com.zdww.agro.iotserver.entity.DataSyncTask;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.iotserver.qo.TaskUpdateQO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-19
 */
public interface DataSyncTaskService extends IService<DataSyncTask> {

    void updateTask(TaskUpdateQO taskUpdateQO);
}
