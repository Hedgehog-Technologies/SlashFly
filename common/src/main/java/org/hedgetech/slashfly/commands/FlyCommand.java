package org.hedgetech.slashfly.commands;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.arguments.FloatArgument;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.permissions.PermissionLevel;
import org.hedgetech.slashfly.Constants;
import org.hedgetech.slashfly.Fly;
import org.hedgetech.slashfly.platform.Services;

public class FlyCommand {
    public static void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("fly")
                .requires(Services.PERMISSIONS.requirement(Constants.FLY_TOGGLE_PERM, PermissionLevel.ALL))
                .executes(context -> {
                    var source = context.getSource();
                    if (!hasPermission(source, Constants.FLY_TOGGLE_PERM)) {
                        return denied(source);
                    }
                    return Fly.toggleFly(source);
                })
                .then(Commands.argument("speed", FloatArgument.floatArg(0.1f, 100.0f))
                        .requires(Services.PERMISSIONS.requirement(Constants.FLY_SPEED_PERM, PermissionLevel.ALL))
                        .executes(context -> {
                            var source = context.getSource();
                            if (!hasPermission(source, Constants.FLY_SPEED_PERM)) {
                                return denied(source);
                            }
                            return Fly.setFlySpeed(source, FloatArgument.getFloat(context, "speed"));
                        })));
    }

    // requires() can only express vanilla permission levels on some platforms, so the
    // node check is repeated here to make sure it is always enforced when the command runs.
    private static boolean hasPermission(CommandSourceStack source, String node) {
        return Services.PERMISSIONS.hasPermission(source, node, PermissionLevel.ALL);
    }

    private static int denied(CommandSourceStack source) {
        source.sendFailure(Component.literal("You do not have permission to use this command."));
        return 0;
    }
}
