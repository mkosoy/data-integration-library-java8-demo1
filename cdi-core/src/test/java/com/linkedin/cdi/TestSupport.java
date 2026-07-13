// Copyright 2021 LinkedIn Corporation. All rights reserved.
// Licensed under the BSD-2 Clause license.
// See LICENSE in the project root for license information.

package com.linkedin.cdi;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class TestSupport {
  private TestSupport() {
  }

  public static <T> T invokeMethod(Object target, String methodName, Object... args) {
    try {
      Method method = findMethod(target.getClass(), methodName, args.length);
      method.setAccessible(true);
      @SuppressWarnings("unchecked")
      T value = (T) method.invoke(target, args);
      return value;
    } catch (ReflectiveOperationException e) {
      throw new RuntimeException(e);
    }
  }

  public static void setField(Object target, String fieldName, Object value) {
    try {
      Field field = findField(target.getClass(), fieldName);
      field.setAccessible(true);
      field.set(target, value);
    } catch (ReflectiveOperationException e) {
      throw new RuntimeException(e);
    }
  }

  private static Method findMethod(Class<?> type, String methodName, int argCount) throws NoSuchMethodException {
    Class<?> current = type;
    while (current != null) {
      for (Method method : current.getDeclaredMethods()) {
        if (method.getName().equals(methodName) && method.getParameterCount() == argCount) {
          return method;
        }
      }
      current = current.getSuperclass();
    }
    throw new NoSuchMethodException(methodName);
  }

  private static Field findField(Class<?> type, String fieldName) throws NoSuchFieldException {
    Class<?> current = type;
    while (current != null) {
      try {
        return current.getDeclaredField(fieldName);
      } catch (NoSuchFieldException e) {
        current = current.getSuperclass();
      }
    }
    throw new NoSuchFieldException(fieldName);
  }
}
