package com.artillexstudios.axinventoryrestore.commands;

import com.artillexstudios.axinventoryrestore.AxInventoryRestore;
import com.artillexstudios.axinventoryrestore.utils.CommandMessages;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import revxrsal.commands.bukkit.BukkitCommandHandler;
import revxrsal.commands.orphan.Orphans;

import java.util.List;
import java.util.Locale;

import static com.artillexstudios.axinventoryrestore.AxInventoryRestore.CONFIG;

public class CommandManager {
    private static BukkitCommandHandler handler = null;

    public static void load() {
        handler = BukkitCommandHandler.create(AxInventoryRestore.getInstance());

        handler.getAutoCompleter().registerSuggestion("offlinePlayers", (args, sender, command) -> {
            return Bukkit.getOnlinePlayers().stream().map(Player::getName).toList();
        });

        handler.getTranslator().add(new CommandMessages());
        handler.setLocale(Locale.of("en", "US"));

        reload();
    }

    public static void reload() {
        handler.unregisterAllCommands();

        {
            List<String> aliases = CONFIG.getStringList("command-aliases");
            if (!aliases.isEmpty()) {
                handler.register(Orphans.path(aliases.toArray(String[]::new)).handler(new Commands()));
            }
        }

        handler.registerBrigadier();
    }
}
