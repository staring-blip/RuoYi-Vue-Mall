package com.ruoyi.mall.service;

import java.util.List;
import com.ruoyi.mall.domain.MallQa;

public interface IMallQaService
{
    MallQa selectMallQaByQaId(Long qaId);

    List<MallQa> selectMallQaList(MallQa mallQa);

    int insertMallQa(MallQa mallQa);

    int updateMallQa(MallQa mallQa);

    int deleteMallQaByQaIds(Long[] qaIds);

    int deleteMallQaByQaId(Long qaId);
}
