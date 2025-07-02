package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dao.CarTypeDAO;
import com.koreait.koreaitparkingsystem.dto.CarTypeDTO;
import com.koreait.koreaitparkingsystem.util.MapperUtil;
import com.koreait.koreaitparkingsystem.vo.CarTypeVO;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.stream.Collectors;

public enum CarTypeService {
    INSTANCE;

    private final CarTypeDAO carTypeDAO = CarTypeDAO.INSTANCE;
    private final ModelMapper modelMapper = MapperUtil.INSTANCE.getInstance();

    public List<CarTypeDTO> getAllCarTypes() {
        List<CarTypeVO> vo = carTypeDAO.selectCarType();
        return vo.stream().map(carType -> modelMapper.map(carType, CarTypeDTO.class)).collect(Collectors.toList());
    }
}
