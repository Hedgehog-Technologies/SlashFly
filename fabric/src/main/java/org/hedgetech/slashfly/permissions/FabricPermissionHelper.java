package org.hedgetech.slashfly.permissions;

import me.lucko.fabric.api.permissions.v0.Permissions;
import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionLevel;
import org.hedgetech.slashfly.platform.Services;

import java.util.function.Predicate;

public class FabricPermissionHelper implements IPermissionHelper {
    @Override
    public boolean hasPermission(CommandSourceStack source, String permission, PermissionLevel vanillaPermissionLevel) {
        if (Services.PLATFORM.isModLoaded("fabric-permissions-api-v0")) {
            return Permissions.check(source, permission);
        }

        return source.permissions().hasPermission(new Permission.HasCommandLevel(vanillaPermissionLevel));
    }

    @Override
    public boolean hasPermission(ServerPlayer player, String permission, PermissionLevel vanillaPermissionLevel) {
        if (Services.PLATFORM.isModLoaded("fabric-permissions-api-v0")) {
            return Permissions.check(player, permission);
        }

        return player.permissions().hasPermission(new Permission.HasCommandLevel(vanillaPermissionLevel));
    }

    @Override
    public Predicate<CommandSourceStack> requirement(String node, PermissionLevel vanillaPermissionLevel) {
        // Fabric only accepts its own predicate types in requires(), so wrap our string-node check.
        return PermissionPredicates.custom(context -> {
            CommandSourceStack source = context.get(PermissionContext.COMMAND_SOURCE_STACK);
            if (source != null) {
                return hasPermission(source, node, vanillaPermissionLevel);
            }
            return context.permissionLevel().isEqualOrHigherThan(vanillaPermissionLevel);
        }, vanillaPermissionLevel == PermissionLevel.ALL);
    }
}
