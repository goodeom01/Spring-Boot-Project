package com.inspireCamp7.MyspringBoot4Lab.config;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class MyEnvironment {
    String mode;
}
