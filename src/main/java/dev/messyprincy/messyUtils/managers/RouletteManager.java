package dev.messyprincy.messyUtils.managers;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.advancement.Advancement;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public final class RouletteManager {
    private static final ArrayList<UUID> volunteers = new ArrayList<>();

    public static boolean isVolunteer(UUID uuid) {
        return volunteers.contains(uuid);
    }

    public static void setVolunteer(UUID uuid, boolean set) {
        if (set) {
            volunteers.add(uuid);
            return;
        }
        volunteers.remove(uuid);
    }

    public static boolean toggleVolunteer(UUID uuid) {
        if (isVolunteer(uuid)) {
            setVolunteer(uuid, false);
            return false;
        }

        setVolunteer(uuid, true);
        return true;
    }

    public static boolean hasVolunteers() {
        return !volunteers.isEmpty();
    }

    public static Player roulette() {
        int index = ThreadLocalRandom.current().nextInt(volunteers.size());

        Player demon = Bukkit.getPlayer(volunteers.get(index));

        demon.kill();

        for (UUID volunteer : volunteers) {
            Player player = Bukkit.getPlayer(volunteer);

            if (player != null && player != demon) {
                giveDemonsShot(player);
            }
        }

        return demon;
    }

    private static void giveDemonsShot(Player player) {
        Advancement adv = Bukkit.getAdvancement(new NamespacedKey("wilkolak", "wilkolak/demons_shot"));
        if (adv == null) return;

        adv.getCriteria().forEach(player.getAdvancementProgress(adv)::awardCriteria);
    }
}
