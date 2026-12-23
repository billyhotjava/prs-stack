package com.yuzhi.prs.common.web;

import java.util.List;

/** 统一分页响应。total 用 long，JSON 中按全局约定输出为字符串。 */
public record PageResult<T>(int page, int size, long total, List<T> list) {
}
