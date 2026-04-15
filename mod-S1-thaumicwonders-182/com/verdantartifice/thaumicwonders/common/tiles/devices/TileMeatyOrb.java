// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.ArrayList;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.block.properties.IProperty;
import thaumcraft.common.blocks.IBlockFacingHorizontal;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import thaumcraft.common.lib.utils.RandomItemChooser;
import net.minecraft.util.ITickable;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.aspects.IAspectContainer;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileMeatyOrb extends TileTW implements IAspectContainer, IEssentiaTransport, ITickable
{
    private static final RandomItemChooser RIC;
    private static final int DURATION_TICKS = 300;
    private static final int CAPACITY = 250;
    public static final int MIN_FUEL = 250;
    protected static List<RandomItemChooser.Item> meats;
    protected int lifeEssentia;
    protected int waterEssentia;
    protected int eldritchEssentia;
    protected int tickCounter;
    protected int activeCounter;
    
    public TileMeatyOrb() {
        this.lifeEssentia = 0;
        this.waterEssentia = 0;
        this.eldritchEssentia = 0;
        this.tickCounter = 0;
        this.activeCounter = 0;
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.lifeEssentia = compound.func_74765_d("lifeEssentia");
        this.waterEssentia = compound.func_74765_d("waterEssentia");
        this.eldritchEssentia = compound.func_74765_d("eldritchEssentia");
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        compound.func_74777_a("lifeEssentia", (short)this.lifeEssentia);
        compound.func_74777_a("waterEssentia", (short)this.waterEssentia);
        compound.func_74777_a("eldritchEssentia", (short)this.eldritchEssentia);
        return compound;
    }
    
    public void setActive(final boolean active) {
        this.activeCounter = (active ? 300 : 0);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && ++this.tickCounter % 5 == 0) {
            this.fill();
        }
        if (!this.field_145850_b.field_72995_K && this.activeCounter > 0) {
            final MeatEntry entry = (MeatEntry)TileMeatyOrb.RIC.chooseOnWeight((List)TileMeatyOrb.meats);
            if (entry != null) {
                final double x = this.field_174879_c.func_177958_n() + 0.5 + 32.0 * (this.field_145850_b.field_73012_v.nextDouble() - this.field_145850_b.field_73012_v.nextDouble());
                final double z = this.field_174879_c.func_177952_p() + 0.5 + 32.0 * (this.field_145850_b.field_73012_v.nextDouble() - this.field_145850_b.field_73012_v.nextDouble());
                this.field_145850_b.func_72838_d((Entity)new EntityItem(this.field_145850_b, x, (double)this.field_145850_b.func_72940_L(), z, entry.itemStack.func_77946_l()));
            }
            --this.activeCounter;
        }
    }
    
    protected void fill() {
        for (final EnumFacing face : EnumFacing.field_176754_o) {
            if (this.canInputFrom(face)) {
                if (this.getEssentiaAmount(face) < 250) {
                    final TileEntity te = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, face);
                    if (te != null && te instanceof IEssentiaTransport) {
                        final IEssentiaTransport otherTile = (IEssentiaTransport)te;
                        if (otherTile.canOutputTo(face.func_176734_d())) {
                            if (otherTile.getEssentiaType(face.func_176734_d()) == this.getEssentiaType(face) && otherTile.getEssentiaAmount(face.func_176734_d()) > 0 && this.getSuctionAmount(face) > otherTile.getSuctionAmount(face.func_176734_d()) && this.getSuctionAmount(face) >= otherTile.getMinimumSuction()) {
                                final int taken = otherTile.takeEssentia(this.getEssentiaType(face), 1, face.func_176734_d());
                                final int leftover = this.addToContainer(this.getEssentiaType(face), taken);
                                if (leftover > 0) {
                                    ThaumicWonders.LOGGER.info("Meaty Orb spilling {} essentia on fill", (Object)leftover);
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
            return this.lifeEssentia;
        }
        if (relFace == EnumFacing.EAST) {
            return this.waterEssentia;
        }
        if (relFace == EnumFacing.SOUTH) {
            return this.eldritchEssentia;
        }
        return 0;
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        final EnumFacing relFace = this.getRelativeFacing(face);
        if (relFace == EnumFacing.WEST) {
            return Aspect.LIFE;
        }
        if (relFace == EnumFacing.EAST) {
            return Aspect.WATER;
        }
        if (relFace == EnumFacing.SOUTH) {
            return Aspect.ELDRITCH;
        }
        return null;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        return (this.getEssentiaAmount(face) >= 250) ? 0 : 128;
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
        if (this.lifeEssentia < 250 && aspect == Aspect.LIFE) {
            final int added = Math.min(toAdd, 250 - this.lifeEssentia);
            this.lifeEssentia += added;
            retVal = toAdd - added;
        }
        else if (this.waterEssentia < 250 && aspect == Aspect.WATER) {
            final int added = Math.min(toAdd, 250 - this.waterEssentia);
            this.waterEssentia += added;
            retVal = toAdd - added;
        }
        else if (this.eldritchEssentia < 250 && aspect == Aspect.ELDRITCH) {
            final int added = Math.min(toAdd, 250 - this.eldritchEssentia);
            this.eldritchEssentia += added;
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
        if (aspect == Aspect.LIFE) {
            return this.lifeEssentia;
        }
        if (aspect == Aspect.WATER) {
            return this.waterEssentia;
        }
        if (aspect == Aspect.ELDRITCH) {
            return this.eldritchEssentia;
        }
        return 0;
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        return aspect == Aspect.LIFE || aspect == Aspect.WATER || aspect == Aspect.ELDRITCH;
    }
    
    public boolean doesContainerContain(final AspectList aspectList) {
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.doesContainerContainAmount(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int amt) {
        return (aspect == Aspect.LIFE && this.lifeEssentia >= amt) || (aspect == Aspect.WATER && this.waterEssentia >= amt) || (aspect == Aspect.ELDRITCH && this.eldritchEssentia >= amt);
    }
    
    public AspectList getAspects() {
        final AspectList list = new AspectList();
        if (this.lifeEssentia > 0) {
            list.add(Aspect.LIFE, this.lifeEssentia);
        }
        if (this.waterEssentia > 0) {
            list.add(Aspect.WATER, this.waterEssentia);
        }
        if (this.eldritchEssentia > 0) {
            list.add(Aspect.ELDRITCH, this.eldritchEssentia);
        }
        return list;
    }
    
    public void setAspects(final AspectList aspects) {
        if (aspects != null && aspects.size() > 0) {
            this.lifeEssentia = aspects.getAmount(Aspect.LIFE);
            this.waterEssentia = aspects.getAmount(Aspect.WATER);
            this.eldritchEssentia = aspects.getAmount(Aspect.ELDRITCH);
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
        if (aspect == Aspect.LIFE && this.lifeEssentia >= amt) {
            this.lifeEssentia -= amt;
        }
        else if (aspect == Aspect.WATER && this.waterEssentia >= amt) {
            this.waterEssentia -= amt;
        }
        else {
            if (aspect != Aspect.ELDRITCH || this.eldritchEssentia < amt) {
                return false;
            }
            this.eldritchEssentia -= amt;
        }
        this.syncTile(false);
        this.func_70296_d();
        return true;
    }
    
    static {
        RIC = new RandomItemChooser();
        (TileMeatyOrb.meats = new ArrayList<RandomItemChooser.Item>()).add((RandomItemChooser.Item)new MeatEntry(new ItemStack(Items.field_151082_bd, 1, 0), 30));
        TileMeatyOrb.meats.add((RandomItemChooser.Item)new MeatEntry(new ItemStack(Items.field_151147_al, 1, 0), 25));
        TileMeatyOrb.meats.add((RandomItemChooser.Item)new MeatEntry(new ItemStack(Items.field_151076_bf, 1, 0), 20));
        TileMeatyOrb.meats.add((RandomItemChooser.Item)new MeatEntry(new ItemStack(Items.field_179561_bm, 1, 0), 15));
        TileMeatyOrb.meats.add((RandomItemChooser.Item)new MeatEntry(new ItemStack(Items.field_179558_bo, 1, 0), 10));
    }
    
    protected static class MeatEntry implements RandomItemChooser.Item
    {
        public ItemStack itemStack;
        public int weight;
        
        public MeatEntry(final ItemStack itemStack, final int weight) {
            this.itemStack = itemStack;
            this.weight = weight;
        }
        
        public double getWeight() {
            return this.weight;
        }
    }
}
