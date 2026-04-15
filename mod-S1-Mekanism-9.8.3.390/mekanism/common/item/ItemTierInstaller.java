// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import java.util.Locale;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import mekanism.common.base.ITierUpgradeable;
import mekanism.common.tier.BaseTier;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.base.IMetaItem;

public class ItemTierInstaller extends ItemMekanism implements IMetaItem
{
    public ItemTierInstaller() {
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final TileEntity tile = world.func_175625_s(pos);
        final ItemStack stack = player.func_184586_b(hand);
        final BaseTier tier = BaseTier.values()[stack.func_77952_i()];
        if (!(tile instanceof ITierUpgradeable)) {
            return EnumActionResult.PASS;
        }
        if (tile instanceof TileEntityBasicBlock && ((TileEntityBasicBlock)tile).playersUsing.size() > 0) {
            return EnumActionResult.FAIL;
        }
        if (((ITierUpgradeable)tile).upgrade(tier)) {
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @Override
    public String getTexture(final int meta) {
        return BaseTier.values()[meta].getSimpleName() + "TierInstaller";
    }
    
    @Override
    public int getVariants() {
        return BaseTier.values().length - 1;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> itemList) {
        if (this.func_194125_a(tabs)) {
            for (final BaseTier tier : BaseTier.values()) {
                if (tier.isObtainable()) {
                    itemList.add((Object)new ItemStack((Item)this, 1, tier.ordinal()));
                }
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack item) {
        return "item." + BaseTier.values()[item.func_77952_i()].getSimpleName().toLowerCase(Locale.ROOT) + "TierInstaller";
    }
}
