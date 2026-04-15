// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import thaumcraft.api.aspects.AspectList;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.util.ITickable;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.aspects.IAspectContainer;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public abstract class AbstractTileResearchEngine extends TileTW implements IAspectContainer, IEssentiaTransport, ITickable, IResearchEngine
{
    protected int amount;
    protected int tickCounter;
    
    public AbstractTileResearchEngine() {
        this.amount = 0;
        this.tickCounter = 0;
    }
    
    public abstract int getCost();
    
    public abstract int getCapacity();
    
    public abstract Aspect getAspect();
    
    public boolean isFueled() {
        return this.amount >= this.getCost();
    }
    
    public boolean deductCost() {
        return this.takeFromContainer(this.getAspect(), this.getCost());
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
        if (!this.field_145850_b.field_72995_K && ++this.tickCounter % 5 == 0 && this.amount < this.getCapacity()) {
            this.fill();
        }
    }
    
    private void fill() {
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (this.canInputFrom(face)) {
                final TileEntity te = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, face);
                if (te != null && te instanceof IEssentiaTransport) {
                    final IEssentiaTransport otherTile = (IEssentiaTransport)te;
                    if (otherTile.canOutputTo(face.func_176734_d())) {
                        if (otherTile.getEssentiaType(face.func_176734_d()) == this.getAspect() && otherTile.getEssentiaAmount(face.func_176734_d()) > 0 && this.getSuctionAmount(face) > otherTile.getSuctionAmount(face.func_176734_d()) && this.getSuctionAmount(face) >= otherTile.getMinimumSuction()) {
                            final int taken = otherTile.takeEssentia(this.getAspect(), 1, face.func_176734_d());
                            final int leftover = this.addToContainer(this.getAspect(), taken);
                            if (leftover > 0) {
                                ThaumicWonders.LOGGER.info("{} spilling {} essentia on fill", (Object)this.field_145854_h.getRegistryName().func_110623_a(), (Object)leftover);
                                AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, (float)leftover, true);
                            }
                            this.syncTile(false);
                            this.func_70296_d();
                            if (this.amount >= this.getCapacity()) {
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
    
    public int addEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        if (this.canInputFrom(face)) {
            return amt - this.addToContainer(aspect, amt);
        }
        return 0;
    }
    
    public boolean canInputFrom(final EnumFacing face) {
        return this.isConnectable(face);
    }
    
    public boolean canOutputTo(final EnumFacing face) {
        return false;
    }
    
    public int getEssentiaAmount(final EnumFacing face) {
        return this.amount;
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        return this.getAspect();
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        return (this.amount >= this.getCapacity()) ? 0 : 128;
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        return this.getAspect();
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return face != EnumFacing.UP;
    }
    
    public void setSuction(final Aspect aspect, final int amt) {
    }
    
    public int takeEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        return 0;
    }
    
    public int addToContainer(final Aspect aspect, final int toAdd) {
        if (toAdd == 0) {
            return 0;
        }
        if (this.amount >= this.getCapacity() || aspect != this.getAspect()) {
            this.syncTile(false);
            this.func_70296_d();
            return toAdd;
        }
        final int added = Math.min(toAdd, this.getCapacity() - this.amount);
        this.amount += added;
        this.syncTile(false);
        this.func_70296_d();
        return toAdd - added;
    }
    
    public int containerContains(final Aspect aspect) {
        return (aspect == this.getAspect()) ? this.amount : 0;
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        return aspect == this.getAspect();
    }
    
    public boolean doesContainerContain(final AspectList aspectList) {
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.doesContainerContainAmount(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int amt) {
        return aspect == this.getAspect() && this.amount >= amt;
    }
    
    public AspectList getAspects() {
        final AspectList list = new AspectList();
        if (this.amount > 0) {
            list.add(this.getAspect(), this.amount);
        }
        return list;
    }
    
    public void setAspects(final AspectList aspects) {
        if (aspects != null && aspects.size() > 0) {
            this.amount = aspects.getAmount(this.getAspect());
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
        if (aspect == this.getAspect() && this.amount >= amt) {
            this.amount -= amt;
            this.syncTile(false);
            this.func_70296_d();
            return true;
        }
        return false;
    }
}
