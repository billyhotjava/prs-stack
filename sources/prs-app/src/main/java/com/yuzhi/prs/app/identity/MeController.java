package com.yuzhi.prs.app.identity;

import com.yuzhi.prs.common.security.CurrentUser;
import com.yuzhi.prs.common.security.UserContextHolder;
import com.yuzhi.prs.common.web.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class MeController {

  @GetMapping("/api/v1/me")
  R<CurrentUser> me() {
    return R.ok(UserContextHolder.get());
  }
}
