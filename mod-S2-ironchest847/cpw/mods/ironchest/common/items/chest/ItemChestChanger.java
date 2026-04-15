// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.items.chest;

import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import cpw.mods.ironchest.common.blocks.chest.BlockIronChest;
import net.minecraft.block.properties.IProperty;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import cpw.mods.ironchest.common.core.IronChestBlocks;
import net.minecraft.block.BlockChest;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import cpw.mods.ironchest.common.core.IronChestCreativeTabs;
import java.util.Locale;
import cpw.mods.ironchest.common.items.ChestChangerType;
import cpw.mods.ironchest.common.util.ItemTooltip;

public class ItemChestChanger extends ItemTooltip
{
    public final ChestChangerType type;
    
    public ItemChestChanger(final ChestChangerType type) {
        this.type = type;
        this.func_77625_d(1);
        this.func_77655_b("ironchest.chest." + type.name().toLowerCase(Locale.US));
        this.func_77637_a(IronChestCreativeTabs.tabIronChests);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack itemstack = playerIn.func_184586_b(hand);
        if (worldIn.field_72995_K) {
            return EnumActionResult.PASS;
        }
        if (this.type.canUpgrade(IronChestType.WOOD)) {
            if (!(worldIn.func_180495_p(pos).func_177230_c() instanceof BlockChest)) {
                return EnumActionResult.PASS;
            }
        }
        else if (worldIn.func_180495_p(pos) != IronChestBlocks.ironChestBlock.func_176203_a(IronChestType.valueOf(this.type.source.func_176610_l().toUpperCase()).ordinal())) {
            return EnumActionResult.PASS;
        }
        final TileEntity te = worldIn.func_175625_s(pos);
        TileEntityIronChest newchest = new TileEntityIronChest();
        NonNullList<ItemStack> chestContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
        EnumFacing chestFacing = EnumFacing.DOWN;
        boolean hasCustomName = false;
        String customName = "";
        if (te != null) {
            if (te instanceof TileEntityIronChest) {
                chestContents = ((TileEntityIronChest)te).func_190576_q();
                chestFacing = ((TileEntityIronChest)te).getFacing();
                if (((TileEntityIronChest)te).func_145818_k_()) {
                    hasCustomName = true;
                    customName = ((TileEntityIronChest)te).func_70005_c_();
                }
                newchest = this.type.target.makeEntity();
                if (newchest == null) {
                    return EnumActionResult.PASS;
                }
            }
            else if (te instanceof TileEntityChest) {
                final IBlockState chestState = worldIn.func_180495_p(pos);
                chestFacing = (EnumFacing)chestState.func_177229_b((IProperty)BlockChest.field_176459_a);
                final TileEntityChest chest = (TileEntityChest)te;
                if (chest.field_145987_o > 0) {
                    return EnumActionResult.PASS;
                }
                if (!this.type.canUpgrade(IronChestType.WOOD)) {
                    return EnumActionResult.PASS;
                }
                if (chest.func_145818_k_()) {
                    hasCustomName = true;
                    customName = chest.func_70005_c_();
                }
                chestContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(chest.func_70302_i_(), (Object)ItemStack.field_190927_a);
                for (int i = 0; i < chestContents.size(); ++i) {
                    chestContents.set(i, (Object)chest.func_70301_a(i));
                }
                newchest = this.type.target.makeEntity();
            }
        }
        te.func_145836_u();
        if (te instanceof TileEntityChest) {
            ((TileEntityChest)te).func_145979_i();
        }
        worldIn.func_175713_t(pos);
        worldIn.func_175698_g(pos);
        final IBlockState iblockstate = IronChestBlocks.ironChestBlock.func_176223_P().func_177226_a((IProperty)BlockIronChest.VARIANT_PROP, (Comparable)this.type.target);
        worldIn.func_175690_a(pos, (TileEntity)newchest);
        worldIn.func_180501_a(pos, iblockstate, 3);
        worldIn.func_184138_a(pos, iblockstate, iblockstate, 3);
        final TileEntity te2 = worldIn.func_175625_s(pos);
        if (te2 instanceof TileEntityIronChest) {
            ((TileEntityIronChest)te2).setContents(chestContents);
            ((TileEntityIronChest)te2).setFacing(chestFacing);
            if (hasCustomName) {
                ((TileEntityIronChest)te2).func_190575_a(customName);
            }
        }
        if (!playerIn.field_71075_bZ.field_75098_d) {
            itemstack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }
}
