package com.pollak.plugin.extras;

import com.eu.habbo.Emulator;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Extras {
   private static final Logger LOGGER = LoggerFactory.getLogger(Extras.class);

   public static void init() throws Exception {
      checkDatabase();
      registerTexts();
   }

   private static void registerTexts() throws Exception {
      Emulator.getTexts().register("commands.keys.cmd_colorable_furnis", "colorablefurnis;colorfurni;colorfurnis");
      Emulator.getTexts().register("commands.description.cmd_colorable_furnis", "");
      Emulator.getTexts().register("commands.cmd_colorable_furnis.missing_option.message", "Oops, you need write the option. (color1, color2, both, reset)");
      Emulator.getTexts().register("commands.cmd_colorable_furnis.colors_reseted.message", "Colors reseted!");
      Emulator.getTexts().register("commands.cmd_colorable_furnis.missing_hex_color.message", "Oops, you need write the hex color.");
      Emulator.getTexts().register("commands.cmd_colorable_furnis.invalid_hex_color.message", "Oops, this is not an valid color!");
      Emulator.getTexts().register("commands.cmd_colorable_furnis.invalid_color_type.message", "Oops, invalid color type!");
      Emulator.getTexts().register("commands.cmd_colorable_furnis.message", "You can click now twice on your custom furni to change the color!");
      Emulator.getTexts().register("commands.cmd_colorable_furnis.color_changed.message", "The item %itemname% updated with the colors (%colors%)!");
      Emulator.getTexts().reload();
   }

   private static boolean registerPermission(String name, boolean defaultReturn) {
      try {
         Connection connection = Emulator.getDatabase().getDataSource().getConnection();

         boolean var4;
         try {
            PreparedStatement statement = connection.prepareStatement("ALTER TABLE `permissions` ADD `" + name + "` ENUM('0', '1') NOT NULL DEFAULT '1';");

            try {
               statement.execute();
               var4 = true;
            } catch (Throwable var8) {
               if (statement != null) {
                  try {
                     statement.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                  }
               }

               throw var8;
            }

            if (statement != null) {
               statement.close();
            }
         } catch (Throwable var9) {
            if (connection != null) {
               try {
                  connection.close();
               } catch (Throwable var6) {
                  var9.addSuppressed(var6);
               }
            }

            throw var9;
         }

         if (connection != null) {
            connection.close();
         }

         return var4;
      } catch (SQLException var10) {
         LOGGER.error(var10.toString());
         return defaultReturn;
      }
   }

   public static void checkDatabase() {
      boolean reloadPermissions = registerPermission("cmd_colorable_furnis", false);
      if (reloadPermissions) {
         Emulator.getGameEnvironment().getPermissionsManager().reload();
      }

   }
}
