// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui;

import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.gui.container.ContainerParent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class ContainerControl extends CoreControl
{
    @SideOnly(Side.CLIENT)
    protected GuiControl guiControl;
    
    public ContainerControl(final String name) {
        super(name);
    }
    
    public ContainerParent getParent() {
        return (ContainerParent)this.parent;
    }
    
    public void sendUpdate() {
        this.getParent().updateEqualContainers();
        final NBTTagCompound nbt = new NBTTagCompound();
        this.writeToNBTUpdate(nbt);
        this.sendPacket(nbt);
    }
    
    public void sendPacket(final NBTTagCompound nbt) {
        if (this.parent != null) {
            this.getParent().sendNBTUpdate(this, nbt);
        }
    }
    
    public abstract void writeToNBTUpdate(final NBTTagCompound p0);
    
    public void receivePacket(final NBTTagCompound nbt) {
        this.onPacketReceive(nbt);
    }
    
    public abstract void onPacketReceive(final NBTTagCompound p0);
    
    @SideOnly(Side.CLIENT)
    protected abstract GuiControl createGuiControl();
    
    @SideOnly(Side.CLIENT)
    public GuiControl getGuiControl() {
        if (this.guiControl == null) {
            this.guiControl = this.createGuiControl();
        }
        return this.guiControl;
    }
}
