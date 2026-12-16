package com.serilum.guifollowers.forge.events;

import com.serilum.guifollowers.cmds.ClientCommandGUIFollowers;
import com.serilum.guifollowers.events.FollowerEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.event.TickEvent.ClientTickEvent;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ForgeFollowerEvent {
	@SubscribeEvent
	public static void onPlayerTick(ClientTickEvent e) {
		if (!e.phase.equals(Phase.START)) {
			return;
		}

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
