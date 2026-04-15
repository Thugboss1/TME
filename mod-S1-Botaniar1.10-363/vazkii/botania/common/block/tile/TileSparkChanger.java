// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import vazkii.botania.api.internal.VanillaPacketDispatcher;
import javax.annotation.Nonnull;
import java.util.Collection;
import vazkii.botania.api.mana.spark.ISparkEntity;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.spark.SparkUpgradeType;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import java.util.ArrayList;

public class TileSparkChanger extends TileSimpleInventory
{
    public void doSwap() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final ItemStack changeStack = this.itemHandler.getStackInSlot(0);
        final List<ISparkAttachable> attachables = new ArrayList<ISparkAttachable>();
        for (final EnumFacing dir : EnumFacing.field_176754_o) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(dir));
            if (tile != null && tile instanceof ISparkAttachable) {
                final ISparkAttachable attach = (ISparkAttachable)tile;
                final ISparkEntity spark = attach.getAttachedSpark();
                if (spark != null) {
                    final SparkUpgradeType upg = spark.getUpgrade();
                    final SparkUpgradeType newUpg = changeStack.func_190926_b() ? SparkUpgradeType.NONE : SparkUpgradeType.values()[changeStack.func_77952_i() + 1];
                    if (upg != newUpg) {
                        attachables.add(attach);
                    }
                }
            }
        }
        if (attachables.size() > 0) {
            final ISparkAttachable attach2 = attachables.get(this.field_145850_b.field_73012_v.nextInt(attachables.size()));
            final ISparkEntity spark2 = attach2.getAttachedSpark();
            final SparkUpgradeType upg2 = spark2.getUpgrade();
            final ItemStack sparkStack = (upg2 == SparkUpgradeType.NONE) ? ItemStack.field_190927_a : new ItemStack(ModItems.sparkUpgrade, 1, upg2.ordinal() - 1);
            final SparkUpgradeType newUpg2 = changeStack.func_190926_b() ? SparkUpgradeType.NONE : SparkUpgradeType.values()[changeStack.func_77952_i() + 1];
            spark2.setUpgrade(newUpg2);
            final Collection transfers = spark2.getTransfers();
            if (transfers != null) {
                transfers.clear();
            }
            this.itemHandler.setStackInSlot(0, sparkStack);
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
            this.func_70296_d();
        }
    }
    
    @Override
    public int getSizeInventory() {
        return 1;
    }
    
    @Override
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, true) {
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                return 1;
            }
            
            @Nonnull
            @Override
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.sparkUpgrade) {
                    return super.insertItem(slot, stack, simulate);
                }
                return stack;
            }
        };
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
    }
}
