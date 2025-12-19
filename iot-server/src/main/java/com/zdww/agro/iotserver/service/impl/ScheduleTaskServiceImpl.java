package com.zdww.agro.iotserver.service.impl;

import com.zdww.agro.iotserver.entity.DataSyncTask;
import com.zdww.agro.iotserver.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.ScheduledFuture;

@Slf4j
@Service
public class ScheduleTaskServiceImpl implements ScheduleTaskService, InitializingBean {

    @Autowired
    private DataSyncTaskService dataSyncTaskService;
    @Autowired
    private BasicDataSyncService basicDataSyncService;
    @Autowired
    private DeviceHisDataSyncService deviceHisDataSyncService;
    @Autowired
    private DeviceDataSendToProvinceService deviceDataSendToProvinceService;

    private ScheduledFuture<?> future001;
    private ScheduledFuture<?> future002;
    private ScheduledFuture<?> future003;
    private ScheduledFuture<?> futureProvince030;
    private ScheduledFuture<?> futureProvince1440;
    private ScheduledFuture<?> futureProvince015;
    private ScheduledFuture<?> futureProvince360;

    @Resource(name = "myThreadPoolTaskScheduler")
    private ThreadPoolTaskScheduler threadPoolTaskScheduler;

    @Override
    public void excuteOnce() {
        basicDataSyncService.syncCatolog();
        basicDataSyncService.syncDepertment();
        basicDataSyncService.syncDevice();
        basicDataSyncService.syncDeviceLastData();
    }

    @Override
    public void excuteLastData() {
        basicDataSyncService.syncDeviceLastData();

    }

    @Override
    public void excuteDevice() {
        basicDataSyncService.syncDevice();
    }

    @Override
    public void excuteGetDeviceInfo() {
        basicDataSyncService.excuteGetDeviceInfo();
    }

    @Override
    public void excuteGetDeviceDataInfo(String sbbh) {
        basicDataSyncService.excuteGetDeviceDataInfo(sbbh);
    }

    @Override
    public boolean startCorn(String taskCode) {
        if("001".equals(taskCode)) {
            return startTask001();
        } else if ("002".equals(taskCode)){
            return startTask002();
        } else if ("003".equals(taskCode)){
            return startTask003();
        } else if("p030".equals(taskCode)){
            return startTaskP030();
        }else if("p1440".equals(taskCode)){
            return startTaskP1440();
        }else if("p015".equals(taskCode)){
            return startTaskP015();
        }else if("p360".equals(taskCode)){
            return startTaskP360();
        }else{
            return false;
        }
    }

    @Override
    public boolean stopCorn(String taskCode) {
        if("001".equals(taskCode)) {
            return stopTask001();
        } else if ("002".equals(taskCode)){
            return stopTask002();
        } else if ("003".equals(taskCode)){
            return stopTask003();
        }else if("p030".equals(taskCode)){
            return stopTaskP030();
        }else if("p1440".equals(taskCode)){
            return stopTaskP1440();
        }else if("p015".equals(taskCode)){
            return stopTaskP015();
        }else if("p360".equals(taskCode)){
            return stopTaskP360();
        }else{
            return false;
        }
    }
    private boolean startTask001(){
        DataSyncTask dataSyncTask = dataSyncTaskService.lambdaQuery().eq(DataSyncTask::getCode, "001").one();
        if (future001 != null) {
            future001.cancel(true);
            log.info("定时任务001已停止");
        }

        String cornConfig = dataSyncTask.getCrons();
        future001 = threadPoolTaskScheduler.schedule(new SyncBasicDataTaskRunnable(), new CronTrigger(cornConfig));
        dataSyncTask.setState("1");
        dataSyncTaskService.updateById(dataSyncTask);
        log.info("定时任务001开启");
        return false;
    }

