// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.tiles.essentia.TileJarFillable;

public abstract class TileAbstractJarFillable extends TileJarFillable
{
    int absCount;
    
    public abstract int getCapacity();
    
    public int addToContainer(final Aspect tt, int am) {
        if (am == 0) {
            return am;
        }
        if ((this.amount < this.getCapacity() && tt == this.aspect) || this.amount == 0) {
            this.aspect = tt;
            final int added = Math.min(am, this.getCapacity() - this.amount);
            this.amount += added;
            am -= added;
        }
        this.syncTile(false);
        this.func_70296_d();
        return am;
    }
    
    public int getSuctionAmount(final EnumFacing loc) {
        if (this.amount >= this.getCapacity()) {
            return 0;
        }
        if (this.aspectFilter != null) {
            return 64;
        }
        return 32;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && ++this.absCount % 5 == 0 && this.amount < this.getCapacity()) {
            this.fillAbstractJar();
        }
    }
    
    void fillAbstractJar() {
        final TileEntity te = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, EnumFacing.UP);
        if (te != null) {
            final IEssentiaTransport ic = (IEssentiaTransport)te;
            if (!ic.canOutputTo(EnumFacing.DOWN)) {
                return;
            }
            Aspect ta = null;
            if (this.aspectFilter != null) {
                ta = this.aspectFilter;
            }
            else if (this.aspect != null && this.amount > 0) {
                ta = this.aspect;
            }
            else if (ic.getEssentiaAmount(EnumFacing.DOWN) > 0 && ic.getSuctionAmount(EnumFacing.DOWN) < this.getSuctionAmount(EnumFacing.UP) && this.getSuctionAmount(EnumFacing.UP) >= ic.getMinimumSuction()) {
                ta = ic.getEssentiaType(EnumFacing.DOWN);
            }
            if (ta != null && ic.getSuctionAmount(EnumFacing.DOWN) < this.getSuctionAmount(EnumFacing.UP)) {
                this.addToContainer(ta, ic.takeEssentia(ta, 1, EnumFacing.DOWN));
            }
        }
    }
}
