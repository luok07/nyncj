package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.OptType;
import com.zdww.agro.bi.core.common.SourceType;
import com.zdww.agro.bi.core.dto.ProjectDTO;
import com.zdww.agro.bi.core.entity.ProjectInfo;
import com.zdww.agro.bi.core.mapper.ProjectMapper;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.ProjectVO;
import com.zdww.agro.utils.TimeHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.NativeWebRequest;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ProjectService extends BasicServiceImpl<ProjectMapper, ProjectInfo> {
    @Resource
    private ProjectMapper projectMapper;

    public ProjectVO findByKey(Long id) throws BusinessException {
        ProjectVO proc = BeanUtils.copy(this.getById(id), ProjectVO.class);
//        String userId = getUserId(webRequest);
//        if (Objects.equals(proc.getCreateUserId(),userId)) {
//            proc.setMemberType(MemberType.OWNER.getName());
//        } else {
//            List<Members> members = membersService.findByProjectId(proc.getId(), userId);
//            if (!CollectionUtils.isEmpty(members)) {
//                proc.setMemberType(members.get(0).getType());
//            }
//        }
        return proc;
    }

    public ProjectVO create(ProjectDTO project, NativeWebRequest webRequest) throws BusinessException {
        if (userProcNameExists(project.getName(), project.getId(), getUserId())) {
            throw new BusinessException("项目名已存在");
        }
        project.setCreateUserId(getUserId());
        project.setCreateTime(LocalDateTime.now());
        project.setUpdateTime(LocalDateTime.now());
        ProjectInfo projectInfo = BeanUtils.copy(project, ProjectInfo.class);
        projectInfo.setDeletedFlag(false);
        this.save(projectInfo);
        return BeanUtils.copy(projectInfo, ProjectVO.class);
    }

    public ProjectVO update(ProjectDTO project, NativeWebRequest webRequest) throws BusinessException {
        if (userProcNameExists(project.getName(), project.getId(), getUserId())) {
            throw new BusinessException("项目名已存在");
        }
        project.setUpdateTime(LocalDateTime.now());
        checkResourcePerm(project.getId(), SourceType.PROJECT, OptType.EDIT, project.getId());
        ProjectInfo projectInfo = BeanUtils.copy(project, ProjectInfo.class);
        this.updateById(projectInfo);
        return BeanUtils.copy(projectInfo, ProjectVO.class);
    }

    public Boolean updateStatus(Long id, Integer status) {
        ProjectInfo projectInfo = new ProjectInfo();
        projectInfo.setId(id);
        projectInfo.setStatus(status);
        this.updateById(projectInfo);
        return true;
    }

    public void del(Long id, NativeWebRequest webRequest) throws BusinessException {
        ProjectInfo proc = this.getById(id);
        if (proc == null) {
            return;
        }
        if (!Objects.equals(proc.getCreateUserId(), getUserId())) {
            throw new BusinessException("无权删除");
        }
        this.removeById(id);
    }

    public IPage<ProjectInfo> findPage(Integer page, Integer size, String name, Long workspaceId, Date startTime, Date endTime,
        String userId, Integer status, Boolean del, NativeWebRequest webRequest) {

        Page<ProjectInfo> pageInfo = new Page<ProjectInfo>(page, size);
        IPage<ProjectInfo> pageList = baseMapper.page(pageInfo, name, startTime, endTime, userId, status);
        System.out.printf("我的项目分页查询+++++++++++++"+pageList.toString());
        return pageList;
    }

    public List<ProjectVO> findList(String name, Long workspaceId, String userId, Integer status, Boolean isFull, NativeWebRequest webRequest) {
        if (userId == null) {
            userId = getUserId();
        }
        List<ProjectVO> projects = projectMapper.list(name, null, null, userId, status);
        if (null != isFull && !isFull) {
            String uid = userId;
            projects = projects.stream().filter(proc -> Objects.equals(proc.getCreateUserId(), uid)).collect(
                Collectors.toList());
        }
        return projects;
    }

    public List<ProjectVO> listProjectByDataSet(String name, String userId, Boolean isFull, NativeWebRequest webRequest) {
        if (userId == null) {
            userId = getUserId();
        }
        List<ProjectInfo> projectInfos = projectMapper.selectProjectByDataSet(name, userId, isFull);
        if (projectInfos != null) {
            return BeanUtils.copyListToList(projectInfos, ProjectVO.class);
        }
        return Collections.emptyList();
    }

    public Boolean userProcNameExists(String projectName, Long projectId, String userId) {
        ProjectInfo projectInfo = baseMapper.getOne(userId, projectName);
        return !(projectInfo == null || projectInfo.getId().equals(projectId));
    }

    public void deleteProjectInfoById(Long id) {
        this.removeById(id);
    }

}
