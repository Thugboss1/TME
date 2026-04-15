// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import thaumcraft.client.fx.FXDispatcher;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.lib.utils.InventoryUtils;
import thaumcraft.common.lib.utils.BlockStateUtils;
import thaumcraft.api.ThaumcraftInvHelper;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.items.ItemsTC;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.ITickable;
import thaumcraft.api.aspects.IAspectContainer;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTWInventory;

public class TilePrimordialAccretionChamber extends TileTWInventory implements IAspectContainer, ITickable
{
    private static final int CAPACITY = 125;
    private static final AspectList REQUIRED_FUEL;
    private static final int PLAY_EFFECTS = 4;
    protected int refineTime;
    protected int maxRefineTime;
    protected int speedyTime;
    protected AspectList essentia;
    
    public TilePrimordialAccretionChamber() {
        super(32);
        this.refineTime = 0;
        this.maxRefineTime = 0;
        this.speedyTime = 0;
        this.essentia = new AspectList();
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.func_174877_v().func_177958_n() - 1.3, this.func_174877_v().func_177956_o() - 1.3, this.func_174877_v().func_177952_p() - 1.3, this.func_174877_v().func_177958_n() + 2.3, this.func_174877_v().func_177956_o() + 2.3, this.func_174877_v().func_177952_p() + 1.3);
    }
    
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.essentia.readFromNBT(compound, "essentia");
    }
    
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        this.essentia.writeToNBT(compound, "essentia");
        return compound;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            boolean refinedFlag = false;
            if (this.refineTime > 0 && this.isEssentiaFull()) {
                --this.refineTime;
                refinedFlag = true;
            }
            if (this.maxRefineTime <= 0) {
                this.maxRefineTime = this.calcRefineTime();
            }
            if (this.refineTime > this.maxRefineTime) {
                this.refineTime = this.maxRefineTime;
            }
            if (this.refineTime <= 0 && refinedFlag) {
                for (int slot = 0; slot < this.func_70302_i_(); ++slot) {
                    final ItemStack stack = this.func_70301_a(slot);
                    if (stack != null && !stack.func_190926_b() && this.isEssentiaFull()) {
                        final ItemStack resultStack = this.getResultStack(stack);
                        if (this.speedyTime > 0) {
                            --this.speedyTime;
                        }
                        this.takeFromContainer(TilePrimordialAccretionChamber.REQUIRED_FUEL);
                        this.ejectItem(resultStack.func_77946_l());
                        this.field_145850_b.func_175641_c(this.func_174877_v(), BlocksTW.PRIMORDIAL_ACCRETION_CHAMBER, 4, 0);
                        this.func_70298_a(slot, resultStack.func_190916_E());
                        break;
                    }
                }
            }
            if (this.speedyTime <= 0) {
                this.speedyTime = (int)AuraHelper.drainVis(this.func_145831_w(), this.func_174877_v(), 20.0f, false);
            }
            if (this.refineTime == 0 && !refinedFlag) {
                for (int slot = 0; slot < this.func_70302_i_(); ++slot) {
                    if (this.canRefine(this.func_70301_a(slot))) {
                        this.maxRefineTime = this.calcRefineTime();
                        this.refineTime = this.maxRefineTime;
                        break;
                    }
                    this.ejectItem(this.func_70301_a(slot).func_77946_l());
                    this.func_70299_a(slot, ItemStack.field_190927_a);
                }
            }
        }
    }
    
    private ItemStack getResultStack(final ItemStack inputStack) {
        if (inputStack.func_77973_b() != ItemsTW.PRIMORDIAL_GRAIN) {
            return inputStack;
        }
        final int chance = this.field_145850_b.field_73012_v.nextInt(10);
        if (chance == 0) {
            return new ItemStack(ItemsTC.primordialPearl, 1, 5);
        }
        if (chance < 3) {
            return new ItemStack(ItemsTC.primordialPearl, 1, 6);
        }
        return new ItemStack(ItemsTC.primordialPearl, 1, 7);
    }
    
    public ItemStack addItemsToInventory(final ItemStack items) {
        if (this.canRefine(items)) {
            return ThaumcraftInvHelper.insertStackAt(this.func_145831_w(), this.func_174877_v(), EnumFacing.UP, items, false);
        }
        this.ejectItem(items);
        return ItemStack.field_190927_a;
    }
    
    private boolean canRefine(final ItemStack items) {
        return items != null && !items.func_190926_b() && items.func_77973_b() == ItemsTW.PRIMORDIAL_GRAIN && this.isEssentiaFull();
    }
    
    private void ejectItem(final ItemStack itemStack) {
        if (!itemStack.func_190926_b()) {
            final EnumFacing facing = BlockStateUtils.getFacing(this.func_145832_p()).func_176734_d();
            InventoryUtils.ejectStackAt(this.func_145831_w(), this.func_174877_v(), facing, itemStack);
        }
    }
    
    private int calcRefineTime() {
        return (this.speedyTime > 0) ? 80 : 140;
    }
    
    public Aspect getCurrentSuction() {
        for (final Aspect aspect : TilePrimordialAccretionChamber.REQUIRED_FUEL.getAspectsSortedByName()) {
            if (!this.doesContainerContainAmount(aspect, 125)) {
                return aspect;
            }
        }
        return null;
    }
    
    public boolean isEssentiaFull() {
        return this.doesContainerContain(TilePrimordialAccretionChamber.REQUIRED_FUEL);
    }
    
    public int addToContainer(final Aspect aspect, final int toAdd) {
        if (toAdd == 0) {
            return 0;
        }
        if (this.essentia.getAmount(aspect) >= 125 || !this.doesContainerAccept(aspect)) {
            this.syncTile(false);
            this.func_70296_d();
            return toAdd;
        }
        final int added = Math.min(toAdd, 125 - this.essentia.getAmount(aspect));
        this.essentia.add(aspect, added);
        this.syncTile(false);
        this.func_70296_d();
        return toAdd - added;
    }
    
    public int containerContains(final Aspect aspect) {
        return this.doesContainerAccept(aspect) ? this.essentia.getAmount(aspect) : 0;
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        return TilePrimordialAccretionChamber.REQUIRED_FUEL.getAmount(aspect) > 0;
    }
    
    public boolean doesContainerContain(final AspectList aspectList) {
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.doesContainerContainAmount(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int amt) {
        return this.essentia.getAmount(aspect) >= amt;
    }
    
    public AspectList getAspects() {
        return this.essentia.copy();
    }
    
    public void setAspects(final AspectList aspects) {
        if (aspects != null) {
            this.essentia = aspects.copy();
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
        if (this.doesContainerContainAmount(aspect, amt)) {
            this.essentia.reduce(aspect, amt);
            this.syncTile(false);
            this.func_70296_d();
            return true;
        }
        return false;
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 4) {
            if (this.field_145850_b.field_72995_K) {
                for (int i = 0; i < 5; ++i) {
                    final BlockPos targetPos = this.func_174877_v().func_177967_a(this.getFacing().func_176734_d(), 2);
                    FXDispatcher.INSTANCE.visSparkle(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p(), targetPos.func_177958_n(), targetPos.func_177956_o(), targetPos.func_177952_p(), Aspect.MAGIC.getColor());
                }
            }
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), SoundEvents.field_187662_cZ, SoundCategory.BLOCKS, 0.8f, 0.9f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f);
            return true;
        }
        return super.func_145842_c(id, type);
    }
    
    static {
        REQUIRED_FUEL = new AspectList().add(Aspect.AIR, 125).add(Aspect.EARTH, 125).add(Aspect.FIRE, 125).add(Aspect.WATER, 125).add(Aspect.ORDER, 125).add(Aspect.ENTROPY, 125);
    }
}
