// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.thaumicadditions.inventory.container.ContainerCrystalBag;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.client.Minecraft;
import com.zeitheron.thaumicadditions.inventory.gui.GuiCrystalBag;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketCrystalBagAspects implements IPacket
{
    AspectList list;
    
    public static PacketCrystalBagAspects create(final AspectList aspects) {
        final PacketCrystalBagAspects p = new PacketCrystalBagAspects();
        p.list = aspects;
        return p;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        this.list.writeToNBT(nbt);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        (this.list = new AspectList()).readFromNBT(nbt);
    }
    
    @SideOnly(Side.CLIENT)
    public void executeOnClient2(final PacketContext net) {
        final GuiCrystalBag bag = (GuiCrystalBag)Cast.cast((Object)Minecraft.func_71410_x().field_71462_r, (Class)GuiCrystalBag.class);
        if (bag != null) {
            ((ContainerCrystalBag)bag.getContainer()).aspects = this.list;
        }
    }
}
