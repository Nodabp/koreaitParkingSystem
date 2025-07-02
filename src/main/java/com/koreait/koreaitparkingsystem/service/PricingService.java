package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dao.PricingPolicyDAO;
import com.koreait.koreaitparkingsystem.dto.PricingPolicyDTO;
import com.koreait.koreaitparkingsystem.util.MapperUtil;
import com.koreait.koreaitparkingsystem.vo.PricingPolicyVO;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public enum PricingService {
    INSTANCE;

    private final PricingPolicyDAO dao = PricingPolicyDAO.INSTANCE;
    private final ModelMapper modelMapper = MapperUtil.INSTANCE.getInstance();

    public void editPricingPolicy(PricingPolicyDTO pricingPolicyDTO) {
        PricingPolicyVO vo = modelMapper.map(pricingPolicyDTO,PricingPolicyVO.class);
        dao.updatePolicy(vo);
    }

    public List<PricingPolicyDTO> searchAllPolicies() {
        List<PricingPolicyVO> vos = dao.selectAllPolicies();
//        return vos.stream().map(vo -> modelMapper.map(vo, PricingPolicyDTO.class)).collect(Collectors.toList()); 자바 구버전용...
        return vos.stream()
                .map(vo -> modelMapper.map(vo, PricingPolicyDTO.class))
                .toList(); // .collect(Collectors.toList()) 를 대체함.
    }
    public int searchPriceById(int id){
        return dao.selectPriceById(id);
    }

}

