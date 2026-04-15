// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketDropItem implements IPacket
{
    ItemStack stack;
    NBTTagCompound ei;
    
    public PacketDropItem(final ItemStack stack) {
        this.stack = stack;
    }
    
    public PacketDropItem(final EntityItem ei) {
        this.stack = ItemStack.field_190927_a;
        this.ei = ei.func_189511_e(new NBTTagCompound());
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("i", (NBTBase)this.stack.func_77955_b(new NBTTagCompound()));
        if (this.ei != null) {
            nbt.func_74782_a("e", (NBTBase)this.ei);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.stack = new ItemStack(nbt.func_74775_l("i"));
        if (nbt.func_74764_b("e")) {
            this.ei = nbt.func_74775_l("e");
        }
    }
    
    @Override
    public void executeOnServer2(final PacketContext net) {
        final EntityPlayerMP mp = net.getSender();
        final EntityItem ei = new EntityItem(mp.field_70170_p, mp.field_70165_t, mp.field_70163_u, mp.field_70161_v, this.stack);
        ei.func_174868_q();
        if (ei != null) {
            ei.func_70020_e(this.ei);
        }
        mp.field_70170_p.func_72838_d((Entity)ei);
    }
    
    static {
        IPacket.handle(PacketDropItem.class, () -> new PacketDropItem(ItemStack.field_190927_a));
    }
}
