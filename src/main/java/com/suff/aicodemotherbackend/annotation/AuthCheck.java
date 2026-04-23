package com.suff.aicodemotherbackend.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 用来给接口 “上锁”，指定哪些角色（管理员 / 普通用户）才能访问
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)//这个注解会被保留到程序运行时，JVM 在运行时可以通过反射读取到它
public @interface AuthCheck {

    /**
     * 必须有某个角色
     */
    String mustRole() default "";//mustRole()默认是空的
}
