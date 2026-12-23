package com.yuzhi.prs.common.security;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

class UserContextFilterTest {

  @Test
  void chineseNameSurvivesHeaderTransport() throws Exception {
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addHeader(UserContextFilter.H_USER_ID, "1");
    request.addHeader(UserContextFilter.H_NICKNAME, UserContextFilter.encode("张三 A+B"));
    AtomicReference<CurrentUser> seen = new AtomicReference<>();

    new UserContextFilter().doFilter(request, new MockHttpServletResponse(),
        (req, res) -> seen.set(UserContextHolder.get()));

    assertThat(seen.get().nickName()).isEqualTo("张三 A+B");
    assertThat(UserContextHolder.get()).isNull();
  }
}
