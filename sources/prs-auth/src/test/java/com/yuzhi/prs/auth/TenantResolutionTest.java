package com.yuzhi.prs.auth;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class TenantResolutionTest {

  @Test
  void singleTenantIsResolved() {
    assertThat(ForwardAuthController.uniqueTenant(List.of("/tenants/20", "/tenants/20/sales", "/x")))
        .isEqualTo("20");
  }

  @Test
  void missingAmbiguousOrNonNumericTenantIsRejected() {
    assertThat(ForwardAuthController.uniqueTenant(null)).isNull();
    assertThat(ForwardAuthController.uniqueTenant(List.of("/staff"))).isNull();
    assertThat(ForwardAuthController.uniqueTenant(List.of("/tenants/1", "/tenants/2"))).isNull();
    assertThat(ForwardAuthController.uniqueTenant(List.of("/tenants/default"))).isNull();
  }
}
