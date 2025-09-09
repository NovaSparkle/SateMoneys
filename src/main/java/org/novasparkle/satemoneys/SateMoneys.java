package org.novasparkle.satemoneys;


import lombok.Getter;
import org.novasparkle.lunaspring.API.commands.LunaExecutor;
import org.novasparkle.lunaspring.LunaPlugin;
import org.novasparkle.satemoneys.configuration.ConfigManager;
import org.novasparkle.satemoneys.listener.KillHandler;

public final class SateMoneys extends LunaPlugin {
    @Getter
    private static SateMoneys instance;

    @Override
    public void onEnable() {
        instance = this;
        super.onEnable();
        this.saveDefaultConfig();
        ConfigManager.loadMobRewards();
        this.registerListeners(new KillHandler());
        LunaExecutor.initialize(this, "#.command");
    }

}
