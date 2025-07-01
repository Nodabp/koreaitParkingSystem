package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dao.ParkingLogDAO;
import com.koreait.koreaitparkingsystem.dto.ParkingLogDTO;
import com.koreait.koreaitparkingsystem.util.MapperUtil;
import com.koreait.koreaitparkingsystem.vo.ParkingLogVO;
import org.modelmapper.ModelMapper;

public enum ParkingLogService {
    INSTANCE;

    private final ParkingLogDAO dao = ParkingLogDAO.INSTANCE;
    private final ModelMapper modelMapper = MapperUtil.INSTANCE.getInstance();

    public void addLog(){

    }
    public void editLog(){

    }
    public void removeLog(){

    }

}
