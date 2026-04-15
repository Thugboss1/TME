// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Collections;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.api.apiculture.IBeekeepingLogic;

public class FakeBeekeepingLogic implements IBeekeepingLogic
{
    public static final FakeBeekeepingLogic instance;
    
    private FakeBeekeepingLogic() {
    }
    
    @Override
    public boolean canWork() {
        return false;
    }
    
    @Override
    public void doWork() {
    }
    
    @Override
    public void clearCachedValues() {
    }
    
    @Override
    public void syncToClient() {
    }
    
    @Override
    public void syncToClient(final EntityPlayerMP player) {
    }
    
    @Override
    public int getBeeProgressPercent() {
        return 0;
    }
    
    @Override
    public boolean canDoBeeFX() {
        return false;
    }
    
    @Override
    public void doBeeFX() {
    }
    
    @Override
    public List<BlockPos> getFlowerPositions() {
        return Collections.emptyList();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        return nbttagcompound;
    }
    
    static {
        instance = new FakeBeekeepingLogic();
    }
}
