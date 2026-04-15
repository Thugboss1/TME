// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.inventory.container.ContainerCrystalBag;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketCrystalBagAspectClick implements IPacket
{
    Aspect a;
    boolean shift;
    int btn;
    
    public static PacketCrystalBagAspectClick create(final Aspect a, final boolean shift, final int button) {
        final PacketCrystalBagAspectClick p = new PacketCrystalBagAspectClick();
        p.a = a;
        p.shift = shift;
        p.btn = button;
        return p;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        if (this.a != null) {
            nbt.func_74778_a("a", this.a.getTag());
        }
        nbt.func_74757_a("s", this.shift);
        nbt.func_74768_a("b", this.btn);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.a = Aspect.getAspect(nbt.func_74779_i("a"));
        this.shift = nbt.func_74767_n("s");
        this.btn = nbt.func_74762_e("b");
    }
    
    public void executeOnServer2(final PacketContext net) {
        final EntityPlayerMP mp = net.getSender();
        if (mp != null && mp.field_71070_bA instanceof ContainerCrystalBag) {
            final ContainerCrystalBag bag = (ContainerCrystalBag)mp.field_71070_bA;
            bag.onAspectClick((EntityPlayer)mp, this.a, this.shift, this.btn);
        }
    }
}
