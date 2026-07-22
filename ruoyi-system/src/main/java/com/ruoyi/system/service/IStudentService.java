package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Student;

/**
 * 学生信息 服务层
 *
 * @author ruoyi
 */
public interface IStudentService
{
    /**
     * 查询学生信息
     *
     * @param studentId 学生ID
     * @return 学生信息
     */
    public Student selectStudentByStudentId(Long studentId);

    /**
     * 查询学生信息列表
     *
     * @param student 学生信息
     * @return 学生信息集合
     */
    public List<Student> selectStudentList(Student student);

    /**
     * 新增学生信息
     *
     * @param student 学生信息
     * @return 结果
     */
    public int insertStudent(Student student);

    /**
     * 修改学生信息
     *
     * @param student 学生信息
     * @return 结果
     */
    public int updateStudent(Student student);

    /**
     * 批量删除学生信息
     *
     * @param studentIds 需要删除的学生ID
     * @return 结果
     */
    public int deleteStudentByStudentIds(Long[] studentIds);

    /**
     * 删除学生信息
     *
     * @param studentId 学生ID
     * @return 结果
     */
    public int deleteStudentByStudentId(Long studentId);
}
