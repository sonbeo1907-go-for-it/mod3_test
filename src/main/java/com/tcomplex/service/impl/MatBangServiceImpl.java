package com.tcomplex.service.impl;

import java.time.LocalDate;
import java.util.List;
import com.tcomplex.dao.MatBangDAO;
import com.tcomplex.dao.impl.MatBangDAOImpl;
import com.tcomplex.model.MatBang;
import com.tcomplex.service.MatBangService;
import com.tcomplex.util.DateUtils;

public class MatBangServiceImpl implements MatBangService {

    private MatBangDAO matBangDAO = new MatBangDAOImpl();

    @Override
    public boolean addMatBang(MatBang mb) throws Exception {
        if (matBangDAO.isMaMBExists(mb.getMaMB())) {
            throw new Exception("Mã mặt bằng vừa thêm đã tồn tại");
        }
        LocalDate start = mb.getNgayBatDau();
        LocalDate end = mb.getNgayKetThuc();
        if (!DateUtils.isAtLeastSixMonthsLater(start, end)) {
            throw new Exception("Ngày kết thúc phải sau ngày bắt đầu ít nhất 6 tháng");
        }

        return matBangDAO.insert(mb);
    }

    @Override
    public List<MatBang> getAllOrderByArea() throws Exception {
        return matBangDAO.getAllOrderByArea();
    }

    @Override
    public List<MatBang> search(String loaiMB, Double giaTu, Double giaDen, Integer tang) throws Exception {
        return matBangDAO.search(loaiMB, giaTu, giaDen, tang);
    }

    @Override
    public boolean deleteMatBang(String maMB) throws Exception {
        if (!matBangDAO.isMaMBExists(maMB)) {
            throw new Exception("Mã mặt bằng không tồn tại");
        }
        return matBangDAO.deleteByMaMB(maMB);
    }

    @Override
    public boolean isMaMBExists(String maMB) throws Exception {
        return matBangDAO.isMaMBExists(maMB);
    }
}