package com.york.learning;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;

/**
 * @author York
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
//@Scope(
//        scopeName = "user",
//        proxyMode = ScopedProxyMode.TARGET_CLASS
//)
public class User {

    private String username;

    private Integer age;
}
