package io.github.projectunified.unigroup.superiorskyblock;

import io.github.projectunified.unigroup.core.GroupProvider;
import io.github.projectunified.unigroup.core.GroupResponse;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class SuperiorSkyblockGroupProvider implements GroupProvider {
    private static final String PLUGIN_NAME = "SuperiorSkyblock2";

    public static boolean isAvailable() {
        return Bukkit.getPluginManager().getPlugin(PLUGIN_NAME) != null;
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
        return new SuperiorSkyblockGroupResponse(member);
    }
}
