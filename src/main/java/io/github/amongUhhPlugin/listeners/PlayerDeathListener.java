package io.github.amongUhhPlugin.listeners;

import io.github.amongUhhPlugin.commands.DeathNameCommand;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.UUID;

public class PlayerDeathListener implements Listener {

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {

        Player victim = event.getEntity();
        Player killer = victim.getKiller();

        String message = event.getDeathMessage();
        if (message == null) return;

        UUID victimUUID = victim.getUniqueId();
        if (DeathNameCommand.deathNames.containsKey(victimUUID)) {
            String customVictimName = DeathNameCommand.deathNames.get(victimUUID);
            message = message.replace(victim.getName(), customVictimName);
        }

        if (killer != null) {
            UUID killerUUID = killer.getUniqueId();

            if (DeathNameCommand.deathNames.containsKey(killerUUID)) {
                String customKillerName = DeathNameCommand.deathNames.get(killerUUID);
                message = message.replace(killer.getName(), customKillerName);
            }
        }

        event.setDeathMessage(message);
    }
}