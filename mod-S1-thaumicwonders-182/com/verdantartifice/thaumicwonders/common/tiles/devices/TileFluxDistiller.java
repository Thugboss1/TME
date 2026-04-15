// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.block.properties.IProperty;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockFluxDistiller;
import net.minecraft.block.state.IBlockState;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockFluxCapacitor;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ITickable;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.aspects.IAspectContainer;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileFluxDistiller extends TileTW implements IAspectContainer, IEssentiaTransport, ITickable
{
    protected static final int PROCESS_TIME = 20;
    protected static final int MAX_CHARGE = 10;
    protected static final int MAX_ESSENTIA = 1;
    protected int amount;
    protected int tickCounter;
    
    public TileFluxDistiller() {
        this.amount = 0;
        this.tickCounter = 0;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.amount = compound.func_74765_d("essentia");
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        compound.func_74777_a("essentia", (short)this.amount);
        return compound;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && ++this.tickCounter % 20 == 0) {
            final IBlockState capacitorState = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b());
            if (capacitorState != null && capacitorState.func_177230_c() == BlocksTW.FLUX_CAPACITOR) {
                final BlockFluxCapacitor capacitorBlock = (BlockFluxCapacitor)capacitorState.func_177230_c();
                final int capacitorCharge = capacitorBlock.getCharge(this.field_145850_b, this.field_174879_c.func_177977_b());
                final int distillerCharge = this.getCharge();
                if (capacitorCharge > 0 && distillerCharge < 10) {
                    capacitorBlock.decrementCharge(this.field_145850_b, this.field_174879_c.func_177977_b(), 1);
                    this.setCharge(distillerCharge + 1);
                }
                else if (distillerCharge >= 10 && this.amount < 1) {
                    ++this.amount;
                    this.setCharge(0);
                    this.syncTile(false);
                    this.func_70296_d();
                }
            }
        }
    }
    
    protected int getCharge() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() == BlocksTW.FLUX_DISTILLER) {
            return state.func_177230_c().func_176201_c(state);
        }
        return 0;
    }
    
    protected void setCharge(final int charge) {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() == BlocksTW.FLUX_DISTILLER) {
            this.field_145850_b.func_175656_a(this.field_174879_c, state.func_177226_a((IProperty)BlockFluxDistiller.CHARGE, (Comparable)charge));
        }
    }
    
    public int addEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        return 0;
    }
    
    public boolean canInputFrom(final EnumFacing face) {
        return false;
    }
    
    public boolean canOutputTo(final EnumFacing face) {
        return face == EnumFacing.UP;
    }
    
    public int getEssentiaAmount(final EnumFacing face) {
        return this.amount;
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        return Aspect.FLUX;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        return 0;
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        return null;
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return face == EnumFacing.UP;
    }
    
    public void setSuction(final Aspect aspect, final int amt) {
    }
    
    public int takeEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        return (this.canOutputTo(face) && this.takeFromContainer(aspect, amt)) ? amt : 0;
    }
    
    public int addToContainer(final Aspect aspect, final int toAdd) {
        if (toAdd == 0) {
            return 0;
        }
        if (this.amount >= 1 || aspect != Aspect.FLUX) {
            this.syncTile(false);
            this.func_70296_d();
            return toAdd;
        }
        final int added = Math.min(toAdd, 1 - this.amount);
        this.amount += added;
        this.syncTile(false);
        this.func_70296_d();
        return toAdd - added;
    }
    
    public int containerContains(final Aspect aspect) {
        return (aspect == Aspect.FLUX) ? this.amount : 0;
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        return aspect == Aspect.FLUX;
    }
    
    public boolean doesContainerContain(final AspectList aspectList) {
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.doesContainerContainAmount(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int amt) {
        return aspect == Aspect.FLUX && this.amount >= amt;
    }
    
    public AspectList getAspects() {
        final AspectList list = new AspectList();
        if (this.amount > 0) {
            list.add(Aspect.FLUX, this.amount);
        }
        return list;
    }
    
    public void setAspects(final AspectList aspectList) {
        if (aspectList != null && aspectList.size() > 0) {
            this.amount = aspectList.getAmount(Aspect.FLUX);
        }
    }
    
    public boolean takeFromContainer(final AspectList aspectList) {
        if (!this.doesContainerContain(aspectList)) {
            return false;
        }
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.takeFromContainer(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean takeFromContainer(final Aspect aspect, final int amt) {
        if (aspect == Aspect.FLUX && this.amount >= amt) {
            this.amount -= amt;
            this.syncTile(false);
            this.func_70296_d();
            return true;
        }
        return false;
    }
}
