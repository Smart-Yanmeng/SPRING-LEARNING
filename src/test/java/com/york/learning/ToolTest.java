package com.york.learning;

import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.beans.factory.support.DefaultSingletonBeanRegistry;
import org.springframework.beans.factory.support.GenericBeanDefinition;
import org.springframework.core.ResolvableType;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.util.Arrays;
import java.util.Objects;

/**
 * @author York
 */
public class ToolTest {

    @Test
    public void testIntrospect() throws IntrospectionException {
        BeanInfo beanInfo = Introspector.getBeanInfo(User.class, Object.class);

        System.out.println(Arrays.toString(beanInfo.getMethodDescriptors()));
        PropertyDescriptor[] propertyDescriptors = beanInfo.getPropertyDescriptors();
        for (PropertyDescriptor propertyDescriptor : propertyDescriptors) {
            System.out.println(propertyDescriptor.getName());
            System.out.println(propertyDescriptor.getReadMethod());
            System.out.println(propertyDescriptor.getWriteMethod());
            System.out.println(propertyDescriptor.getPropertyType());
        }
    }

    @Test
    public void testBeanWrapper() throws ClassNotFoundException {
        GenericBeanDefinition beanDefinition = new GenericBeanDefinition();
        beanDefinition.setBeanClassName("com.york.learning.User");
        MutablePropertyValues propertyValues = new MutablePropertyValues();
        propertyValues.addPropertyValue("username", "york");
        propertyValues.addPropertyValue("age", 18);
        beanDefinition.setPropertyValues(propertyValues);

        Class<?> beanClass = Class.forName(beanDefinition.getBeanClassName());
        BeanWrapper beanWrapper = new BeanWrapperImpl(beanClass);
        beanWrapper.setPropertyValues(beanDefinition.getPropertyValues());
        Object wrappedInstance = beanWrapper.getWrappedInstance();

        System.out.println(wrappedInstance);
    }

    @Test
    public void testTypeResolvableType() throws NoSuchFieldException {
        ResolvableType resolvableType = ResolvableType.forField(DefaultSingletonBeanRegistry.class.getDeclaredField("singletonObjects"));
        System.out.println(Arrays.toString(resolvableType.getGenerics()));
        System.out.println(Arrays.toString(resolvableType.getInterfaces()));
        System.out.println(Arrays.toString(resolvableType.resolveGenerics()));

        Class<?> resolve = resolvableType.resolve();
        System.out.println(Objects.requireNonNull(resolvableType.getRawClass()).getName());
        System.out.println(resolve);
    }
}
