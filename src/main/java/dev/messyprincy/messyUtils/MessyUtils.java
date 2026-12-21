package dev.messyprincy.messyUtils;

import dev.messyprincy.messyUtils.commands.FunnyCommands;
import dev.messyprincy.messyUtils.commands.UtilsCommands;
import dev.messyprincy.messyUtils.utils.KeyUtils;
import dev.messyprincy.messyUtils.commands.BotCommands;
import dev.messyprincy.messyUtils.commands.StaffChatCommands;
import dev.messyprincy.messyUtils.listeners.ChatEventsListener;
import dev.messyprincy.messyUtils.listeners.PlayerConnectionListener;
import dev.messyprincy.messyUtils.utils.MessagesUtil;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

public final class MessyUtils extends JavaPlugin {
    public static MessyUtils instance;

    @Override
    public void onEnable() {
        instance = this;

        this.saveResource("config.yml", false);

        KeyUtils.init();

        this.getServer().getPluginManager().registerEvents(new ChatEventsListener(), this);
        this.getServer().getPluginManager().registerEvents(new PlayerConnectionListener(), this);

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(new StaffChatCommands().build());
            event.registrar().register(new BotCommands().build());
            event.registrar().register(new UtilsCommands().build());
            event.registrar().register(new FunnyCommands().build());
        });

        MessagesUtil.successLog("Meßy's Utils was enabled");
    }

    @Override
    public void onDisable() {
        MessagesUtil.successLog("Meßy's Utils was disabled");
    }
}
