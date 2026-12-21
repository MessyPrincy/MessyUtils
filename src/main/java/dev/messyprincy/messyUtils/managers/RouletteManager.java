package dev.messyprincy.messyUtils.managers;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public final class RouletteManager {
    private static final ArrayList<UUID> volunteer = new ArrayList<>();

    public static boolean isVolunteer(UUID uuid) {
        return volunteer.contains(uuid);
    }

    public static void setVolunteer(UUID uuid, boolean set) {
        if (set) {
            volunteer.add(uuid);
            return;
        }
        volunteer.remove(uuid);
    }

    public static boolean toggleVolunteer(UUID uuid) {
        if (isVolunteer(uuid)) {
            setVolunteer(uuid, false);
            return false;
        }

        setVolunteer(uuid, true);
        return true;
    }

    public static Player roulette() {
        int index = ThreadLocalRandom.current().nextInt(volunteer.size());

        Player player = Bukkit.getPlayer(volunteer.get(index));

        player.kill();

        return player;
    }
}
