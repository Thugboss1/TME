// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.items.shulker;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import cpw.mods.ironchest.common.blocks.shulker.BlockIronShulkerBox;
import net.minecraft.block.BlockShulkerBox;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntityShulkerBox;
import cpw.mods.ironchest.common.lib.BlockLists;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import cpw.mods.ironchest.common.core.IronChestCreativeTabs;
import java.util.Locale;
import cpw.mods.ironchest.common.items.ShulkerBoxChangerType;
import cpw.mods.ironchest.common.util.ItemTooltip;

public class ItemShulkerBoxChanger extends ItemTooltip
{
    public final ShulkerBoxChangerType type;
    
    public ItemShulkerBoxChanger(final ShulkerBoxChangerType type) {
        this.type = type;
        this.func_77625_d(1);
        this.func_77655_b("ironchest.shulker_box." + type.name().toLowerCase(Locale.US));
        this.func_77637_a(IronChestCreativeTabs.tabIronChests);
    }
    
    public EnumDyeColor getColorFromTileEntity(final TileEntity te, final World worldIn) {
        if (te != null) {
            if (te instanceof TileEntityIronShulkerBox) {
                final TileEntityIronShulkerBox ironShulkerBox = (TileEntityIronShulkerBox)te;
                final Block ironShulkerBoxBlock = worldIn.func_180495_p(ironShulkerBox.func_174877_v()).func_177230_c();
                for (int i = 0; i < BlockLists.SHULKER_BLOCKS.size(); ++i) {
                    if (BlockLists.SHULKER_BLOCKS.get(i) == ironShulkerBoxBlock) {
                        return BlockLists.VANILLA_SHULKER_COLORS.get(i);
                    }
                }
            }
            else if (te instanceof TileEntityShulkerBox) {
                final TileEntityShulkerBox shulkerBox = (TileEntityShulkerBox)te;
                final Block shulkerBoxBlock = worldIn.func_180495_p(shulkerBox.func_174877_v()).func_177230_c();
                for (int i = 0; i < BlockLists.VANILLA_SHULKER_BLOCKS.size(); ++i) {
                    if (BlockLists.VANILLA_SHULKER_BLOCKS.get(i) == shulkerBoxBlock) {
                        return BlockLists.VANILLA_SHULKER_COLORS.get(i);
                    }
                }
            }
        }
        return EnumDyeColor.PURPLE;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack itemstack = playerIn.func_184586_b(hand);
        if (worldIn.field_72995_K) {
            return EnumActionResult.PASS;
        }
        if (this.type.canUpgrade(IronShulkerBoxType.VANILLA)) {
            if (!(worldIn.func_180495_p(pos).func_177230_c() instanceof BlockShulkerBox)) {
                return EnumActionResult.PASS;
            }
        }
        else {
            if (!(worldIn.func_180495_p(pos).func_177230_c() instanceof BlockIronShulkerBox)) {
                return EnumActionResult.PASS;
            }
            if (worldIn.func_180495_p(pos) != ((BlockIronShulkerBox)worldIn.func_180495_p(pos).func_177230_c()).func_176203_a(IronShulkerBoxType.valueOf(this.type.source.func_176610_l().toUpperCase()).ordinal())) {
                return EnumActionResult.PASS;
            }
        }
        final TileEntity te = worldIn.func_175625_s(pos);
        TileEntityIronShulkerBox newShulkerBox = new TileEntityIronShulkerBox();
        NonNullList<ItemStack> shulkerBoxContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
        EnumFacing shulkerBoxFacing = EnumFacing.UP;
        EnumDyeColor shulkerBoxColor = EnumDyeColor.PURPLE;
        boolean hasCustomName = false;
        String customName = "";
        if (te != null) {
            if (te instanceof TileEntityIronShulkerBox) {
                shulkerBoxContents = ((TileEntityIronShulkerBox)te).func_190576_q();
                shulkerBoxFacing = ((TileEntityIronShulkerBox)te).getFacing();
                shulkerBoxColor = this.getColorFromTileEntity(te, worldIn);
                ((TileEntityIronShulkerBox)te).setHasBeenUpgraded();
                if (((TileEntityIronShulkerBox)te).func_145818_k_()) {
                    hasCustomName = true;
                    customName = ((TileEntityIronShulkerBox)te).func_70005_c_();
                }
                newShulkerBox = this.type.target.makeEntity(shulkerBoxColor);
                if (newShulkerBox == null) {
                    return EnumActionResult.PASS;
                }
            }
            else if (te instanceof TileEntityShulkerBox) {
                final IBlockState shulkerBoxState = worldIn.func_180495_p(pos);
                shulkerBoxFacing = (EnumFacing)shulkerBoxState.func_177229_b((IProperty)BlockShulkerBox.field_190957_a);
                final TileEntityShulkerBox shulkerBox = (TileEntityShulkerBox)te;
                if (!this.type.canUpgrade(IronShulkerBoxType.VANILLA)) {
                    return EnumActionResult.PASS;
                }
                shulkerBoxContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(shulkerBox.func_70302_i_(), (Object)ItemStack.field_190927_a);
                for (int i = 0; i < shulkerBoxContents.size(); ++i) {
                    shulkerBoxContents.set(i, (Object)shulkerBox.func_70301_a(i));
                }
                if (shulkerBox.func_145818_k_()) {
                    hasCustomName = true;
                    customName = shulkerBox.func_70005_c_();
                }
                shulkerBoxColor = this.getColorFromTileEntity(te, worldIn);
                shulkerBox.func_174888_l();
                shulkerBox.func_190579_a(true);
                newShulkerBox = this.type.target.makeEntity(shulkerBoxColor);
            }
        }
        te.func_145836_u();
        worldIn.func_175698_g(pos);
        IBlockState iblockstate = null;
        if (BlockLists.SHULKER_BLOCKS.get(shulkerBoxColor.func_176765_a()) != null) {
            final Block block = BlockLists.SHULKER_BLOCKS.get(shulkerBoxColor.func_176765_a());
            iblockstate = block.func_176223_P().func_177226_a((IProperty)BlockIronShulkerBox.VARIANT_PROP, (Comparable)this.type.target);
            worldIn.func_175690_a(pos, (TileEntity)newShulkerBox);
            worldIn.func_180501_a(pos, iblockstate, 3);
            worldIn.func_184138_a(pos, iblockstate, iblockstate, 3);
            final TileEntity te2 = worldIn.func_175625_s(pos);
            if (te2 instanceof TileEntityIronShulkerBox) {
                ((TileEntityIronShulkerBox)te2).setContents(shulkerBoxContents);
                ((TileEntityIronShulkerBox)te2).setFacing(shulkerBoxFacing);
                if (hasCustomName) {
                    ((TileEntityIronShulkerBox)te2).func_190575_a(customName);
                }
            }
            if (!playerIn.field_71075_bZ.field_75098_d) {
                itemstack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
}
