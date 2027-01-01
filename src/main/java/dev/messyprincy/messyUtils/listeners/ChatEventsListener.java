package dev.messyprincy.messyUtils.listeners;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import dev.messyprincy.messyUtils.MessyUtils;
import dev.messyprincy.messyUtils.managers.BotMessagesManager;
import dev.messyprincy.messyUtils.utils.MessagesUtil;
import dev.messyprincy.messyUtils.managers.StaffChatManager;
import dev.messyprincy.messyUtils.utils.PluginMessagingUtil;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.Objects;
import java.util.UUID;

public class ChatEventsListener implements Listener {
    @EventHandler (priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onAsyncChatEvent(AsyncChatEvent e) {
        UUID uuid = e.getPlayer().getUniqueId();

        if (StaffChatManager.isEnabled(uuid)) {
            e.setCancelled(true);
            MessagesUtil.sendStaffMessage(e.getPlayer(), e.message());
            return;
        }

        if (PlainTextComponentSerializer.plainText().serialize(e.message()).startsWith(BotMessagesManager.AI_PREFIX)) {
            e.setCancelled(true);
            String messageString = PlainTextComponentSerializer.plainText().serialize(e.message());
            messageString = messageString.replace(BotMessagesManager.AI_PREFIX, "");

            MessagesUtil.sendAiMessage(e.getPlayer(), Component.text(messageString));
        }
    }

    @EventHandler (priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onAsyncChat(AsyncChatEvent e) {
        if (!PluginMessagingUtil.isProxyEnabled()) return;

        Player player = e.getPlayer();

        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("ComponentMessage");
        out.writeUTF("OTHER");

        out.writeUTF(GsonComponentSerializer.gson().serialize(getComponentMessage(player, e.message())));

        player.sendPluginMessage(MessyUtils.instance, PluginMessagingUtil.PROXY_CHANNEL, out.toByteArray());

        MessagesUtil.successLog("Sucessfully send " + out);
    }

    private Component getComponentMessage (Player player, Component message) {
        if (PluginMessagingUtil.isLuckPermsEnabled()) {
            LuckPerms luckPerms = LuckPermsProvider.get();
            User user = luckPerms.getPlayerAdapter(Player.class).getUser(player);

            String prefix = Objects.toString(user.getCachedData().getMetaData().getPrefix(), "");
            String suffix = Objects.toString(user.getCachedData().getMetaData().getSuffix(), "");

            return LegacyComponentSerializer.legacyAmpersand().deserialize(prefix)
                    .append(Component.text(" " + player.getName() + " "))
                    .append(LegacyComponentSerializer.legacyAmpersand().deserialize(suffix))
                    .append(Component.text(": "))
                    .append(message);
        }

        return MessagesUtil.INTRO_TEXT
                .append(Component.text(player.getName()))
                .append(Component.text(": "))
                .append(message);
    }
}
