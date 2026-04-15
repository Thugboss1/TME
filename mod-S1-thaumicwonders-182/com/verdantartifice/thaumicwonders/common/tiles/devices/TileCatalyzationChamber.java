// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import thaumcraft.common.tiles.devices.TileBellows;
import thaumcraft.common.lib.utils.InventoryUtils;
import thaumcraft.common.lib.utils.BlockStateUtils;
import thaumcraft.api.ThaumcraftInvHelper;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import com.verdantartifice.thaumicwonders.common.items.catalysts.ICatalystStone;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ITickable;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTWInventory;

public class TileCatalyzationChamber extends TileTWInventory implements ITickable
{
    private static final int PLAY_EFFECTS = 4;
    protected int refineTime;
    protected int maxRefineTime;
    protected int speedyTime;
    protected int facingX;
    protected int facingZ;
    protected ItemStack equippedStone;
    
    public TileCatalyzationChamber() {
        super(32);
        this.refineTime = 0;
        this.maxRefineTime = 0;
        this.speedyTime = 0;
        this.facingX = -5;
        this.facingZ = -5;
        this.equippedStone = ItemStack.field_190927_a;
    }
    
    public ItemStack getEquippedStone() {
        return this.equippedStone;
    }
    
    public boolean setEquippedStone(final ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            this.equippedStone = stack;
            return true;
        }
        if (stack.func_77973_b() instanceof ICatalystStone) {
            this.equippedStone = stack;
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.func_174877_v().func_177958_n() - 1.3, this.func_174877_v().func_177956_o() - 1.3, this.func_174877_v().func_177952_p() - 1.3, this.func_174877_v().func_177958_n() + 2.3, this.func_174877_v().func_177956_o() + 2.3, this.func_174877_v().func_177952_p() + 1.3);
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        return (side == EnumFacing.UP) ? super.func_180463_a(side) : new int[0];
    }
    
    @Override
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return false;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.refineTime = compound.func_74765_d("RefineTime");
        this.speedyTime = compound.func_74765_d("SpeedyTime");
        this.equippedStone = new ItemStack(compound.func_74775_l("EquippedStone"));
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        compound.func_74777_a("RefineTime", (short)this.refineTime);
        compound.func_74777_a("SpeedyTime", (short)this.speedyTime);
        compound.func_74782_a("EquippedStone", (NBTBase)this.equippedStone.func_77955_b(new NBTTagCompound()));
        return compound;
    }
    
    public void func_73660_a() {
        if (this.facingX == -5) {
            this.setFacing();
        }
        if (!this.field_145850_b.field_72995_K) {
            boolean refinedFlag = false;
            if (this.refineTime > 0) {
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
                    if (stack != null && !stack.func_190926_b()) {
                        ICatalystStone stone = null;
                        if (this.getEquippedStone() != null && !this.getEquippedStone().func_190926_b() && this.getEquippedStone().func_77973_b() instanceof ICatalystStone) {
                            stone = (ICatalystStone)this.getEquippedStone().func_77973_b();
                        }
                        ItemStack resultStack = (stone != null) ? stone.getRefiningResult(stack) : stack;
                        if (resultStack == null || resultStack.func_190926_b()) {
                            resultStack = stack;
                        }
                        if (this.getEquippedStone().func_96631_a(1, this.field_145850_b.field_73012_v, (EntityPlayerMP)null)) {
                            this.getEquippedStone().func_190918_g(1);
                        }
                        if (this.speedyTime > 0) {
                            --this.speedyTime;
                        }
                        this.ejectItem(resultStack.func_77946_l());
                        this.field_145850_b.func_175641_c(this.func_174877_v(), BlocksTW.CATALYZATION_CHAMBER, 4, 0);
                        if (stone != null && this.field_145850_b.field_73012_v.nextInt(stone.getFluxChance()) == 0) {
                            AuraHelper.polluteAura(this.field_145850_b, this.func_174877_v().func_177972_a(this.getFacing().func_176734_d()), 1.0f, true);
                        }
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
    
    public ItemStack addItemsToInventory(final ItemStack items) {
        if (this.canRefine(items)) {
            return ThaumcraftInvHelper.insertStackAt(this.func_145831_w(), this.func_174877_v(), EnumFacing.UP, items, false);
        }
        this.ejectItem(items);
        return ItemStack.field_190927_a;
    }
    
    private boolean canRefine(final ItemStack stack) {
        ICatalystStone stone = null;
        if (this.getEquippedStone() != null && !this.getEquippedStone().func_190926_b() && this.getEquippedStone().func_77973_b() instanceof ICatalystStone) {
            stone = (ICatalystStone)this.getEquippedStone().func_77973_b();
        }
        if (stone != null) {
            final ItemStack resultStack = stone.getRefiningResult(stack);
            return resultStack != null && !resultStack.func_190926_b();
        }
        return false;
    }
    
    private void ejectItem(final ItemStack itemStack) {
        if (!itemStack.func_190926_b()) {
            final EnumFacing facing = BlockStateUtils.getFacing(this.func_145832_p()).func_176734_d();
            InventoryUtils.ejectStackAt(this.func_145831_w(), this.func_174877_v(), facing, itemStack);
        }
    }
    
    private int calcRefineTime() {
        final int count = this.getBellows();
        final int bonus = (count > 0) ? ((20 - (count - 1)) * count) : 0;
        return Math.max(10, ((this.speedyTime > 0) ? 80 : 140) - bonus);
    }
    
    private int getBellows() {
        int count = 0;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            if (dir != EnumFacing.UP) {
                final BlockPos tilePos = this.field_174879_c.func_177967_a(dir, 2);
                final TileEntity tile = this.field_145850_b.func_175625_s(tilePos);
                if (tile != null && tile instanceof TileBellows && BlockStateUtils.getFacing(this.field_145850_b.func_180495_p(tilePos)) == dir.func_176734_d() && this.field_145850_b.func_175687_A(tilePos) == 0) {
                    ++count;
                }
            }
        }
        return Math.min(4, count);
    }
    
    private void setFacing() {
        final EnumFacing face = this.getFacing().func_176734_d();
        this.facingX = face.func_82601_c();
        this.facingZ = face.func_82599_e();
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 4) {
            if (this.field_145850_b.field_72995_K) {
                ICatalystStone stone = null;
                if (this.getEquippedStone() != null && !this.getEquippedStone().func_190926_b() && this.getEquippedStone().func_77973_b() instanceof ICatalystStone) {
                    stone = (ICatalystStone)this.getEquippedStone().func_77973_b();
                }
                if (stone != null) {
                    for (int i = 0; i < 5; ++i) {
                        final BlockPos targetPos = this.func_174877_v().func_177967_a(this.getFacing().func_176734_d(), 2);
                        FXDispatcher.INSTANCE.visSparkle(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p(), targetPos.func_177958_n(), targetPos.func_177956_o(), targetPos.func_177952_p(), stone.getSparkleColor());
                    }
                }
            }
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), SoundEvents.field_187662_cZ, SoundCategory.BLOCKS, 0.8f, 0.9f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f);
            return true;
        }
        return super.func_145842_c(id, type);
    }
}
