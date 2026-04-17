package io.github.amongUhhPlugin;

import io.github.amongUhhPlugin.commands.DeathNameCommand;
import io.github.amongUhhPlugin.listeners.PlayerDeathListener;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public final class AmongUhhPlugin extends JavaPlugin implements Listener {

    private static AmongUhhPlugin instance;
    private NPCRegistry registry;

    @Override
    public void onEnable() {
        getCommand("deathname").setExecutor(new DeathNameCommand());
        getServer().getPluginManager().registerEvents(new PlayerDeathListener(), this);



    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
