package com.serilum.guifollowers.events;

import com.serilum.collective.functions.KeyMappingFunctions;
import com.serilum.collective.functions.PetFunctions;
import com.serilum.guifollowers.config.ConfigHandler;
import com.serilum.guifollowers.data.Variables;
import com.serilum.guifollowers.util.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class FollowerEvent {
	public static void onPlayerTick() {
		if (Variables.clearlist_hotkey != null && KeyMappingFunctions.consumePress(Variables.clearlist_hotkey)) {
			onHotkeyPress();
		}

		Player player = Minecraft.getInstance().player;
		if (player == null) {
			return;
		}
		
		if (player.tickCount % (20* ConfigHandler.timeBetweenChecksInSeconds) != 0) {
			return;
		}
		
		Level level = player.level();
		if (level == null) {
			return;
		}

		int dc = ConfigHandler.distanceToCheckForFollowersAround; // distancecheck
		if (dc <= 0) {
			return;
		}
		
		Vec3 pvec = player.position();
		List<Entity> entitiesAround = level.getEntities(player, new AABB(pvec.x-dc, pvec.y-dc, pvec.z-dc, pvec.x+dc, pvec.y+dc, pvec.z+dc));
		for (Entity entityAround : entitiesAround) {
			if (!(entityAround instanceof Mob mob)) {
				continue;
			}

			if (!Util.isPetOf(mob, player)) {
				continue;
			}

			if (Util.isIgnoredEntityType(mob)) {
				continue;
			}

			if (!PetFunctions.isFollowingOwner(mob)) {
				if (Util.isHidden(mob)) {
					Util.showFollower(mob);
				}

				Util.removeActiveFollower(mob);
				continue;
			}

			if (Util.isHidden(mob)) {
				continue;
			}

			if (!Util.isActiveFollower(mob)) {
				Variables.activefollowers.add(mob);
			}
		}
	}
	
	public static void onPlayerLogout(Level level, Player player) {
		Variables.activefollowers = new ArrayList<Entity>();
	}
	
	public static void onHotkeyPress() {
		Variables.activefollowers = new ArrayList<Entity>();
	}
}
