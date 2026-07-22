package com.ruoyi.mall.mapper;

import java.util.List;
import com.ruoyi.mall.domain.MallQa;

public interface MallQaMapper
{
    MallQa selectMallQaByQaId(Long qaId);

    List<MallQa> selectMallQaList(MallQa mallQa);

    int insertMallQa(MallQa mallQa);

    int updateMallQa(MallQa mallQa);

    int deleteMallQaByQaId(Long qaId);

    int deleteMallQaByQaIds(Long[] qaIds);
}
