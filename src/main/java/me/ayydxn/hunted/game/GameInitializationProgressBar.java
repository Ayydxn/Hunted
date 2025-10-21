package me.ayydxn.hunted.game;

import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class GameInitializationProgressBar
{
    private final Component baseProgressBarName;
    private final BossBar progressBar;

    public GameInitializationProgressBar()
    {
        this.baseProgressBarName = Component.text("Initializing Hunted Game -");
        this.progressBar = BossBar.bossBar(this.baseProgressBarName, 0.0f, BossBar.Color.WHITE, BossBar.Overlay.PROGRESS);
    }

    public void update(GameInitializationState initializationState)
    {
        this.progressBar.name(this.getNameFromInitializationState(initializationState));
        this.progressBar.progress(this.getProgressFromInitializationState(initializationState));

        this.display();
    }

    public void display()
    {
        for (Player  player : Bukkit.getOnlinePlayers())
            player.showBossBar(this.progressBar);
    }

    public void hide()
    {
        for (Player  player : Bukkit.getOnlinePlayers())
            player.hideBossBar(this.progressBar);
    }

    private Component getNameFromInitializationState(GameInitializationState gameInitializationState)
    {
        return switch(gameInitializationState)
        {
            case STARTED -> this.baseProgressBarName.append(Component.text(" Started"));
            case INITIALIZING_WORLD -> this.baseProgressBarName.append(Component.text(" Creating Game World"));
            case SCANNING_BIOMES -> this.baseProgressBarName.append(Component.text(" Scanning Biomes Near Spawn"));
            case SELECTING_SPAWN_BIOMES -> this.baseProgressBarName.append(Component.text(" Calculating Team Spawns"));
            case PREPARING_PLAYERS -> this.baseProgressBarName.append(Component.text(" Travelling To Game World"));
            default -> this.baseProgressBarName.append(Component.text(" Unknown"));
        };
    }

    private float getProgressFromInitializationState(GameInitializationState initializationState)
    {
        int initializationStateIndex = initializationState.ordinal();

        if (initializationState == GameInitializationState.PREPARING_PLAYERS || initializationState == GameInitializationState.COMPLETE)
            return 1.0f;

        if (initializationState == GameInitializationState.FAILED)
            return 0.0f;

        int firstIndex = GameInitializationState.STARTED.ordinal();
        int lastIndex = GameInitializationState.STARTING_COUNTDOWN.ordinal();

        if (initializationStateIndex < firstIndex)
            return 0.0f;

        float stepCount = (lastIndex - firstIndex + 1);
        return (initializationStateIndex - firstIndex) / stepCount;
    }
}
