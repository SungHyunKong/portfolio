package com.sunghyun.portfolio.pay;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PayService {

    private final PayMapper payMapper;

    public void write(Pay pay) { payMapper.insert(pay); }
    public List<Pay> waitingList() { return payMapper.findWaiting(); }
    public List<Pay> doneList() { return payMapper.findDone(); }
    public Pay detail(int payCode) { return payMapper.findById(payCode); }

    public void approve(int payCode, String admin) {
        payMapper.updateStatus(payCode, "APPROVED", admin);
    }

    public void reject(int payCode, String admin) {
        payMapper.updateStatus(payCode, "REJECTED", admin);
    }
}
