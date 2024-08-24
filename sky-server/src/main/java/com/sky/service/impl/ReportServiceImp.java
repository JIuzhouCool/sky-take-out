package com.sky.service.impl;

import com.sky.dto.GoodsSalesDTO;
import com.sky.entity.Orders;
import com.sky.mapper.OrderMapper;
import com.sky.mapper.UserMapper;
import com.sky.service.ReportService;
import com.sky.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ReportServiceImp implements ReportService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private UserMapper userMapper;

    /**
     * 获取营业额数据
     *
     * @param begin
     * @param end
     * @return
     */
    @Override
    public TurnoverReportVO getTurnoverStatistics(LocalDate begin, LocalDate end) {
        //首先构造日期字符串
        List<LocalDate> list = new ArrayList<>();
        list.add(begin);
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            list.add(begin);
        }
        List<Double> turnoverList = new ArrayList<>();
        //遍历list，获取每天的营业额
        for (LocalDate date : list) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            Map map = new HashMap();
            map.put("beginTime", beginTime);
            map.put("endTime", endTime);
            map.put("status", Orders.COMPLETED);
            Double turnover = orderMapper.getSumByMap(map);
            turnover = turnover == null ? 0.0 : turnover;
            turnoverList.add(turnover);
        }
        String turnoverString = StringUtils.join(turnoverList, ",");
        //将list拼装成字符串
        String dateString = StringUtils.join(list, ",");
        TurnoverReportVO turnoverReportVO =
                TurnoverReportVO
                        .builder()
                        .dateList(dateString)
                        .turnoverList(turnoverString)
                        .build();
        return turnoverReportVO;
    }

    /**
     * 获取用户数据
     *
     * @param begin
     * @param end
     * @return
     */
    @Override
    public UserReportVO getUserStatistics(LocalDate begin, LocalDate end) {
        //构造dateList
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }
        List<Integer> newUserList = new ArrayList<>();
        List<Integer> userTotalList = new ArrayList<>();
        //遍历dateList,获取其它两个数据
        for (LocalDate date : dateList) {
            LocalDateTime dateTimeMax = LocalDateTime.of(date, LocalTime.MAX);
            LocalDateTime dateTimeMin = LocalDateTime.of(date, LocalTime.MIN);
            Map map = new HashMap();
            map.put("end", dateTimeMax);
            //调用Mapper查询数据
            Integer totalUser = userMapper.countByMap(map);
            map.put("begin", dateTimeMin);
            Integer newUser = userMapper.countByMap(map);
            newUserList.add(newUser);
            userTotalList.add(totalUser);
        }
        //将list转为字符串
        String dateString = StringUtils.join(dateList, ",");
        String newUserString = StringUtils.join(newUserList, ",");
        String userTotalString = StringUtils.join(userTotalList, ",");
        UserReportVO userReportVO =
                UserReportVO.builder()
                        .dateList(dateString)
                        .newUserList(newUserString)
                        .totalUserList(userTotalString)
                        .build();
        return userReportVO;
    }

    /**
     * 获取订单数据
     *
     * @param begin
     * @param end
     * @return
     */
    @Override
    public OrderReportVO getOrderStatistics(LocalDate begin, LocalDate end) {
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }
        List<Integer> orderTotalList = new ArrayList<>();
        List<Integer> compeleteTotalList = new ArrayList<>();
        for (LocalDate date : dateList) {
            //首先获取begin 和 end
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            Map map = new HashMap();
            map.put("beginTime", beginTime);
            map.put("endTime", endTime);
            //查询订单总数
            Integer orderTotal = orderMapper.countByMap(map);
            orderTotalList.add(orderTotal);
            map.put("status", Orders.COMPLETED);
            //查询有效订单数
            Integer compelete = orderMapper.countByMap(map);
            compeleteTotalList.add(compelete);
        }
        //利用Stream流求和
        Integer totalOrderCount = orderTotalList.stream().reduce(Integer::sum).get();
        Integer validOrderCount = compeleteTotalList.stream().reduce(Integer::sum).get();
        //计算订单完成率
        Double orderCompletionRate = 0.0;
        if (totalOrderCount != 0) {
            orderCompletionRate = validOrderCount.doubleValue() / totalOrderCount;
        }
        //将List转为String
        String dateString = StringUtils.join(dateList, ",");
        String totalString = StringUtils.join(orderTotalList, ",");
        String compeleteString = StringUtils.join(compeleteTotalList, ",");
        OrderReportVO orderReportVO = OrderReportVO
                .builder()
                .orderCompletionRate(orderCompletionRate)
                .totalOrderCount(totalOrderCount)
                .validOrderCount(validOrderCount)
                .orderCountList(totalString)
                .dateList(dateString)
                .validOrderCountList(compeleteString)
                .build();
        return orderReportVO;
    }

    /**
     * 获取销量前10
     * @param begin
     * @param end
     * @return
     */
    @Override
    public SalesTop10ReportVO getTop10(LocalDate begin, LocalDate end) {
        //构造时间
        LocalDateTime beginTime = LocalDateTime.of(begin, LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(end, LocalTime.MAX);
        List<GoodsSalesDTO> salesTop10List = orderMapper.getSalesTop10(beginTime,endTime);
        //获取list中DTO的属性封装成list,使用stream流
        List<String> nameList = salesTop10List.stream().map(GoodsSalesDTO::getName).collect(Collectors.toList());
        List<Integer> numList = salesTop10List.stream().map(GoodsSalesDTO::getNumber).collect(Collectors.toList());
        String nameString = StringUtils.join(nameList, ",");
        String numString = StringUtils.join(numList, ",");
        SalesTop10ReportVO salesTop10ReportVO =
                SalesTop10ReportVO
                        .builder()
                        .nameList(nameString)
                        .numberList(numString)
                        .build();
        return salesTop10ReportVO;
    }
}
