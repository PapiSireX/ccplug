package com.pollak.plugin;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.HabboPlugin;
import com.pollak.plugin.events.EmulatorLoad;
import com.pollak.plugin.events.FurnitureToggle;
import com.pollak.plugin.events.UserEnterRoom;

public class Main extends HabboPlugin {
   public static final String HABBO_KEY_COLORABLE_FURNIS_1 = "colorableFurnis1";
   public static final String HABBO_KEY_COLORABLE_FURNIS_2 = "colorableFurnis2";

   public void onEnable() throws Exception {
      Emulator.getPluginManager().registerEvents(this, new EmulatorLoad());
      Emulator.getPluginManager().registerEvents(this, new FurnitureToggle());
      Emulator.getPluginManager().registerEvents(this, new UserEnterRoom());
   }

   public void onDisable() throws Exception {
   }

   public boolean hasPermission(Habbo habbo, String s) {
      return false;
   }
}
