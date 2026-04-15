// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;

public abstract class CraftTweakerCommand
{
    private static final ITextComponent[] NO_DESCRIPTION;
    protected final String subCommandName;
    private ITextComponent[] description;
    
    public CraftTweakerCommand(final String subCommandName) {
        this.subCommandName = subCommandName;
        this.init();
    }
    
    protected abstract void init();
    
    public ITextComponent[] getDescription() {
        return (this.description == null) ? CraftTweakerCommand.NO_DESCRIPTION : this.description;
    }
    
    public void setDescription(final ITextComponent... descriptionIn) {
        this.description = descriptionIn;
    }
    
    public List<String> getSubSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return Collections.emptyList();
    }
    
    public String getSubCommandName() {
        return this.subCommandName;
    }
    
    public abstract void executeCommand(final MinecraftServer p0, final ICommandSender p1, final String[] p2);
    
    static {
        NO_DESCRIPTION = new ITextComponent[] { SpecialMessagesChat.getNormalMessage("No Description provided") };
    }
}
