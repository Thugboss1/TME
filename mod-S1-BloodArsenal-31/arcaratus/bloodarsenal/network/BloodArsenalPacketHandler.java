// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.network;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class BloodArsenalPacketHandler
{
    public static final SimpleNetworkWrapper INSTANCE;
    
    public static void init() {
        BloodArsenalPacketHandler.INSTANCE.registerMessage((Class)SigilAugmentedHoldingPacketProcessor.class, (Class)SigilAugmentedHoldingPacketProcessor.class, 0, Side.SERVER);
        BloodArsenalPacketHandler.INSTANCE.registerMessage((Class)ProfilablePacketProcessor.class, (Class)ProfilablePacketProcessor.class, 1, Side.SERVER);
    }
    
    public static void sendToAllAround(final IMessage message, final TileEntity te, final int range) {
        BloodArsenalPacketHandler.INSTANCE.sendToAllAround(message, new NetworkRegistry.TargetPoint(te.func_145831_w().field_73011_w.getDimension(), (double)te.func_174877_v().func_177958_n(), (double)te.func_174877_v().func_177956_o(), (double)te.func_174877_v().func_177952_p(), (double)range));
    }
    
    public static void sendToAllAround(final IMessage message, final TileEntity te) {
        sendToAllAround(message, te, 64);
    }
    
    public static void sendTo(final IMessage message, final EntityPlayerMP player) {
        BloodArsenalPacketHandler.INSTANCE.sendTo(message, player);
    }
    
    static {
        INSTANCE = new SimpleNetworkWrapper("bloodarsenal");
    }
}
