// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;

public interface IBeekeepingLogic extends INbtWritable, INbtReadable
{
    boolean canWork();
    
    void doWork();
    
    void clearCachedValues();
    
    void syncToClient();
    
    void syncToClient(final EntityPlayerMP p0);
    
    int getBeeProgressPercent();
    
    @SideOnly(Side.CLIENT)
    boolean canDoBeeFX();
    
    @SideOnly(Side.CLIENT)
    void doBeeFX();
    
    List<BlockPos> getFlowerPositions();
    
    default void readData(final PacketBuffer data) throws IOException {
    }
    
    default void writeData(final PacketBuffer data) {
    }
}
