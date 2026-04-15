// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.commands;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandShaders extends CommandBase
{
    @Nonnull
    public String func_71517_b() {
        return "clearshaders";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "/ie clearshaders [player name]";
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) {
        final String player = (args.length > 0) ? args[0].trim() : sender.func_70005_c_();
        if (ShaderRegistry.receivedShaders.containsKey((Object)player)) {
            ShaderRegistry.receivedShaders.get((Object)player).clear();
        }
        ShaderRegistry.recalculatePlayerTotalWeight(player);
        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.command.shaders.clear.sucess", new Object[] { player }));
    }
    
    @Nonnull
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return func_71530_a(args, server.func_71213_z());
    }
    
    public int func_82362_a() {
        return 4;
    }
}
