package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.result.PageResult;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class DishServiceImp implements DishService {
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private DishFlavorMapper dishFlavorMapper;
    /**
     * 新增菜品和口味数据
     * @param dishDTO
     */
    //因为需要操作两个表，所以需要加上事务注解@Transactional
    @Override
    @Transactional
    public void saveWithFlavor(DishDTO dishDTO) {
        //首先操作Dish,在菜品表中插入数据
        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDTO,dish);
        dishMapper.insert(dish);
        //获取到insert语句生成主键值的dishId，使用到动态SQL的两个属性，useGeneratedKeys="true" keyProperty="id"
        Long id = dish.getId();
        //在口味表中插入N条数据
        //首先拿到口味的集合
        List<DishFlavor> flavors = dishDTO.getFlavors();
        //首先判断flavors是否为空
        if(flavors!=null && flavors.size()>0){
            //首先对dishid进行赋值
            flavors.forEach(dishFlavor->{
                dishFlavor.setDishId(id);
            });
            //插入n条数据
            dishFlavorMapper.insertBatch(flavors);
        }
    }

    /**
     * 菜品分页查询
     * @param dishPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO) {
        PageHelper.startPage(dishPageQueryDTO.getPage(),dishPageQueryDTO.getPageSize());
        Page<DishVO> page = dishMapper.pageQuery(dishPageQueryDTO);
        return new PageResult(page.getTotal(),page.getResult());
    }
}
