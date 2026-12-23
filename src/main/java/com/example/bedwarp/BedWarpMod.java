package com.example.bedwarp;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.portal.TeleportTransition;

public class BedWarpMod implements ModInitializer {
	@Override
	public void onInitialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
				dispatcher.register(Commands.literal("bed").executes(BedWarpMod::warpToBed)));
	}

	private static int warpToBed(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
		ServerPlayer player = context.getSource().getPlayerOrException();

		// ยังไม่เคยเซฟจุดเกิด
		if (player.getRespawnConfig() == null) {
			player.sendSystemMessage(Component.literal("คุณยังไม่ได้เซฟเตียง ให้คลิกขวาที่เตียงก่อน"));
			return 0;
		}

		// ใช้วิธีหาจุดเกิดแบบเดียวกับตัวเกม (false = ไม่ใช้พลังของ Respawn Anchor)
		TeleportTransition target = player.findRespawnPositionAndUseSpawnBlock(false, TeleportTransition.DO_NOTHING);

		// เตียงถูกทุบหรือมีบล็อกขวาง
		if (target.missingRespawnBlock()) {
			player.sendSystemMessage(Component.literal("วาปไม่ได้: เตียงหายหรือถูกบล็อกขวางอยู่"));
			return 0;
		}

		player.stopRiding();
		player.resetFallDistance();
		player.teleport(target);
		player.sendSystemMessage(Component.literal("วาปกลับมาที่เตียงแล้ว"));
		return 1;
	}
}
