// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.command;

import net.minecraft.entity.Entity;
import codechicken.lib.raytracer.RayTracer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public abstract class PlayerCommand extends CoreCommand
{
    @Override
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender player) {
        return super.func_184882_a(server, player) && player instanceof EntityPlayer;
    }
    
    @Override
    public void handleCommand(final String command, final String playername, final String[] args, final ICommandSender listener) {
        final EntityPlayerMP player = (EntityPlayerMP)listener;
        this.handleCommand(this.getWorld((EntityPlayer)player), player, args);
    }
    
    public abstract void handleCommand(final WorldServer p0, final EntityPlayerMP p1, final String[] p2);
    
    public static BlockPos traceBlock(final EntityPlayerMP player, final float reach) {
        return RayTracer.retrace((EntityPlayer)player, reach).func_178782_a();
    }
    
    public static Entity traceEntity(final EntityPlayerMP player, final float reach) {
        return RayTracer.retrace((EntityPlayer)player, reach).field_72308_g;
    }
}
