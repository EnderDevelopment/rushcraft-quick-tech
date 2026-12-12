package com.enderdevelopment.rushprotocol;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.permissions.PermissionLevel;

import static net.minecraft.commands.Commands.literal;

public final class RushProtocol implements ModInitializer {
    private static final int RUN_TICKS = 72 * 60 * 20;
    private static final int DROP_INTERVAL = 5 * 60 * 20;
    private static final int WAVE_INTERVAL = 10 * 60 * 20;
    private static int remainingTicks;
    private static boolean active;

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> registerCommands(dispatcher));
        ServerTickEvents.END_SERVER_TICK.register(RushProtocol::tick);
    }

    private static void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(literal("rush")
            .then(literal("start").requires(source -> source.permissions() instanceof LevelBasedPermissionSet permissions && permissions.level().isEqualOrHigherThan(PermissionLevel.GAMEMASTERS)).executes(context -> start(context.getSource())))
            .then(literal("stop").requires(source -> source.permissions() instanceof LevelBasedPermissionSet permissions && permissions.level().isEqualOrHigherThan(PermissionLevel.GAMEMASTERS)).executes(context -> stop(context.getSource())))
            .then(literal("status").executes(context -> status(context.getSource()))));
    }

    private static int start(CommandSourceStack source) {
        if (active) {
            source.sendFailure(Component.literal("Rush Protocol is already active."));
            return 0;
        }
        active = true;
        remainingTicks = RUN_TICKS;
        MinecraftServer server = source.getServer();
        execute(server, source, "give @a iron_ingot 32");
        execute(server, source, "give @a copper_ingot 32");
        execute(server, source, "give @a redstone 32");
        execute(server, source, "give @a coal 32");
        execute(server, source, "give @a quartz 16");
        execute(server, source, "give @a bread 32");
        execute(server, source, "give @a iron_pickaxe 1");
        execute(server, source, "give @a iron_sword 1");
        execute(server, source, "give @a blast_furnace 1");
        announce(server, "RUSH PROTOCOL ONLINE: three days, maximum output. Build tech fast and survive the elite waves.");
        return 1;
    }

    private static int stop(CommandSourceStack source) {
        if (!active) {
            source.sendFailure(Component.literal("No Rush Protocol run is active."));
            return 0;
        }
        active = false;
        remainingTicks = 0;
        announce(source.getServer(), "RUSH PROTOCOL OFFLINE: run ended by an operator.");
        return 1;
    }

    private static int status(CommandSourceStack source) {
        if (!active) {
            source.sendSuccess(() -> Component.literal("Rush Protocol is offline."), false);
            return 1;
        }
        int minutes = remainingTicks / (20 * 60);
        source.sendSuccess(() -> Component.literal("Rush Protocol active: " + minutes + " minutes remaining."), false);
        return 1;
    }

    private static void tick(MinecraftServer server) {
        if (!active) {
            return;
        }
        remainingTicks--;
        if (remainingTicks <= 0) {
            active = false;
            announce(server, "RUSH PROTOCOL COMPLETE: the three-day window is over. Lock in your tech build!");
            return;
        }
        int elapsed = RUN_TICKS - remainingTicks;
        if (elapsed > 0 && elapsed % DROP_INTERVAL == 0) {
            supplyDrop(server);
        }
        if (elapsed > 0 && elapsed % WAVE_INTERVAL == 0) {
            eliteWave(server, elapsed / WAVE_INTERVAL);
        }
    }

    private static void supplyDrop(MinecraftServer server) {
        execute(server, server.createCommandSourceStack(), "give @a iron_ingot 16");
        execute(server, server.createCommandSourceStack(), "give @a copper_ingot 24");
        execute(server, server.createCommandSourceStack(), "give @a redstone 24");
        execute(server, server.createCommandSourceStack(), "give @a repeater 4");
        execute(server, server.createCommandSourceStack(), "give @a ender_pearl 2");
        announce(server, "SUPPLY DROP: iron, copper, redstone, repeaters, and emergency ender pearls delivered.");
    }

    private static void eliteWave(MinecraftServer server, int wave) {
        String source = "execute at @a run ";
        execute(server, server.createCommandSourceStack(), source + "summon zombie ~6 ~ ~6 {Health:40.0f,Attributes:[{id:\"minecraft:generic.max_health\",base:40.0},{id:\"minecraft:generic.attack_damage\",base:" + (8 + wave) + ".0}],HandItems:[{id:\"minecraft:diamond_sword\",count:1},{}],ArmorItems:[{id:\"minecraft:diamond_boots\",count:1},{id:\"minecraft:diamond_leggings\",count:1},{id:\"minecraft:diamond_chestplate\",count:1},{id:\"minecraft:diamond_helmet\",count:1}]} ");
        execute(server, server.createCommandSourceStack(), source + "summon skeleton ~-6 ~ ~6 {Health:30.0f,Attributes:[{id:\"minecraft:generic.max_health\",base:30.0},{id:\"minecraft:generic.attack_damage\",base:6.0}],HandItems:[{id:\"minecraft:bow\",count:1},{}]} ");
        execute(server, server.createCommandSourceStack(), source + "summon creeper ~ ~ ~-8 {powered:1b,ExplosionRadius:4,Fuse:30}");
        announce(server, "ELITE WAVE " + wave + ": armored hunters and a charged demolition unit are inbound.");
    }

    private static void execute(MinecraftServer server, CommandSourceStack source, String command) {
        server.getCommands().performPrefixedCommand(source, command);
    }

    private static void announce(MinecraftServer server, String message) {
        server.getPlayerList().broadcastSystemMessage(Component.literal(message), false);
    }
}
