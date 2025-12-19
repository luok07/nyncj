package com.zdww.agro.bi.core.util;

import cn.hutool.core.bean.BeanUtil;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class BeanUtils {

  public static <T> T copy(final Object source, Class<T> tClass) {
    return BeanUtil.copyProperties(source, tClass);
  }

  public static <E, V> List<V> copyListToList(List<E> source, Class<V> clazz) {
    if (source == null) {
      return Collections.emptyList();
    }
    return source.stream().map(pojo -> BeanUtil.copyProperties(pojo, clazz))
        .collect(Collectors.toList());
  }
}
