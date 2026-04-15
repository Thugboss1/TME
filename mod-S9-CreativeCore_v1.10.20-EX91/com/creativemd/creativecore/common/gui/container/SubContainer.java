// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.container;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.packet.gui.ContainerControlUpdatePacket;
import com.creativemd.creativecore.common.packet.gui.GuiNBTPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import com.creativemd.creativecore.common.packet.gui.GuiUpdatePacket;
import com.creativemd.creativecore.common.gui.ContainerControl;
import com.n247s.api.eventapi.eventsystem.EventType;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.creativecore.common.packet.PacketHandler;
import com.creativemd.creativecore.common.packet.gui.GuiLayerPacket;
import com.creativemd.creativecore.common.gui.premade.SubContainerEmpty;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import com.creativemd.creativecore.common.event.CreativeCoreEventBus;
import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import net.minecraft.entity.player.EntityPlayer;

public abstract class SubContainer extends ContainerParent
{
    public EntityPlayer player;
    public ContainerSub container;
    private CreativeCoreEventBus eventBus;
    
    public SubContainer(final EntityPlayer player) {
        this("container", player);
    }
    
    public SubContainer(final String name, final EntityPlayer player) {
        super(name);
        this.player = player;
        this.eventBus = new CreativeCoreEventBus(player.func_130014_f_().field_72995_K);
        this.addListener(this);
    }
    
    public boolean isTopLayer() {
        return this.container.isTopLayer(this);
    }
    
    public int getLayerID() {
        return this.container.layers.indexOf(this);
    }
    
    public SubContainer createLayerFromPacket(final World world, final EntityPlayer player, final NBTTagCompound nbt) {
        if (nbt.func_74767_n("dialog")) {
            return new SubContainerEmpty(player);
        }
        return null;
    }
    
    public void closeLayer(final NBTTagCompound nbt) {
        this.closeLayer(nbt, false);
    }
    
    public void closeLayer(final NBTTagCompound nbt, final boolean isPacket) {
        if (!isPacket) {
            PacketHandler.sendPacketToServer(new GuiLayerPacket(nbt, this.getLayerID(), true));
        }
        this.onClosed();
        this.onLayerClosed(nbt, this);
        this.container.layers.remove(this);
    }
    
    public void onLayerClosed(final NBTTagCompound nbt, final SubContainer container) {
    }
    
    public void openNewLayer(final NBTTagCompound nbt) {
        this.openNewLayer(nbt, false);
    }
    
    public void openNewLayer(final NBTTagCompound nbt, final boolean isPacket) {
        final SubContainer Subcontainer = this.createLayerFromPacket(this.player.field_70170_p, this.player, nbt);
        Subcontainer.container = this.container;
        this.container.layers.add(Subcontainer);
        if (!isPacket) {
            PacketHandler.sendPacketToServer(new GuiLayerPacket(nbt, this.getLayerID(), false));
        }
    }
    
    @Override
    public boolean isInteractable() {
        return super.isInteractable() && this.isTopLayer();
    }
    
    @Override
    public boolean raiseEvent(final ControlEvent event) {
        return !this.eventBus.raiseEvent(event);
    }
    
    @Override
    public void addListener(final Object listener) {
        this.eventBus.RegisterEventListener(listener);
    }
    
    @Override
    public void removeListener(final Object listener) {
        this.eventBus.removeEventListener(listener);
    }
    
    @Override
    public void onClosed() {
        for (int i = 0; i < this.controls.size(); ++i) {
            this.controls.get(i).onClosed();
        }
        this.eventBus.removeAllEventListeners();
    }
    
    @Override
    public void onOpened() {
        this.createControls();
        for (int i = 0; i < this.controls.size(); ++i) {
            this.controls.get(i).parent = this;
            this.controls.get(i).onOpened();
            this.controls.get(i).setID(i);
        }
        if (!this.player.func_130014_f_().field_72995_K) {
            final NBTTagCompound nbt = new NBTTagCompound();
            this.writeOpeningNBT(nbt);
            if (!nbt.func_82582_d()) {
                PacketHandler.sendPacketToPlayer(new GuiUpdatePacket(nbt, true, this.getLayerID()), (EntityPlayerMP)this.player);
            }
        }
    }
    
    @Override
    public void receivePacket(final NBTTagCompound nbt) {
        if (nbt.func_74767_n("newNonSyncedLayer")) {
            final SubContainer newContainer = new SubContainerEmpty(this.player);
            newContainer.container = this.container;
            this.container.layers.add(newContainer);
            return;
        }
        super.receivePacket(nbt);
    }
    
    @Override
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    public abstract void createControls();
    
    @Override
    public void updateEqualContainers() {
    }
    
    public void sendNBTToGui(final NBTTagCompound nbt) {
        if (this.player instanceof EntityPlayerMP) {
            PacketHandler.sendPacketToPlayer(new GuiNBTPacket(nbt), (EntityPlayerMP)this.player);
        }
    }
    
    public void sendNBTUpdate(final NBTTagCompound nbt) {
        this.sendNBTUpdate(null, nbt);
    }
    
    @Override
    public void sendNBTUpdate(final ContainerControl control, final NBTTagCompound nbt) {
        final String name = (control != null) ? control.name : null;
        if (this.player.func_130014_f_().field_72995_K) {
            PacketHandler.sendPacketToServer(new ContainerControlUpdatePacket(this.getLayerID(), name, nbt));
        }
        else {
            PacketHandler.sendPacketToPlayer(new ContainerControlUpdatePacket(this.getLayerID(), name, nbt), (EntityPlayerMP)this.player);
        }
    }
    
    public void writeOpeningNBT(final NBTTagCompound nbt) {
    }
    
    @Override
    public void writeToNBTUpdate(final NBTTagCompound nbt) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    protected GuiControl createGuiControl() {
        return null;
    }
}
