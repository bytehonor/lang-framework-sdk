package com.bytehonor.sdk.framework.lang.bean;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.framework.lang.bean.function.ClassGetter;

public class ClassGetterTest {

    private static final Logger LOG = LoggerFactory.getLogger(ClassGetterTest.class);

    @Test
    public void test() {
        long now = System.currentTimeMillis();
        Student student = new Student();
        student.setAge(1);
        student.setNickname("boy");
        student.setId(123L);
        student.setCreateAt(now);
        student.setUpdateAt(now);

        ClassGetter<Student, ?> getter = Student::getNickname;
        Object res = getter.apply(student);

        LOG.info("getter:{} = {}", getter.toString(), res);

        assertTrue(student.getNickname().equals(res), "test");
    }

    @Test
    public void test2() {
        long now = System.currentTimeMillis();
        Student student = new Student();
        student.setAge(1);
        student.setNickname("test2");
        student.setId(123L);
        student.setCreateAt(now);
        student.setUpdateAt(now);

        String nickname = Getters.get(Student::getNickname, student);

        LOG.info("test2 {}", Getters.get(Student::getId, student));
        LOG.info("test2 {}", Getters.get(Student::getAge, student));
        LOG.info("test2 {}", Getters.get(Student::getNickname, student));

        assertTrue(student.getNickname().equals(nickname), "test2");
    }
}
