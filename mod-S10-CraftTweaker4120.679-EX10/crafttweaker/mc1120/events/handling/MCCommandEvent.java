// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.command.ICommand;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.command.ICommandSender;
import crafttweaker.api.event.CommandEvent;

public class MCCommandEvent implements CommandEvent
{
    private final net.minecraftforge.event.CommandEvent event;
    
    public MCCommandEvent(final net.minecraftforge.event.CommandEvent event) {
        this.event = event;
    }
    
    @Override
    public ICommandSender getCommandSender() {
        return CraftTweakerMC.getICommandSender(this.event.getSender());
    }
    
    @Override
    public ICommand getCommand() {
        return CraftTweakerMC.getICommand(this.event.getCommand());
    }
    
    @Override
    public String[] getParameters() {
        return this.event.getParameters();
    }
    
    @Override
    public void setParameters(final String[] parameters) {
        this.event.setParameters(parameters);
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
}
