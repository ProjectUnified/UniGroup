package io.github.projectunified.unigroup.bentobox;

import io.github.projectunified.unigroup.core.GroupProvider;
import io.github.projectunified.unigroup.core.GroupResponse;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class BentoBoxGroupProvider implements GroupProvider {
    private static final String PLUGIN_NAME = "BentoBox";
    private final String gamemode;

    public BentoBoxGroupProvider(String gamemode) {
        this.gamemode = gamemode;
    }

    public static boolean isAvailable() {
        return Bukkit.getPluginManager().getPlugin(PLUGIN_NAME) != null;
    }

    public String getGamemode() {
        return gamemode;
    }

    private static boolean isPluginEnabled() {
        Plugin plugin = Bukkit.getPluginManager().getPlugin(PLUGIN_NAME);
        return plugin != null && plugin.isEnabled() && isAvailable();
    }

    @Override
    public GroupResponse byMember(UUID member) {
        if (!isPluginEnabled()) {
            return GroupResponse.notHandled();
        }
        return new BentoBoxGroupResponse(gamemode, member);
    }
}
