// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.network;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import WayofTime.bloodmagic.util.ChatUtil;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class BloodMagicPacketHandler
{
    public static final SimpleNetworkWrapper INSTANCE;
    
    public static void init() {
        BloodMagicPacketHandler.INSTANCE.registerMessage((Class)ChatUtil.PacketNoSpamChat.Handler.class, (Class)ChatUtil.PacketNoSpamChat.class, 0, Side.CLIENT);
        BloodMagicPacketHandler.INSTANCE.registerMessage((Class)ItemRouterButtonPacketProcessor.class, (Class)ItemRouterButtonPacketProcessor.class, 1, Side.SERVER);
        BloodMagicPacketHandler.INSTANCE.registerMessage((Class)PlayerVelocityPacketProcessor.class, (Class)PlayerVelocityPacketProcessor.class, 2, Side.CLIENT);
        BloodMagicPacketHandler.INSTANCE.registerMessage((Class)PlayerFallDistancePacketProcessor.class, (Class)PlayerFallDistancePacketProcessor.class, 3, Side.SERVER);
        BloodMagicPacketHandler.INSTANCE.registerMessage((Class)SigilHoldingPacketProcessor.class, (Class)SigilHoldingPacketProcessor.class, 4, Side.SERVER);
        BloodMagicPacketHandler.INSTANCE.registerMessage((Class)KeyProcessor.class, (Class)KeyProcessor.class, 5, Side.SERVER);
        BloodMagicPacketHandler.INSTANCE.registerMessage((Class)DemonAuraPacketProcessor.class, (Class)DemonAuraPacketProcessor.class, 6, Side.CLIENT);
        BloodMagicPacketHandler.INSTANCE.registerMessage((Class)ItemRouterAmountPacketProcessor.class, (Class)ItemRouterAmountPacketProcessor.class, 7, Side.SERVER);
    }
    
    public static void sendToAllAround(final IMessage message, final TileEntity te, final int range) {
        BloodMagicPacketHandler.INSTANCE.sendToAllAround(message, new NetworkRegistry.TargetPoint(te.func_145831_w().field_73011_w.getDimension(), (double)te.func_174877_v().func_177958_n(), (double)te.func_174877_v().func_177956_o(), (double)te.func_174877_v().func_177952_p(), (double)range));
    }
    
    public static void sendToAllAround(final IMessage message, final TileEntity te) {
        sendToAllAround(message, te, 64);
    }
    
    public static void sendTo(final IMessage message, final EntityPlayerMP player) {
        BloodMagicPacketHandler.INSTANCE.sendTo(message, player);
    }
    
    static {
        INSTANCE = new SimpleNetworkWrapper("bloodmagic");
    }
}
