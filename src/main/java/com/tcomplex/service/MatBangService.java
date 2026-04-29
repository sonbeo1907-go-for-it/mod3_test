package com.tcomplex.service;

import java.util.List;
import com.tcomplex.model.MatBang;

public interface MatBangService {
    boolean addMatBang(MatBang mb) throws Exception;
    List<MatBang> getAllOrderByArea() throws Exception;
    List<MatBang> search(String loaiMB, Double giaTu, Double giaDen, Integer tang) throws Exception;
    boolean deleteMatBang(String maMB) throws Exception;
    boolean isMaMBExists(String maMB) throws Exception;
}