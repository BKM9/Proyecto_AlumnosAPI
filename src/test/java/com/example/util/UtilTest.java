package com.example.util;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UtilTest {

  @Test
  void isEmpty_Null() {
    assertTrue(Util.isEmpty(null));
  }

  @Test
  void isEmpty_String() {
    assertTrue(Util.isEmpty(""));
    assertTrue(Util.isEmpty("   "));
    assertFalse(Util.isEmpty("not DATOS"));
  }

  @Test
  void isEmpty_StringBuilder() {
    assertTrue(Util.isEmpty(new StringBuilder()));
    assertTrue(Util.isEmpty(new StringBuilder("")));
    assertTrue(Util.isEmpty(new StringBuilder("   ")));
    assertFalse(Util.isEmpty(new StringBuilder("DATOS")));
  }

  @Test
  void isEmpty_List() {
    assertTrue(Util.isEmpty(new ArrayList<>()));
    assertTrue(Util.isEmpty(Collections.emptyList()));
    List<String> list = new ArrayList<>();
    list.add("item");
    assertFalse(Util.isEmpty(list));
  }

  @Test
  void isEmpty_Map() {
    assertTrue(Util.isEmpty(new HashMap<>()));
    assertTrue(Util.isEmpty(Collections.emptyMap()));
    Map<String, String> map = new HashMap<>();
    map.put("key", "value");
    assertFalse(Util.isEmpty(map));
  }

  @Test
  void isEmpty_OtherObject() {
    assertFalse(Util.isEmpty(new Object()));
    assertFalse(Util.isEmpty(123));
  }
}
