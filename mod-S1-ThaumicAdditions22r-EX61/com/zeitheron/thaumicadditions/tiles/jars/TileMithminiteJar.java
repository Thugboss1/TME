// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles.jars;

import net.minecraft.util.EnumFacing;
import thaumcraft.api.aura.AuraHelper;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.thaumicadditions.tiles.TileAbstractJarFillable;

public class TileMithminiteJar extends TileAbstractJarFillable
{
    @Override
    public int getCapacity() {
        return 4005;
    }
    
    @Override
    public int addToContainer(final Aspect tt, int am) {
        final boolean up = this.amount < this.getCapacity();
        if (am == 0) {
            return am;
        }
        if (tt == this.aspect || this.amount == 0) {
            this.aspect = tt;
            this.amount += am;
            am = 0;
            final int overfill = this.amount - 4000;
            if (overfill > 0) {
                if (this.field_145850_b.field_73012_v.nextInt(250 - overfill) == 0) {
                    AuraHelper.polluteAura(this.func_145831_w(), this.func_174877_v(), 1.0f, true);
                }
                this.amount -= overfill;
            }
        }
        if (up) {
            this.syncTile(false);
            this.func_70296_d();
        }
        return am;
    }
    
    public int getMinimumSuction() {
        return (this.aspectFilter != null) ? 48 : 32;
    }
    
    @Override
    public int getSuctionAmount(final EnumFacing loc) {
        if (this.aspectFilter != null && this.amount < 250) {
            return 48;
        }
        return 32;
    }
}
