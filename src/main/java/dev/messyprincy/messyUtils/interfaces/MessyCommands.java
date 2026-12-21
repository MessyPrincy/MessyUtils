package dev.messyprincy.messyUtils.interfaces;

import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;

public interface MessyCommands {
    String getName();
    LiteralCommandNode<CommandSourceStack> build();
}