    private boolean startTask002(){
        DataSyncTask dataSyncTask = dataSyncTaskService.lambdaQuery().eq(DataSyncTask::getCode, "002").one();
        if (future002 != null) {
            future002.cancel(true);
            log.info("定时任务002已停止");
        }

        String cornConfig = dataSyncTask.getCrons();
        future002 = threadPoolTaskScheduler.schedule(new SyncLastDataTaskRunnable(), new CronTrigger(cornConfig));
        dataSyncTask.setState("1");
        dataSyncTaskService.updateById(dataSyncTask);
        log.info("定时任务002开启");
        return false;
    }

    private boolean startTask003(){
        DataSyncTask dataSyncTask = dataSyncTaskService.lambdaQuery().eq(DataSyncTask::getCode, "003").one();
        if (future003 != null) {
            future003.cancel(true);
            log.info("定时任务003已停止");
        }

        String cornConfig = dataSyncTask.getCrons();
        future003 = threadPoolTaskScheduler.schedule(new SyncDeviceHisDataTaskRunnable(), new CronTrigger(cornConfig));
        dataSyncTask.setState("1");
        dataSyncTaskService.updateById(dataSyncTask);
        log.info("定时任务003开启");
        return false;
    }

    private boolean startTaskP030(){
        DataSyncTask dataSyncTask = dataSyncTaskService.lambdaQuery().eq(DataSyncTask::getCode, "p030").one();
        if (futureProvince030 != null) {
            futureProvince030.cancel(true);
            log.info("定时任务030已停止");
        }

        String cornConfig = dataSyncTask.getCrons();
        futureProvince030 = threadPoolTaskScheduler.schedule(new SyncSendToProvinceP030TaskRunnable(), new CronTrigger(cornConfig));
        dataSyncTask.setState("1");
        dataSyncTaskService.updateById(dataSyncTask);
        log.info("定时任务030开启");
        return false;
    }

    private boolean startTaskP1440(){
        DataSyncTask dataSyncTask = dataSyncTaskService.lambdaQuery().eq(DataSyncTask::getCode, "p1440").one();
        if (futureProvince1440 != null) {
            futureProvince1440.cancel(true);
            log.info("定时任务p1440已停止");
        }

        String cornConfig = dataSyncTask.getCrons();
        futureProvince1440 = threadPoolTaskScheduler.schedule(new SyncSendToProvinceP1440TaskRunnable(), new CronTrigger(cornConfig));
        dataSyncTask.setState("1");
        dataSyncTaskService.updateById(dataSyncTask);
        log.info("定时任务p1440开启");
        return false;
    }

    private boolean startTaskP015(){
        DataSyncTask dataSyncTask = dataSyncTaskService.lambdaQuery().eq(DataSyncTask::getCode, "p015").one();
        if (futureProvince015 != null) {
            futureProvince015.cancel(true);
            log.info("定时任务p015已停止");
        }

        String cornConfig = dataSyncTask.getCrons();
        futureProvince015 = threadPoolTaskScheduler.schedule(new SyncSendToProvinceP015TaskRunnable(), new CronTrigger(cornConfig));
        dataSyncTask.setState("1");
        dataSyncTaskService.updateById(dataSyncTask);
        log.info("定时任务p015开启");
        return false;
    }

    private boolean startTaskP360(){
        DataSyncTask dataSyncTask = dataSyncTaskService.lambdaQuery().eq(DataSyncTask::getCode, "p360").one();
        if (futureProvince360 != null) {
            futureProvince360.cancel(true);
            log.info("定时任务p360已停止");
        }

        String cornConfig = dataSyncTask.getCrons();
        futureProvince360 = threadPoolTaskScheduler.schedule(new SyncSendToProvinceP360TaskRunnable(), new CronTrigger(cornConfig));
        dataSyncTask.setState("1");
        dataSyncTaskService.updateById(dataSyncTask);
        log.info("定时任务p360开启");
        return false;
    }



