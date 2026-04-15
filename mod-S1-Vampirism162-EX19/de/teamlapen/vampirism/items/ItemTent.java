// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import de.teamlapen.vampirism.tileentity.TileTent;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockTent;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemTent extends VampirismItem
{
    private static final String name = "item_tent";
    
    public static boolean placeAt(final World world, final BlockPos pos, final EnumFacing dir, final boolean force, final boolean spawner) {
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final int x2 = x + ((dir == EnumFacing.SOUTH) ? 1 : ((dir == EnumFacing.NORTH) ? -1 : 0));
        final int z2 = z + ((dir == EnumFacing.WEST) ? 1 : ((dir == EnumFacing.EAST) ? -1 : 0));
        final int x3 = x + ((dir == EnumFacing.WEST) ? -1 : ((dir == EnumFacing.NORTH) ? -1 : 1));
        final int z3 = z + ((dir == EnumFacing.SOUTH || dir == EnumFacing.WEST) ? 1 : -1);
        final int x4 = x + ((dir == EnumFacing.WEST) ? -1 : ((dir == EnumFacing.EAST) ? 1 : 0));
        final int z4 = z + ((dir == EnumFacing.SOUTH) ? 1 : ((dir == EnumFacing.NORTH) ? -1 : 0));
        final Block tent = ModBlocks.tent;
        final Block main = ModBlocks.tent_main;
        if (force || (canPlaceAt(tent, world, x, y, z) && canPlaceAt(tent, world, x2, y, z2) && canPlaceAt(tent, world, x3, y, z3) && canPlaceAt(tent, world, x4, y, z4))) {
            final boolean flag = world.func_180501_a(pos, main.func_176223_P().func_177226_a((IProperty)BlockTent.FACING, (Comparable)dir.func_176734_d()), 3);
            if (flag) {
                world.func_180501_a(new BlockPos(x2, y, z2), tent.func_176223_P().func_177226_a((IProperty)BlockTent.FACING, (Comparable)dir).func_177226_a((IProperty)BlockTent.POSITION, (Comparable)1), 3);
                world.func_180501_a(new BlockPos(x3, y, z3), tent.func_176223_P().func_177226_a((IProperty)BlockTent.FACING, (Comparable)dir).func_177226_a((IProperty)BlockTent.POSITION, (Comparable)2), 3);
                world.func_180501_a(new BlockPos(x4, y, z4), tent.func_176223_P().func_177226_a((IProperty)BlockTent.FACING, (Comparable)dir.func_176734_d()).func_177226_a((IProperty)BlockTent.POSITION, (Comparable)3), 3);
                if (spawner) {
                    final TileEntity tile = world.func_175625_s(pos);
                    if (tile instanceof TileTent) {
                        ((TileTent)tile).setSpawn(true);
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    private static boolean canPlaceAt(final Block block, final World world, final int x, final int y, final int z) {
        return block.func_176196_c(world, new BlockPos(x, y, z));
    }
    
    public ItemTent() {
        super("item_tent");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        if (stack.func_77942_o() && stack.func_77978_p().func_74767_n("spawner")) {
            tooltip.add(UtilLib.translate("tile.vampirism.tent.spawner"));
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        super.func_150895_a(tab, (NonNullList)items);
        if (this.func_194125_a(tab)) {
            final ItemStack spawner = new ItemStack((Item)this);
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74757_a("spawner", true);
            spawner.func_77982_d(nbt);
            items.add((Object)spawner);
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (facing != EnumFacing.UP) {
            return EnumActionResult.PASS;
        }
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final EnumFacing dir = EnumFacing.func_176733_a((double)player.field_70177_z);
        final boolean flag = placeAt(world, pos.func_177984_a(), dir, false, false);
        if (flag) {
            final TileEntity tile = world.func_175625_s(pos.func_177984_a());
            if (tile instanceof TileTent && stack.func_77942_o() && stack.func_77978_p().func_74767_n("spawner")) {
                ((TileTent)tile).setSpawn(true);
            }
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
        }
        return flag ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
    }
}
