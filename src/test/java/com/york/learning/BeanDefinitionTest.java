package com.york.learning;

import org.junit.jupiter.api.Test;
import org.springframework.asm.ClassReader;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.beans.factory.support.*;
import org.springframework.context.annotation.AnnotatedBeanDefinitionReader;
import org.springframework.context.annotation.ClassPathBeanDefinitionScanner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.util.Arrays;

/**
 * @author York
 */
public class BeanDefinitionTest {

    @Test
    public void testGenericBeanDefinition() {
        GenericBeanDefinition beanDefinition = new GenericBeanDefinition();
        beanDefinition.setBeanClassName("com.york.learning.User");
        beanDefinition.setScope("prototype");
        beanDefinition.setInitMethodName("init");
        MutablePropertyValues propertyValues = new MutablePropertyValues();
        propertyValues.addPropertyValue("age", 18);
        propertyValues.addPropertyValue("username", "york");
        beanDefinition.setPropertyValues(propertyValues);
    }

    @Test
    public void testRootBeanDefinition() {
        SimpleBeanDefinitionRegistry simpleBeanDefinitionRegistry = new SimpleBeanDefinitionRegistry();

        RootBeanDefinition rootBeanDefinition = new RootBeanDefinition();
        rootBeanDefinition.setBeanClassName("com.york.learning.User");
        MutablePropertyValues rootPropertyValues = new MutablePropertyValues();
        rootPropertyValues.addPropertyValue("age", 18);
        rootPropertyValues.addPropertyValue("username", "york");
        rootBeanDefinition.setPropertyValues(rootPropertyValues);
        simpleBeanDefinitionRegistry.registerBeanDefinition("user", rootBeanDefinition);

        ChildBeanDefinition childBeanDefinition = new ChildBeanDefinition("teacher");
        childBeanDefinition.setBeanClassName("com.york.learning.Teacher");
        MutablePropertyValues childPropertyValues = new MutablePropertyValues();
        childPropertyValues.addPropertyValue("tid", "y16871632583157");
        childBeanDefinition.setPropertyValues(childPropertyValues);
        simpleBeanDefinitionRegistry.registerBeanDefinition("teacher", childBeanDefinition);
    }

    @Test
    public void testRegistryByAnnotation() {
        BeanDefinitionRegistry beanDefinitionRegistry = new SimpleBeanDefinitionRegistry();

        AnnotatedBeanDefinitionReader annotatedBeanDefinitionReader = new AnnotatedBeanDefinitionReader(beanDefinitionRegistry);
        annotatedBeanDefinitionReader.registerBean(User.class);

        System.out.println(Arrays.toString(beanDefinitionRegistry.getBeanDefinitionNames()));
    }

    @Test
    public void testRegistryByClassPathScan() {
        BeanDefinitionRegistry beanDefinitionRegistry = new SimpleBeanDefinitionRegistry();

        ClassPathBeanDefinitionScanner classPathBeanDefinitionScanner = new ClassPathBeanDefinitionScanner(beanDefinitionRegistry);
        classPathBeanDefinitionScanner.scan("com.york.learning");

        System.out.println(Arrays.toString(beanDefinitionRegistry.getBeanDefinitionNames()));
    }

    @Test
    public void testAsm() throws IOException {
        Resource resource = new ClassPathResource("com/york/learning/User.class");
        ClassReader classReader = new ClassReader(resource.getInputStream());

        System.out.println(classReader.getClassName());
        System.out.println(classReader.getItem(1));
        System.out.println(classReader.getItem(2));
        System.out.println(classReader.getAccess());
    }
}
