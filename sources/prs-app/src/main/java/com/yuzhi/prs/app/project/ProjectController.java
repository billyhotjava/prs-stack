package com.yuzhi.prs.app.project;

import com.yuzhi.prs.common.web.PageResult;
import com.yuzhi.prs.common.web.R;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class ProjectController {

  private final ProjectQueryService projects;

  ProjectController(ProjectQueryService projects) {
    this.projects = projects;
  }

  @GetMapping("/api/v1/projects")
  R<PageResult<ProjectSummary>> list(
      @RequestParam(defaultValue = "") String status,
      @RequestParam(defaultValue = "") String type,
      @RequestParam(defaultValue = "1") @Min(1) int page,
      @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) {
    return R.ok(projects.list(status, type, page, size));
  }
}
