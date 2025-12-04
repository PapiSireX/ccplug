package com.pollak.plugin.utils;

import java.util.regex.Pattern;

public class Utils {
   public static boolean isValidHexColor(String color) {
      return Pattern.matches("([a-fA-F0-9]{6}|[a-fA-F0-9]{3})$", color);
   }
}
