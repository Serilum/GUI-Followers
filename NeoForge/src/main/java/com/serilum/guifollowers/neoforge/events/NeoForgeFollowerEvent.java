package com.serilum.guifollowers.neoforge.events;

import com.serilum.guifollowers.cmds.ClientCommandGUIFollowers;
import com.serilum.guifollowers.events.FollowerEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent;
import net.neoforged.bus.api.SubscribeEvent;

public class NeoForgeFollowerEvent {
	@SubscribeEvent
	public static void onPlayerTick(ClientTickEvent.Pre e) {

		FollowerEvent.onPlayerTick(Minecraft.getInstance());
	}

	@SubscribeEvent
	public static void onPlayerLogout(PlayerLoggedOutEvent e) {
		Player player = e.getEntity();
		FollowerEvent.onPlayerLogout(player.level(), player);
	}

	@SubscribeEvent
	public static void registerCommands(RegisterClientCommandsEvent e) {
		ClientCommandGUIFollowers.register(e.getDispatcher());
	}
}
