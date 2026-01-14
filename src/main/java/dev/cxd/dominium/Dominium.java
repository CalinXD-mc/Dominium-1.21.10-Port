package dev.cxd.dominium;

import dev.cxd.dominium.command.MarkerCommand;
import dev.cxd.dominium.command.NoEnchantZoneCommand;
import dev.cxd.dominium.config.ModConfig;
import dev.cxd.dominium.entity.EternalDivinityChainsEntity;
import dev.cxd.dominium.init.*;
import dev.cxd.dominium.network.ScreenShakeS2CPacket;
import dev.cxd.dominium.utils.DelayedTaskScheduler;
import dev.cxd.dominium.utils.ZoneManager;
import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Dominium implements ModInitializer {
	public static final String MOD_ID = "dominium";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static MinecraftServer server;

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		DominiumInitializer.init();

		MidnightConfig.init(MOD_ID, ModConfig.class);

		FabricDefaultAttributeRegistry.register(ModEntities.ETERNAL_DIVINITY_CHAINS, EternalDivinityChainsEntity.createAttributes());

		ServerTickEvents.END_SERVER_TICK.register(DelayedTaskScheduler::tick);
		ServerTickEvents.END_SERVER_TICK.register(ZoneManager::tick);

		ServerLifecycleEvents.SERVER_STARTED.register(ZoneManager::initialize);
		ServerLifecycleEvents.SERVER_STOPPING.register(server -> ZoneManager.shutdown());

		CommandRegistrationCallback.EVENT.register(MarkerCommand::register);
		CommandRegistrationCallback.EVENT.register(NoEnchantZoneCommand::register);

		ScreenShakeS2CPacket.register();

		LOGGER.info("Hello Fabric world!");
	}
}