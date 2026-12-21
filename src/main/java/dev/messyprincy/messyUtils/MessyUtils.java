package dev.messyprincy.messyUtils;

import dev.messyprincy.messyUtils.commands.FunnyCommands;
import dev.messyprincy.messyUtils.commands.UtilsCommands;
import dev.messyprincy.messyUtils.interfaces.MessyCommands;
import dev.messyprincy.messyUtils.utils.KeyUtils;
import dev.messyprincy.messyUtils.commands.BotCommands;
import dev.messyprincy.messyUtils.commands.StaffChatCommands;
import dev.messyprincy.messyUtils.listeners.ChatEventsListener;
import dev.messyprincy.messyUtils.listeners.PlayerConnectionListener;
import dev.messyprincy.messyUtils.utils.MessagesUtil;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class MessyUtils extends JavaPlugin {
    public static MessyUtils instance;

    @Override
    public void onEnable() {
        instance = this;

        saveResource("config.yml", false);
        KeyUtils.init();

        // Register Listeners here
        getServer().getPluginManager().registerEvents(new ChatEventsListener(), instance);
        getServer().getPluginManager().registerEvents(new PlayerConnectionListener(), instance);

        ArrayList<MessyCommands> commands = new ArrayList<>();
        // Add Commands here to register and add to config
        commands.add(new BotCommands());
        commands.add(new FunnyCommands());
        commands.add(new StaffChatCommands());
        commands.add(new UtilsCommands());

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            for (MessyCommands command : commands) {
                if (!getConfig().contains(command.getName())) {
                    getConfig().set(command.getName(), true);
                }
                if (getConfig().getBoolean(command.getName(), true)) {
                    event.registrar().register(command.build());
                }
            }
            saveConfig();
        });

        MessagesUtil.successLog("Meßy's Utils was enabled");
    }

    @Override
    public void onDisable() {
        MessagesUtil.successLog("Meßy's Utils was disabled");
    }
}
