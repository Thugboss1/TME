// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.util.MekanismUtils;
import mekanism.common.Mekanism;
import mekanism.common.content.boiler.SynchronizedBoilerData;
import net.minecraft.util.ITickable;
import mekanism.common.multiblock.TileEntityInternalMultiblock;

public class TileEntitySuperheatingElement extends TileEntityInternalMultiblock implements ITickable
{
    public boolean prevHot;
    
    public void func_73660_a() {
        super.func_73660_a();
    }
    
    @Override
    public void setMultiblock(final String id) {
        boolean packet = false;
        if (id == null && this.multiblockUUID != null) {
            SynchronizedBoilerData.clientHotMap.remove(this.multiblockUUID);
            packet = true;
        }
        else if (id != null && this.multiblockUUID == null) {
            packet = true;
        }
        super.setMultiblock(id);
        if (packet && !this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendUpdatePacket(this);
        }
    }
    
    @Override
    public void onUpdate() {
        if (this.field_145850_b.field_72995_K) {
            boolean newHot = false;
            if (this.multiblockUUID != null && SynchronizedBoilerData.clientHotMap.get(this.multiblockUUID) != null) {
                newHot = SynchronizedBoilerData.clientHotMap.get(this.multiblockUUID);
            }
            if (this.prevHot != newHot) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
                this.prevHot = newHot;
            }
        }
    }
}
