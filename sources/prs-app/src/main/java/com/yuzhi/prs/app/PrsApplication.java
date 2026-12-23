package com.yuzhi.prs.app;

import com.yuzhi.prs.common.PrsCommonConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

/** PRS 模块化单体。本包的每个直接子包是一个业务模块，边界由 ModularityTest 强制。 */
@SpringBootApplication
@Import(PrsCommonConfig.class)
public class PrsApplication {

  public static void main(String[] args) {
    SpringApplication.run(PrsApplication.class, args);
  }
}
