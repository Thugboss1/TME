// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.server.command.sub;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public interface ISubCommand
{
    void execute(final MinecraftServer p0, final ICommandSender p1, final String[] p2) throws CommandException;
    
    String getName();
    
    List<String> getTabCompletions(final MinecraftServer p0, final ICommandSender p1, final String[] p2, @Nullable final BlockPos p3);
    
    boolean isUsernameIndex(final String[] p0, final int p1);
}
