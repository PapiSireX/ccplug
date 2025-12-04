package com.pollak.plugin.events;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.users.UserEnterRoomEvent;

public class UserEnterRoom implements EventListener {
   @EventHandler
   public static void onUserEnterRoom(UserEnterRoomEvent event) throws Exception {
      Emulator.getThreading().run(() -> {
         Habbo habbo = event.habbo;
         if (habbo != null) {
            habbo.getHabboStats().cache.remove("colorableFurnis1");
            habbo.getHabboStats().cache.remove("colorableFurnis2");
         }

      }, 250L);
   }
}
