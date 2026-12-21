package dev.messyprincy.messyUtils;

import dev.messyprincy.messyUtils.commands.*;
import dev.messyprincy.messyUtils.interfaces.MessyCommands;
import dev.messyprincy.messyUtils.utils.KeyUtils;
import dev.messyprincy.messyUtils.listeners.ChatEventsListener;
import dev.messyprincy.messyUtils.listeners.PlayerConnectionListener;
import dev.messyprincy.messyUtils.utils.MessagesUtil;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;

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
        commands.add(new CatCommands());
        commands.add(new StaffChatCommands());
        commands.add(new UtilsCommands());
        commands.add(new RouletteCommands());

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
