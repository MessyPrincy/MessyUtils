package dev.messyprincy.messyUtils.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.messyprincy.messyUtils.interfaces.MessyCommands;
import dev.messyprincy.messyUtils.utils.MessagesUtil;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class CatCommands implements MessyCommands {
    private static final String NAME = "cat";

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public LiteralCommandNode<CommandSourceStack> build() {
        return Commands.literal(NAME)
                .executes(context -> {
                    CommandSender sender = context.getSource().getSender();
                    Entity executor = context.getSource().getExecutor();

                    if (!(executor instanceof Player player)) {
                        MessagesUtil.sendErrorMessage(sender, "Only players can use this command!");
                        return Command.SINGLE_SUCCESS;
                    }

                    MessagesUtil.broadcastMessageNoPrefix(executor.getServer(), player.getName() + " meow'd");
                    executor.getWorld().playSound(executor.getLocation(), Sound.ENTITY_CAT_STRAY_AMBIENT, 1.0f, 1.0f);

                    return Command.SINGLE_SUCCESS;
                })
                .build();
    }
}

