package org.hedgetech.slashfly.permissions;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.server.permissions.PermissionProviderCheck;

import java.util.function.Predicate;

public interface IPermissionHelper {
    /**
      * Check if a source has a given permission.
      * Falls back to vanilla op level if LuckPerms is not present.
      */
    boolean hasPermission(CommandSourceStack source, String permission, PermissionLevel vanillaPermissionLevel);

    /**
      * Check if a player has a given permission.
      */
    boolean hasPermission(ServerPlayer player, String permission, PermissionLevel vanillaPermissionLevel);

    /**
      * Build a command requirement for use in Brigadier's {@code requires(...)}.
      * Vanilla (26.4+) and Fabric reject arbitrary lambdas there, so implementations must return a
      * predicate type the platform understands. Platforms that cannot express a node-based check
      * (see {@link #vanillaRequirement}) only gate on the vanilla level here, so callers must also
      * enforce {@link #hasPermission(CommandSourceStack, String, PermissionLevel)} when the command runs.
      */
    Predicate<CommandSourceStack> requirement(String node, PermissionLevel vanillaPermissionLevel);

    /**
      * A requirement vanilla accepts: a plain permission-level check, ignoring the node.
      */
    static Predicate<CommandSourceStack> vanillaRequirement(PermissionLevel level) {
        return new PermissionProviderCheck<CommandSourceStack>(
                new PermissionCheck.Require(new Permission.HasCommandLevel(level)));
    }
}
