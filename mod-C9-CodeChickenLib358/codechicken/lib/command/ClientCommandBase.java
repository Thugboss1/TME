// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.command;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandException;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.command.CommandBase;

@SideOnly(Side.CLIENT)
public abstract class ClientCommandBase extends CommandBase
{
    public final void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!(sender instanceof EntityPlayerSP)) {
            throw new CommandException("It appears you arent an instance of EntityPlayerSP. Unable to process.", new Object[0]);
        }
        this.execute(Minecraft.func_71410_x(), (EntityPlayerSP)sender, args);
    }
    
    public abstract void execute(final Minecraft p0, final EntityPlayerSP p1, final String[] p2) throws CommandException;
}
