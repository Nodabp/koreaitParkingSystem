package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dao.DiscountPolicyDAO;
import com.koreait.koreaitparkingsystem.dto.DiscountPolicyDTO;
import com.koreait.koreaitparkingsystem.util.MapperUtil;
import com.koreait.koreaitparkingsystem.vo.DiscountPolicyVO;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.stream.Collectors;

public enum DiscountService {
    INSTANCE;

    private final DiscountPolicyDAO dao = DiscountPolicyDAO.INSTANCE;
    private final ModelMapper modelMapper = MapperUtil.INSTANCE.getInstance();

    // 전체 할인 정책 조회
    public List<DiscountPolicyDTO> searchAllDiscounts() {
        List<DiscountPolicyVO> vos = dao.selectAll();
        return vos.stream()
                .map(vo -> modelMapper.map(vo, DiscountPolicyDTO.class))
                .collect(Collectors.toList());
    }

    // 할인 정책 수정
    public void editDiscountPolicy(DiscountPolicyDTO dto) {
        DiscountPolicyVO vo = modelMapper.map(dto, DiscountPolicyVO.class);
        dao.update(vo);
    }
}