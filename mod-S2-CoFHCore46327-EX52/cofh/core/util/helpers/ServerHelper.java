// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.World;

public final class ServerHelper
{
    private ServerHelper() {
    }
    
    public static boolean isClientWorld(final World world) {
        return world.field_72995_K;
    }
    
    public static boolean isServerWorld(final World world) {
        return !world.field_72995_K;
    }
    
    public static boolean isSinglePlayerServer() {
        return FMLCommonHandler.instance().getMinecraftServerInstance() != null;
    }
    
    public static boolean isMultiPlayerServer() {
        return FMLCommonHandler.instance().getMinecraftServerInstance() == null;
    }
    
    public static void sendItemUsePacket(final World world, final BlockPos pos, final EnumFacing hitSide, final EnumHand hand, final float hitX, final float hitY, final float hitZ) {
        if (isServerWorld(world)) {
            return;
        }
        final NetHandlerPlayClient netClientHandler = (NetHandlerPlayClient)FMLClientHandler.instance().getClientPlayHandler();
        netClientHandler.func_147297_a((Packet)new CPacketPlayerTryUseItemOnBlock(pos, hitSide, hand, hitX, hitY, hitZ));
    }
}
