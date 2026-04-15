// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.logger;

import crafttweaker.CraftTweakerAPI;
import java.util.Iterator;
import java.util.ArrayList;
import crafttweaker.api.player.IPlayer;
import java.util.List;
import crafttweaker.runtime.ILogger;

public class MTLogger implements ILogger
{
    private final List<ILogger> loggers;
    private final List<IPlayer> players;
    private final List<ErrorMessage> unprocessed;
    private boolean isDefaultDisabled;
    
    public MTLogger() {
        this.loggers = new ArrayList<ILogger>();
        this.players = new ArrayList<IPlayer>();
        this.unprocessed = new ArrayList<ErrorMessage>();
        this.isDefaultDisabled = false;
    }
    
    public void addLogger(final ILogger logger) {
        this.loggers.add(logger);
    }
    
    public void removeLogger(final ILogger logger) {
        this.loggers.remove(logger);
    }
    
    public void addPlayer(final IPlayer player) {
        this.players.add(player);
        this.logPlayer(player);
    }
    
    public void removePlayer(final IPlayer player) {
        this.players.remove(player);
    }
    
    public void clear() {
        this.unprocessed.clear();
    }
    
    @Override
    public void logCommand(final String message) {
        for (final ILogger logger : this.loggers) {
            logger.logCommand(message);
        }
    }
    
    @Override
    public void logInfo(final String message) {
        for (final ILogger logger : this.loggers) {
            logger.logInfo(message);
        }
    }
    
    @Override
    public void logWarning(final String message) {
        for (final ILogger logger : this.loggers) {
            logger.logWarning(message);
        }
        final String message2 = "§eWARNING: " + message;
        if (this.players.isEmpty()) {
            this.unprocessed.add(new ErrorMessage(message2, true));
        }
        else if (!CraftTweakerAPI.isSuppressingWarnings()) {
            this.players.forEach(player -> player.sendChat(message2));
        }
    }
    
    @Override
    public void logError(final String message) {
        this.logError(message, null);
    }
    
    @Override
    public void logError(final String message, final Throwable exception) {
        for (final ILogger logger : this.loggers) {
            logger.logError(message, exception);
        }
        final String message2 = "§cERROR: " + this.getMessageToSendPlayer(message, exception);
        if (this.players.isEmpty()) {
            this.unprocessed.add(new ErrorMessage(message2, false));
        }
        else if (!CraftTweakerAPI.isSuppressingErrors()) {
            this.players.forEach(player -> player.sendChat(message2));
        }
    }
    
    @Override
    public void logPlayer(final IPlayer player) {
        for (final ErrorMessage errorMessage : this.unprocessed) {
            if (errorMessage.isWarning && !CraftTweakerAPI.isSuppressingWarnings()) {
                player.sendChat(errorMessage.message);
            }
            else {
                if (errorMessage.isWarning || CraftTweakerAPI.isSuppressingErrors()) {
                    continue;
                }
                player.sendChat(errorMessage.message);
            }
        }
    }
    
    @Override
    public void logDefault(final String message) {
        if (!this.isLogDisabled()) {
            this.logInfo(message);
        }
    }
    
    @Override
    public boolean isLogDisabled() {
        return this.isDefaultDisabled;
    }
    
    @Override
    public void setLogDisabled(final boolean logDisabled) {
        this.isDefaultDisabled = logDisabled;
    }
    
    public String getMessageToSendPlayer(final String message, final Throwable exception) {
        if (exception == null) {
            return message;
        }
        if (message == null) {
            return String.valueOf(exception);
        }
        return message + ", caused by " + exception;
    }
    
    private static class ErrorMessage
    {
        final String message;
        final boolean isWarning;
        
        public ErrorMessage(final String message, final boolean isWarning) {
            this.message = message;
            this.isWarning = isWarning;
        }
    }
}
