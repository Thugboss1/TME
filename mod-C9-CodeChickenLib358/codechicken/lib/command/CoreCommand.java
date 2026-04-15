// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.command;

import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.world.WorldServer;
import net.minecraft.server.MinecraftServer;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.util.ServerUtils;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;

public abstract class CoreCommand implements ICommand
{
    public static void chatT(final ICommandSender sender, final String s, final Object... params) {
        sender.func_145747_a((ITextComponent)new TextComponentTranslation(s, params));
    }
    
    public static void chatOpsT(final String s, final Object... params) {
        for (final EntityPlayerMP player : ServerUtils.getPlayers()) {
            if (FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_152596_g(player.func_146103_bH())) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation(s, params));
            }
        }
    }
    
    public abstract boolean isOpOnly();
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender commandSender) {
        return "/" + this.func_71517_b() + " help";
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) {
        if (args.length < this.minimumParameters() || (args.length == 1 && args[0].equals("help"))) {
            this.printHelp(sender);
            return;
        }
        String command = this.func_71517_b();
        for (final String arg : args) {
            command = command + " " + arg;
        }
        this.handleCommand(command, sender.func_70005_c_(), args, sender);
    }
    
    public abstract void handleCommand(final String p0, final String p1, final String[] p2, final ICommandSender p3);
    
    public abstract void printHelp(final ICommandSender p0);
    
    public final EntityPlayerMP getPlayer(final String name) {
        return ServerUtils.getPlayer(name);
    }
    
    public WorldServer getWorld(final int dimension) {
        return DimensionManager.getWorld(dimension);
    }
    
    public WorldServer getWorld(final EntityPlayer player) {
        return (WorldServer)player.field_70170_p;
    }
    
    public int compareTo(final ICommand o) {
        return this.func_71517_b().compareTo(o.func_71517_b());
    }
    
    @Nonnull
    public List<String> func_71514_a() {
        return new ArrayList<String>();
    }
    
    @Nonnull
    public List<String> func_184883_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args, final BlockPos pos) {
        return null;
    }
    
    public boolean func_82358_a(@Nonnull final String[] args, final int index) {
        return false;
    }
    
    public boolean func_184882_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender commandSender) {
        if (!this.isOpOnly()) {
            return true;
        }
        if (commandSender instanceof EntityPlayer) {
            return FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_152596_g(((EntityPlayer)commandSender).func_146103_bH());
        }
        return commandSender instanceof MinecraftServer;
    }
    
    public abstract int minimumParameters();
}
