package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dao.ParkingLogDAO;
import com.koreait.koreaitparkingsystem.dto.ParkingLogDTO;
import com.koreait.koreaitparkingsystem.util.MapperUtil;
import com.koreait.koreaitparkingsystem.vo.ParkingLogVO;
import org.modelmapper.ModelMapper;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

public enum ParkingLogService {
    INSTANCE;

    private final ParkingLogDAO dao = ParkingLogDAO.INSTANCE;
    private final ModelMapper modelMapper = MapperUtil.INSTANCE.getInstance();

    // CREATE
    public void addParkingLog(ParkingLogDTO dto) {
        ParkingLogVO vo = modelMapper.map(dto, ParkingLogVO.class);
        dao.insertEntry(vo);
    }

    // UPDATE
    public void editExitLog(String carNumber, LocalDateTime outTime, int fee) {
        dao.updateExit(carNumber, Timestamp.valueOf(outTime), fee);
    }

    // READ
    public ParkingLogDTO searchActiveLog(String carNumber) {
        ParkingLogVO vo = dao.selectActiveLogByCarNumber(carNumber);
        return vo != null ? modelMapper.map(vo, ParkingLogDTO.class) : null;
    }

    public ParkingLogDTO searchLastLog(String carNumber) {
        ParkingLogVO vo = dao.selectLastLogByCarNumber(carNumber);
        return vo != null ? modelMapper.map(vo, ParkingLogDTO.class) : null;
    }

    public List<ParkingLogDTO> searchLongTermLogs(int hours) {
        List<ParkingLogVO> vos = dao.selectLongTermParked(hours);
        return vos.stream()
                .map(vo -> modelMapper.map(vo, ParkingLogDTO.class))
                .toList();
    }

    public List<ParkingLogDTO> searchAllLogs() {
        List<ParkingLogVO> vos = dao.selectAllLog();
        return vos.stream()
                .map(vo -> modelMapper.map(vo, ParkingLogDTO.class))
                .toList();
    }

    // DELETE (예정)
    public void removeLog(int id) {
        // 추후 구현 시 DAO에 deleteById 추가
    }
}
