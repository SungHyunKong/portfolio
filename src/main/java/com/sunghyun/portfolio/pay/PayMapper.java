package com.sunghyun.portfolio.pay;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface PayMapper {
    void insert(Pay pay);
    List<Pay> findWaiting();
    List<Pay> findDone();
    Pay findById(int payCode);
    void updateStatus(@Param("payCode") int payCode,
                      @Param("status") String status,
                      @Param("admin") String admin);
}