    private boolean stopTask001(){
        if (future001 != null) {
            future001.cancel(true);
            log.info("定时任务001已停止");
        }
        dataSyncTaskService.lambdaUpdate().eq(DataSyncTask::getCode,"001").set(DataSyncTask::getState,"0").update();
        return false;
    }

    private boolean stopTask002(){
        if (future002 != null) {
            future002.cancel(true);
            log.info("定时任务002已停止");
        }
        dataSyncTaskService.lambdaUpdate().eq(DataSyncTask::getCode,"002").set(DataSyncTask::getState,"0").update();
        return false;
    }

    private boolean stopTask003(){
        if (future003 != null) {
            future003.cancel(true);
            log.info("定时任务003已停止");
        }
        dataSyncTaskService.lambdaUpdate().eq(DataSyncTask::getCode,"003").set(DataSyncTask::getState,"0").update();
        return false;
    }
    private boolean stopTaskP030(){
        if (futureProvince030 != null) {
            futureProvince030.cancel(true);
            log.info("定时任务030已停止");
        }
        dataSyncTaskService.lambdaUpdate().eq(DataSyncTask::getCode,"p030").set(DataSyncTask::getState,"0").update();
        return false;
    }

    private boolean stopTaskP1440(){
        if (futureProvince1440 != null) {
            futureProvince1440.cancel(true);
            log.info("定时任务p1440已停止");
        }
        dataSyncTaskService.lambdaUpdate().eq(DataSyncTask::getCode,"p1440").set(DataSyncTask::getState,"0").update();
        return false;
    }

    private boolean stopTaskP015(){
        if (futureProvince015 != null) {
            futureProvince015.cancel(true);
            log.info("定时任务p015已停止");
        }
        dataSyncTaskService.lambdaUpdate().eq(DataSyncTask::getCode,"p015").set(DataSyncTask::getState,"0").update();
        return false;
    }
    private boolean stopTaskP360(){
        if (futureProvince360 != null) {
            futureProvince360.cancel(true);
            log.info("定时任务p360已停止");
        }
        dataSyncTaskService.lambdaUpdate().eq(DataSyncTask::getCode,"p360").set(DataSyncTask::getState,"0").update();
        return false;
    }



    public class SyncBasicDataTaskRunnable implements Runnable {

        @Override
        public void run() {
            basicDataSyncService.syncCatolog();
            basicDataSyncService.syncDepertment();
            basicDataSyncService.syncDevice();
        }
    }

    public class SyncLastDataTaskRunnable implements Runnable {

        @Override
        public void run() {
            basicDataSyncService.syncDeviceOnlineState();
            basicDataSyncService.syncDeviceLastData();
        }
    }

    public class SyncDeviceHisDataTaskRunnable implements Runnable {

        @Override
        public void run() {
            deviceHisDataSyncService.syncDeviceHisData();
        }
    }


    public class SyncSendToProvinceP030TaskRunnable implements Runnable{
        @Override
        public void run(){
            deviceDataSendToProvinceService.sendDeviceToProvince("30");

        }
    }

    public class SyncSendToProvinceP1440TaskRunnable implements Runnable{
        @Override
        public void run(){
            deviceDataSendToProvinceService.sendDeviceToProvince("1440");
        }
    }

    public class SyncSendToProvinceP015TaskRunnable implements Runnable{
        @Override
        public void run(){
            deviceDataSendToProvinceService.sendDeviceToProvince("15");
        }
    }

    public class SyncSendToProvinceP360TaskRunnable implements Runnable{
        @Override
        public void run(){
            deviceDataSendToProvinceService.sendDeviceToProvince("360");
        }
    }


    /**
     * 项目启动后自动启动定时任务
     * @throws Exception
     */
    @Override
    public void afterPropertiesSet() throws Exception {
        this.startTask001();
        this.startTask002();
        this.startTask003();
        this.startTaskP030();
        this.startTaskP1440();
        this.startTaskP015();
        this.startTaskP360();
    }

}
