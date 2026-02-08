package com.example.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Util {

  public static boolean isEmpty(Object object) {
    try {
      if (object == null) {
        return true;
      }
      if (object instanceof String) {
        return object.toString().trim().length() == 0;
      }
      if (object instanceof StringBuilder) {
        return object.toString().trim().length() == 0;
      }
      if (object instanceof List<?> || object instanceof ArrayList<?>) {
        return ((List<?>) object).isEmpty();
      }
      if (object instanceof Map<?, ?> || object instanceof HashMap<?, ?>) {
        return ((Map<?, ?>) object).isEmpty();
      }
      return false;
    } catch (Exception e) {
      return false;
    }
  }
}
