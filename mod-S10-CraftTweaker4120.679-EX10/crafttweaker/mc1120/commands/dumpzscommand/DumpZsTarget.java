// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands.dumpzscommand;

import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;

public abstract class DumpZsTarget
{
    public final String argumentName;
    
    protected DumpZsTarget(final String argumentName) {
        this.argumentName = argumentName;
    }
    
    public abstract String getDescription();
    
    public abstract void execute(final ICommandSender p0, final MinecraftServer p1);
}
