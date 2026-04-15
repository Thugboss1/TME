// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.entity.Entity;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.WorldServer;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerBase;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraft.util.ITickable;

public class TilePedastal extends XUTile implements ITickable
{
    public NBTSerializable.NBTUUID target;
    public SingleStackHandlerBase handler;
    
    public TilePedastal() {
        this.target = this.registerNBT("target", new NBTSerializable.NBTUUID());
        this.handler = new SingleStackHandlerBase() {
            @ItemStackNonNull
            @Override
            public ItemStack getStack() {
                if (TilePedastal.this.target.value != null && TilePedastal.this.field_145850_b instanceof WorldServer) {
                    final Entity entity = ((WorldServer)TilePedastal.this.field_145850_b).func_175733_a(TilePedastal.this.target.value);
                    if (entity instanceof EntityItem) {
                        return ((EntityItem)entity).func_92059_d();
                    }
                }
                return StackHelper.empty();
            }
            
            @Override
            public void setStack(@ItemStackNonNull final ItemStack stack) {
                if (!(TilePedastal.this.field_145850_b instanceof WorldServer)) {
                    return;
                }
                if (TilePedastal.this.target.value != null) {
                    final Entity entity = ((WorldServer)TilePedastal.this.field_145850_b).func_175733_a(TilePedastal.this.target.value);
                    if (entity instanceof EntityItem && !entity.field_70128_L) {
                        ((EntityItem)entity).func_92058_a(stack);
                    }
                }
            }
        };
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K || this.target.value == null) {
            return;
        }
        final Entity entity = ((WorldServer)this.field_145850_b).func_175733_a(this.target.value);
        if (entity != null) {
            if (entity instanceof EntityItem && !entity.field_70128_L) {
                final EntityItem item = (EntityItem)entity;
                item.func_174869_p();
                item.func_189654_d(true);
                item.getEntityData().func_74757_a("Pedastal", true);
            }
            else {
                this.target.value = null;
            }
        }
    }
}
