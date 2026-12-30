package dev.messyprincy.messyUtils.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.messyprincy.messyUtils.interfaces.MessyCommands;
import dev.messyprincy.messyUtils.managers.RouletteManager;
import dev.messyprincy.messyUtils.managers.StaffChatManager;
import dev.messyprincy.messyUtils.utils.MessagesUtil;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.UUID;

public class RouletteCommands implements MessyCommands {
    private static final String NAME = "roulette";

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public LiteralCommandNode<CommandSourceStack> build() {
        return Commands.literal(NAME)
                .then(Commands.literal("register")
                        .executes(context -> {
                            CommandSender sender = context.getSource().getSender();
                            Entity executor = context.getSource().getExecutor();

                            if (!(executor instanceof Player player)) {
                                MessagesUtil.sendErrorMessage(sender, "Only players can use this command!");
                                return Command.SINGLE_SUCCESS;
                            }

                            boolean toggle = RouletteManager.toggleVolunteer(player.getUniqueId());
                            MessagesUtil.sendSuccessMessage(player, toggle ? "You have been added to the roulette list" : "You have been removed from the roulette list");

                            return Command.SINGLE_SUCCESS;
                        }))
                .then(Commands.literal("shoot")
                        .requires(source -> source.getSender().hasPermission(StaffChatManager.STAFF_PERMISSION))
                        .executes(context -> {
                            CommandSender sender = context.getSource().getSender();

                            if (!RouletteManager.hasVolunteers()) {
                                MessagesUtil.sendErrorMessage(sender, "Nobody has registered for roulette!");
                                return Command.SINGLE_SUCCESS;
                            }

                            Player player = RouletteManager.roulette();

                            MessagesUtil.broadcastMessage(sender.getServer(), player.getName() + " has been shot.");

                            return Command.SINGLE_SUCCESS;
                        }))
                .build();
    }
}
