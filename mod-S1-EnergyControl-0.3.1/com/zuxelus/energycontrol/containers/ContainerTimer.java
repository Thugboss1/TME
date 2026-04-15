// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import java.util.Iterator;
import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntityTimer;
import net.minecraft.inventory.Container;

public class ContainerTimer extends Container
{
    public TileEntityTimer te;
    private int lastTime;
    private boolean lastIsWorking;
    
    public ContainerTimer(final EntityPlayer player, final TileEntityTimer te) {
        this.te = te;
        this.lastTime = 0;
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return player.func_70092_e(this.te.func_174877_v().func_177958_n() + 0.5, this.te.func_174877_v().func_177956_o() + 0.5, this.te.func_174877_v().func_177952_p() + 0.5) <= 64.0;
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        final int time = this.te.getTime();
        final boolean isWorking = this.te.getIsWorking();
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.lastTime != time) {
                NetworkHelper.updateClientTileEntity(listener, this.te.func_174877_v(), 1, time);
            }
            if (this.lastIsWorking != isWorking) {
                NetworkHelper.updateClientTileEntity(listener, this.te.func_174877_v(), 2, isWorking ? 1 : 0);
            }
        }
        this.lastTime = time;
        this.lastIsWorking = isWorking;
    }
}
