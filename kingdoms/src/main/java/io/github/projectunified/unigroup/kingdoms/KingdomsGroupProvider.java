package io.github.projectunified.unigroup.kingdoms;

import io.github.projectunified.unigroup.core.GroupProvider;
import io.github.projectunified.unigroup.core.GroupResponse;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class KingdomsGroupProvider implements GroupProvider {
    private static final String PLUGIN_NAME = "Kingdoms";
    private final KingdomsGroupType type;

    public KingdomsGroupProvider(KingdomsGroupType type) {
        this.type = type;
    }

    public KingdomsGroupProvider() {
        this(KingdomsGroupType.KINGDOM);
    }

    public static boolean isAvailable() {
        return Bukkit.getPluginManager().getPlugin(PLUGIN_NAME) != null;
    }

    public KingdomsGroupType getType() {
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
        return new KingdomsGroupResponse(type, member);
    }
}
