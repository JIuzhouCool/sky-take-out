package com.sky.annotation;

import com.sky.enumeration.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义的注解，用于标识需要自动填充字段的方法名
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface AutoFill {
    //自定义注解的本质是一个接口，所以其方法是抽象方法
    OperationType value();
    //以上是一个自定义的抽象方法，返回值是OperationType
    //在注解中定义 接口方法 , 就是 注解的属性 ;
}
