// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.premade;

import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import com.creativemd.creativecore.common.gui.container.SubContainer;

public abstract class SubContainerTileEntity extends SubContainer
{
    protected int currenTick;
    public TileEntity te;
    
    public SubContainerTileEntity(final EntityPlayer player, final TileEntity te) {
        super(player);
        this.te = te;
    }
    
    @Override
    public void writeOpeningNBT(final NBTTagCompound nbt) {
        this.writeToNBTUpdate(nbt);
    }
    
    @Override
    public void writeToNBTUpdate(final NBTTagCompound nbt) {
        nbt.func_74757_a("teUpdate", true);
        this.te.func_189515_b(nbt);
    }
    
    @Override
    public void receivePacket(final NBTTagCompound nbt) {
        if (nbt.func_74767_n("teUpdate")) {
            this.te.func_145839_a(nbt);
        }
        else {
            super.receivePacket(nbt);
        }
    }
    
    @Override
    public void onOpened() {
        super.onOpened();
        this.container.coord = this.te.func_174877_v();
    }
    
    public boolean shouldTick() {
        return true;
    }
    
    public int getUpdateTickRate() {
        return 10;
    }
    
    @Override
    public void onTick() {
        if (this.shouldTick()) {
            ++this.currenTick;
            if (this.currenTick > this.getUpdateTickRate()) {
                this.sendUpdate();
                this.currenTick = 0;
            }
        }
    }
    
    @Override
    public void updateEqualContainers() {
        for (int i = 0; i < GuiHandler.openContainers.size(); ++i) {
            if (GuiHandler.openContainers.get(i).coord.equals((Object)this.container.coord)) {
                for (int j = 0; j < GuiHandler.openContainers.get(i).layers.size(); ++j) {
                    GuiHandler.openContainers.get(i).layers.get(j).onOpened();
                }
            }
        }
    }
}
