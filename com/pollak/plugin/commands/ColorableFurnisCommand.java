package com.pollak.plugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.pollak.plugin.utils.Utils;

public class ColorableFurnisCommand extends Command {
   public ColorableFurnisCommand() {
      super("cmd_colorable_furnis", Emulator.getTexts().getValue("commands.keys.cmd_colorable_furnis").split(";"));
   }

   public boolean handle(GameClient gameClient, String[] params) throws Exception {
      if (params.length == 1) {
         gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.cmd_colorable_furnis.missing_option.message"), RoomChatMessageBubbles.ALERT);
         return true;
      } else {
         String option = params[1].toLowerCase();
         if (option.equals("reset")) {
            gameClient.getHabbo().getHabboStats().cache.remove("colorableFurnis1");
            gameClient.getHabbo().getHabboStats().cache.remove("colorableFurnis2");
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.cmd_colorable_furnis.colors_reseted.message"), RoomChatMessageBubbles.ALERT);
            return true;
         } else if (params.length == 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.cmd_colorable_furnis.missing_hex_color.message"), RoomChatMessageBubbles.ALERT);
            return true;
         } else {
            String color = params[2];
            if (!Utils.isValidHexColor(color.replace("#", ""))) {
               gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.cmd_colorable_furnis.invalid_hex_color.message"), RoomChatMessageBubbles.ALERT);
               return true;
            } else {
               if (!"color1".equals(option) && !"color2".equals(option)) {
                  if (!"both".equals(option)) {
                     gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.cmd_colorable_furnis.missing_option.message"), RoomChatMessageBubbles.ALERT);
                     return true;
                  }

                  gameClient.getHabbo().getHabboStats().cache.put("colorableFurnis1", color);
                  gameClient.getHabbo().getHabboStats().cache.put("colorableFurnis2", color);
               } else {
                  boolean var5 = false;

                  int type;
                  try {
                     type = Integer.parseInt(option.substring(option.length() - 1));
                  } catch (NumberFormatException | IndexOutOfBoundsException var7) {
                     gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.cmd_colorable_furnis.invalid_color_type.message"), RoomChatMessageBubbles.ALERT);
                     return true;
                  }

                  if (type == 1) {
                     gameClient.getHabbo().getHabboStats().cache.put("colorableFurnis1", color);
                  } else {
                     gameClient.getHabbo().getHabboStats().cache.put("colorableFurnis2", color);
                  }
               }

               gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.cmd_colorable_furnis.message"), RoomChatMessageBubbles.ALERT);
               return true;
            }
         }
      }
   }
}
