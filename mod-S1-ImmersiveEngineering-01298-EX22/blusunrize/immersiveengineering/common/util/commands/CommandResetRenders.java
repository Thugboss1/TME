// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.commands;

import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandResetRenders extends CommandBase
{
    @Nonnull
    public String func_71517_b() {
        return "resetrender";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "Reset the render caches of Immersive Engineering and its addons";
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) {
        ImmersiveEngineering.proxy.clearRenderCaches();
    }
    
    public int func_82362_a() {
        return 0;
    }
}
