package com.yuzhi.prs.app.project;

public record ProjectSummary(Long id, String code, String name, String status, String type,
    Long managerId) {
}
