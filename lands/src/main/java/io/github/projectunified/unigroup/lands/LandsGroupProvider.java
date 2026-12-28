package io.github.projectunified.unigroup.lands;

import io.github.projectunified.unigroup.core.GroupProvider;
import io.github.projectunified.unigroup.core.GroupResponse;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class LandsGroupProvider implements GroupProvider {
    private static final String PLUGIN_NAME = "Lands";
    private final Plugin plugin;
    private final LandsGroupType type;

    public LandsGroupProvider(Plugin plugin, LandsGroupType type) {
        this.plugin = plugin;
        this.type = type;
    }

    public LandsGroupProvider(Plugin plugin) {
        this(plugin, LandsGroupType.LAND);
    }

    public static boolean isAvailable() {
        return Bukkit.getPluginManager().getPlugin(PLUGIN_NAME) != null;
    }

    public LandsGroupType getType() {
        return type;
    }

    public Plugin getPlugin() {
        return plugin;
    }

    private static boolean isPluginEnabled() {
        Plugin landsPlugin = Bukkit.getPluginManager().getPlugin(PLUGIN_NAME);
        return landsPlugin != null && landsPlugin.isEnabled() && isAvailable();
    }

    @Override
    public GroupResponse byMember(UUID member) {
        if (!isPluginEnabled()) {
            return GroupResponse.notHandled();
        }
        return new LandsGroupResponse(plugin, type, member);
    }
}
