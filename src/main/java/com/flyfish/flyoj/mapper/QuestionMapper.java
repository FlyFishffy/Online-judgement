package com.flyfish.flyoj.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.flyfish.flyoj.model.entity.Question;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
* @author 22621
* @description 针对表【question(题目)】的数据库操作Mapper
* @createDate 2025-07-01 17:06:27
* @Entity generator.domain.Question
*/
public interface QuestionMapper extends BaseMapper<Question> {

    @Override
    default int insert(Question entity) {
        return 0;
    }

    @Override
    default int deleteById(Serializable id) {
        return 0;
    }

    @Override
    default int deleteById(Question entity) {
        return 0;
    }

    @Override
    default int deleteByMap(Map<String, Object> columnMap) {
        return 0;
    }

    @Override
    default int delete(Wrapper<Question> queryWrapper) {
        return 0;
    }

    @Override
    default int deleteBatchIds(Collection<?> idList) {
        return 0;
    }

    @Override
    default int updateById(Question entity) {
        return 0;
    }

    @Override
    default int update(Question entity, Wrapper<Question> updateWrapper) {
        return 0;
    }

    @Override
    default Question selectById(Serializable id) {
        return null;
    }

    @Override
    default List<Question> selectBatchIds(Collection<? extends Serializable> idList) {
        return List.of();
    }

    @Override
    default List<Question> selectByMap(Map<String, Object> columnMap) {
        return List.of();
    }

    @Override
    default Long selectCount(Wrapper<Question> queryWrapper) {
        return 0L;
    }

    @Override
    default List<Question> selectList(Wrapper<Question> queryWrapper) {
        return List.of();
    }

    @Override
    default List<Map<String, Object>> selectMaps(Wrapper<Question> queryWrapper) {
        return List.of();
    }

    @Override
    default List<Object> selectObjs(Wrapper<Question> queryWrapper) {
        return List.of();
    }

    @Override
    default <P extends IPage<Question>> P selectPage(P page, Wrapper<Question> queryWrapper) {
        return null;
    }

    @Override
    default <P extends IPage<Map<String, Object>>> P selectMapsPage(P page, Wrapper<Question> queryWrapper) {
        return null;
    }
}




