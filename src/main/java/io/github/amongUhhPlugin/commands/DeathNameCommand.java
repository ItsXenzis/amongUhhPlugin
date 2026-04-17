package io.github.amongUhhPlugin.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.UUID;

public class DeathNameCommand implements CommandExecutor {

    public static HashMap<UUID, String> deathNames = new HashMap<>();

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {

        if (!(commandSender instanceof Player)) {
            commandSender.sendMessage("Only players can use this");
            return true;
        }

        Player player = (Player) commandSender;

        if (strings.length == 0) {
            player.sendMessage(ChatColor.RED + "Usage: /deathmame <name>");
            return true;
        }

        String name = String.join(" ", strings);
        deathNames.put(player.getUniqueId(), name);
        player.sendMessage(ChatColor.GREEN + "Your deathname is now: " + name);
        return true;
    }
}
