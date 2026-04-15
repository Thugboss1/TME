// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.props.NetPropertyAbstract;
import com.zeitheron.hammercore.net.props.IPropertyChangeHandler;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.net.props.NetPropertyBool;
import com.zeitheron.hammercore.net.props.NetPropertyItemStack;

public class TileLyingItem extends TileSyncable
{
    public final NetPropertyItemStack lying;
    public final NetPropertyBool placedByPlayer;
    
    public TileLyingItem() {
        this.lying = new NetPropertyItemStack(this, ItemStack.field_190927_a);
        this.placedByPlayer = new NetPropertyBool(this, false);
    }
    
    @Override
    public void notifyOfChange(final NetPropertyAbstract prop) {
        if (this.lying.get().func_190926_b() && !this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
    }
    
    @Override
    public void readNBT(final NBTTagCompound nbt) {
    }
    
    @Override
    public void writeNBT(final NBTTagCompound nbt) {
    }
}
