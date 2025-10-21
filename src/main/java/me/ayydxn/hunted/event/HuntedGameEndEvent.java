package me.ayydxn.hunted.event;

import me.ayydxn.hunted.game.GameEndReason;
import net.kyori.adventure.text.Component;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * An event which is called when a game of Hunted ends.
 *
 * @see me.ayydxn.hunted.game.GameManager
 */
public class HuntedGameEndEvent extends Event
{
    private static final HandlerList HANDLER_LIST = new HandlerList();

    private final Component message;
    private final GameEndReason gameEndReason;

    /**
     * @param message       The message to display when the game ends.
     * @param gameEndReason The reason why the current ended.
     */
    public HuntedGameEndEvent(Component message, GameEndReason gameEndReason)
    {
        this.message = message;
        this.gameEndReason = gameEndReason;
    }

    @Override
    public @NotNull HandlerList getHandlers()
    {
        return HANDLER_LIST;
    }

    /**
     * <a href="https://docs.papermc.io/paper/dev/custom-events/#creating-a-custom-event">Required by Paper</a>
     */
    public static HandlerList getHandlerList()
    {
        return HANDLER_LIST;
    }

    /**
     * Returns the message to display when the game ends.
     *
     * @return The message to display when the game ends.
     */
    public Component getMessage()
    {
        return this.message;
    }

    /**
     * Returns the reason why the current game had ended.
     *
     * @return The reason why the game ended.
     */
    public GameEndReason getReason()
    {
        return this.gameEndReason;
    }
}
