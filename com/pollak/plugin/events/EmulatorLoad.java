package com.pollak.plugin.events;

import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.pollak.plugin.commands.ColorableFurnisCommand;
import com.pollak.plugin.extras.Extras;

public class EmulatorLoad implements EventListener {
   @EventHandler
   public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {
      Extras.init();
      CommandHandler.addCommand(new ColorableFurnisCommand());
   }
}
