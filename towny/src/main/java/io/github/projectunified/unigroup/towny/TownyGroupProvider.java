package io.github.projectunified.unigroup.towny;

import io.github.projectunified.unigroup.core.GroupProvider;
import io.github.projectunified.unigroup.core.GroupResponse;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class TownyGroupProvider implements GroupProvider {
    private static final String PLUGIN_NAME = "Towny";
    private final TownyGroupType type;

    public TownyGroupProvider(TownyGroupType type) {
        this.type = type;
    }

    public TownyGroupProvider() {
        this(TownyGroupType.TOWN);
    }

    public static boolean isAvailable() {
        return Bukkit.getPluginManager().getPlugin(PLUGIN_NAME) != null;
    }

    public TownyGroupType getType() {
        return type;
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
        return new TownyGroupResponse(type, member);
    }
}
