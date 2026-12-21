package dev.messyprincy.messyUtils.listeners;

import dev.messyprincy.messyUtils.managers.BotMessagesManager;
import dev.messyprincy.messyUtils.utils.MessagesUtil;
import dev.messyprincy.messyUtils.managers.StaffChatManager;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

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
}
