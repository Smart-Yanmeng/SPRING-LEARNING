package com.york.learning;

import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * @author York
 */
@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Teacher extends User {

    private String tid;
}
