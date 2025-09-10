package com.huacai.housekeeping.service.impl;

import java.util.List;

import com.huacai.common.utils.DateUtils;
import com.huacai.common.utils.uuid.IdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.huacai.housekeeping.mapper.StaffMapper;
import com.huacai.housekeeping.domain.Staff;
import com.huacai.housekeeping.service.IStaffService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

/**
 * 服务人员Service业务层处理
 *
 * @author wcy
 * @date 2025-07-17
 */
@Service
public class StaffServiceImpl implements IStaffService {
    @Autowired
    private StaffMapper staffMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询服务人员
     *
     * @param staffId 服务人员主键
     * @return 服务人员
     */
    @Override
    public Staff selectStaffByStaffId(String staffId) {
        return staffMapper.selectStaffByStaffId(staffId);
    }

    /**
     * 查询服务人员列表
     *
     * @param staff 服务人员
     * @return 服务人员
     */
    @Override
    public List<Staff> selectStaffList(Staff staff) {
        return staffMapper.selectStaffList(staff);
    }

    /**
     * 新增服务人员
     *
     * @param staff 服务人员
     * @return 结果
     */
    @Override
    public int insertStaff(Staff staff) {
        staff.setCreateTime(DateUtils.getNowDate());
        staff.setStaffId(IdUtils.fastSimpleUUID());
        return staffMapper.insertStaff(staff);
    }

    /**
     * 批量新增服务人员
     *
     * @param staffs 服务人员List
     * @return 结果
     */
    @Override
    public int batchInsertStaff(List<Staff> staffs) {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(staffs)) {
            try {
                for (int i = 0; i < staffs.size(); i++) {
                    for (Staff staff : staffs) {
                        staff.setStaffId(IdUtils.fastSimpleUUID());
                    }
                    int row = staffMapper.insertStaff(staffs.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i > 0 && i % 100 == 0) || i == staffs.size() - 1;
                    if (bool) {
                        sqlSession.commit();
                        sqlSession.clearCache();
                    }
                    count = i + 1;
                }
            } catch (Exception e) {
                e.printStackTrace();
                // 没有提交的数据可以回滚
                sqlSession.rollback();
            } finally {
                sqlSession.close();
                return count;
            }
        }
        return count;
    }

    /**
     * 修改服务人员
     *
     * @param staff 服务人员
     * @return 结果
     */
    @Override
    public int updateStaff(Staff staff) {
        return staffMapper.updateStaff(staff);
    }

    /**
     * 批量删除服务人员
     *
     * @param staffIds 需要删除的服务人员主键
     * @return 结果
     */
    @Override
    public int deleteStaffByStaffIds(String[] staffIds) {
        return staffMapper.deleteStaffByStaffIds(staffIds);
    }

    /**
     * 删除服务人员信息
     *
     * @param staffId 服务人员主键
     * @return 结果
     */
    @Override
    public int deleteStaffByStaffId(String staffId) {
        return staffMapper.deleteStaffByStaffId(staffId);
    }
}
