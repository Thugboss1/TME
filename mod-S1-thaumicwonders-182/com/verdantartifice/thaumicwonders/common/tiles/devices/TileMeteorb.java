// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.block.properties.IProperty;
import thaumcraft.common.blocks.IBlockFacingHorizontal;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ITickable;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.aspects.IAspectContainer;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileMeteorb extends TileTW implements IAspectContainer, IEssentiaTransport, ITickable
{
    private static final int CAPACITY = 50;
    public static final int MIN_FUEL = 50;
    protected int airEssentia;
    protected int waterEssentia;
    protected int energyEssentia;
    protected int tickCounter;
    
    public TileMeteorb() {
        this.airEssentia = 0;
        this.waterEssentia = 0;
        this.energyEssentia = 0;
        this.tickCounter = 0;
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.airEssentia = compound.func_74765_d("airEssentia");
        this.waterEssentia = compound.func_74765_d("waterEssentia");
        this.energyEssentia = compound.func_74765_d("energyEssentia");
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        compound.func_74777_a("airEssentia", (short)this.airEssentia);
        compound.func_74777_a("waterEssentia", (short)this.waterEssentia);
        compound.func_74777_a("energyEssentia", (short)this.energyEssentia);
        return compound;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && ++this.tickCounter % 5 == 0) {
            this.fill();
        }
    }
    
    protected void fill() {
        for (final EnumFacing face : EnumFacing.field_176754_o) {
            if (this.canInputFrom(face)) {
                if (this.getEssentiaAmount(face) < 50) {
                    final TileEntity te = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, face);
                    if (te != null && te instanceof IEssentiaTransport) {
                        final IEssentiaTransport otherTile = (IEssentiaTransport)te;
                        if (otherTile.canOutputTo(face.func_176734_d())) {
                            if (otherTile.getEssentiaType(face.func_176734_d()) == this.getEssentiaType(face) && otherTile.getEssentiaAmount(face.func_176734_d()) > 0 && this.getSuctionAmount(face) > otherTile.getSuctionAmount(face.func_176734_d()) && this.getSuctionAmount(face) >= otherTile.getMinimumSuction()) {
                                final int taken = otherTile.takeEssentia(this.getEssentiaType(face), 1, face.func_176734_d());
                                final int leftover = this.addToContainer(this.getEssentiaType(face), taken);
                                if (leftover > 0) {
                                    ThaumicWonders.LOGGER.info("Meteorb spilling {} essentia on fill", (Object)leftover);
                                    AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, (float)leftover, true);
                                }
                                this.syncTile(false);
                                this.func_70296_d();
                            }
                        }
                    }
                }
            }
        }
    }
    
    public EnumFacing getRelativeFacing(final EnumFacing absFace) {
        if (this.func_145838_q() instanceof IBlockFacingHorizontal && absFace != EnumFacing.UP && absFace != EnumFacing.DOWN) {
            EnumFacing blockFacing = (EnumFacing)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IBlockFacingHorizontal.FACING);
            int rotations = 0;
            EnumFacing relativeFacing = absFace;
            while (blockFacing != EnumFacing.NORTH) {
                blockFacing = blockFacing.func_176746_e();
                ++rotations;
            }
            for (int index = 0; index < rotations; ++index) {
                relativeFacing = relativeFacing.func_176746_e();
            }
            return relativeFacing;
        }
        return absFace;
    }
    
    public int addEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        if (this.canInputFrom(face) && aspect == this.getEssentiaType(face)) {
            return amt - this.addToContainer(aspect, amt);
        }
        return 0;
    }
    
    public boolean canInputFrom(final EnumFacing face) {
        final EnumFacing relFace = this.getRelativeFacing(face);
        return relFace == EnumFacing.WEST || relFace == EnumFacing.EAST || relFace == EnumFacing.SOUTH;
    }
    
    public boolean canOutputTo(final EnumFacing face) {
        return false;
    }
    
    public int getEssentiaAmount(final EnumFacing face) {
        final EnumFacing relFace = this.getRelativeFacing(face);
        if (relFace == EnumFacing.WEST) {
            return this.airEssentia;
        }
        if (relFace == EnumFacing.EAST) {
            return this.waterEssentia;
        }
        if (relFace == EnumFacing.SOUTH) {
            return this.energyEssentia;
        }
        return 0;
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        final EnumFacing relFace = this.getRelativeFacing(face);
        if (relFace == EnumFacing.WEST) {
            return Aspect.AIR;
        }
        if (relFace == EnumFacing.EAST) {
            return Aspect.WATER;
        }
        if (relFace == EnumFacing.SOUTH) {
            return Aspect.ENERGY;
        }
        return null;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        return (this.getEssentiaAmount(face) >= 50) ? 0 : 128;
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        return this.getEssentiaType(face);
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return this.canInputFrom(face);
    }
    
    public void setSuction(final Aspect aspect, final int amt) {
    }
    
    public int takeEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        return 0;
    }
    
    public int addToContainer(final Aspect aspect, final int toAdd) {
        int retVal = 0;
        if (toAdd == 0) {
            return 0;
        }
        if (this.airEssentia < 50 && aspect == Aspect.AIR) {
            final int added = Math.min(toAdd, 50 - this.airEssentia);
            this.airEssentia += added;
            retVal = toAdd - added;
        }
        else if (this.waterEssentia < 50 && aspect == Aspect.WATER) {
            final int added = Math.min(toAdd, 50 - this.waterEssentia);
            this.waterEssentia += added;
            retVal = toAdd - added;
        }
        else if (this.energyEssentia < 50 && aspect == Aspect.ENERGY) {
            final int added = Math.min(toAdd, 50 - this.energyEssentia);
            this.energyEssentia += added;
            retVal = toAdd - added;
        }
        else {
            retVal = toAdd;
        }
        this.syncTile(false);
        this.func_70296_d();
        return retVal;
    }
    
    public int containerContains(final Aspect aspect) {
        if (aspect == Aspect.AIR) {
            return this.airEssentia;
        }
        if (aspect == Aspect.WATER) {
            return this.waterEssentia;
        }
        if (aspect == Aspect.ENERGY) {
            return this.energyEssentia;
        }
        return 0;
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        return aspect == Aspect.AIR || aspect == Aspect.WATER || aspect == Aspect.ENERGY;
    }
    
    public boolean doesContainerContain(final AspectList aspectList) {
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.doesContainerContainAmount(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int amt) {
        return (aspect == Aspect.AIR && this.airEssentia >= amt) || (aspect == Aspect.WATER && this.waterEssentia >= amt) || (aspect == Aspect.ENERGY && this.energyEssentia >= amt);
    }
    
    public AspectList getAspects() {
        final AspectList list = new AspectList();
        if (this.airEssentia > 0) {
            list.add(Aspect.AIR, this.airEssentia);
        }
        if (this.waterEssentia > 0) {
            list.add(Aspect.WATER, this.waterEssentia);
        }
        if (this.energyEssentia > 0) {
            list.add(Aspect.ENERGY, this.energyEssentia);
        }
        return list;
    }
    
    public void setAspects(final AspectList aspects) {
        if (aspects != null && aspects.size() > 0) {
            this.airEssentia = aspects.getAmount(Aspect.AIR);
            this.waterEssentia = aspects.getAmount(Aspect.WATER);
            this.energyEssentia = aspects.getAmount(Aspect.ENERGY);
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
        if (aspect == Aspect.AIR && this.airEssentia >= amt) {
            this.airEssentia -= amt;
        }
        else if (aspect == Aspect.WATER && this.waterEssentia >= amt) {
            this.waterEssentia -= amt;
        }
        else {
            if (aspect != Aspect.ENERGY || this.energyEssentia < amt) {
                return false;
            }
            this.energyEssentia -= amt;
        }
        this.syncTile(false);
        this.func_70296_d();
        return true;
    }
}
