package com.pollak.plugin.events;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.furniture.FurnitureToggleEvent;
import java.io.IOException;

public class FurnitureToggle implements EventListener {
   @EventHandler
   public static void onFurnitureToggle(FurnitureToggleEvent event) throws IOException {
      Habbo habbo = event.habbo;
      if (habbo != null) {
         Room room = habbo.getHabboInfo().getCurrentRoom();
         if (room != null) {
            HabboItem habboItem = event.furniture;
            if (habboItem != null && habboItem.getBaseItem().getCustomParams().equals("colorable")) {
               if (habboItem.getUserId() == habbo.getHabboInfo().getId()) {
                  boolean hasAnyColor = habbo.getHabboStats().cache.containsKey("colorableFurnis1") || habbo.getHabboStats().cache.containsKey("colorableFurnis2");
                  if (hasAnyColor) {
                     String[] defaultColors = new String[]{"FFFFFF", "FFFFFF"};
                     if (habboItem.getColorFurni() != null && habboItem.getColorFurni().contains(";")) {
                        defaultColors = habboItem.getColorFurni().split(";");
                     }

                     if (habbo.getHabboStats().cache.containsKey("colorableFurnis1")) {
                        defaultColors[0] = (String)habbo.getHabboStats().cache.get("colorableFurnis1");
                     }

                     if (habbo.getHabboStats().cache.containsKey("colorableFurnis2")) {
                        defaultColors[1] = (String)habbo.getHabboStats().cache.get("colorableFurnis2");
                     }

                     String strColors = String.join(";", defaultColors);
                     habboItem.setColorFurni(strColors);
                     habboItem.needsUpdate(true);
                     Emulator.getThreading().run(habboItem);
                     room.updateItem(habboItem);
                     habbo.whisper(Emulator.getTexts().getValue("commands.cmd_colorable_furnis.color_changed.message").replace("%itemname%", habboItem.getBaseItem().getFullName()).replace("%colors%", strColors.replace(";", " & ")), RoomChatMessageBubbles.ALERT);
                     event.setCancelled(true);
                  }
               }
            }
         }
      }
   }
}
