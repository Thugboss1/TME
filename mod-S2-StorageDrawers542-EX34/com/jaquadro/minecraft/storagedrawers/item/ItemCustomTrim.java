// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityTrim;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemCustomTrim extends ItemBlock
{
    public ItemCustomTrim(final Block block) {
        super(block);
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState)) {
            return false;
        }
        final TileEntityTrim tile = (TileEntityTrim)world.func_175625_s(pos);
        if (tile != null && stack.func_77942_o() && !stack.func_77978_p().func_74764_b("tile")) {
            if (stack.func_77978_p().func_74764_b("MatS")) {
                tile.material().setSide(new ItemStack(stack.func_77978_p().func_74775_l("MatS")));
            }
            if (stack.func_77978_p().func_74764_b("MatT")) {
                tile.material().setTrim(new ItemStack(stack.func_77978_p().func_74775_l("MatT")));
            }
        }
        return true;
    }
    
    @Nonnull
    public static ItemStack makeItemStack(final Block block, final int count, @Nonnull final ItemStack matSide, @Nonnull final ItemStack matTrim) {
        final Item item = Item.func_150898_a(block);
        if (!(item instanceof ItemCustomTrim)) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        if (!matSide.func_190926_b()) {
            tag.func_74782_a("MatS", (NBTBase)getMaterialTag(matSide));
        }
        if (!matTrim.func_190926_b()) {
            tag.func_74782_a("MatT", (NBTBase)getMaterialTag(matTrim));
        }
        final ItemStack stack = new ItemStack(item, count, 0);
        if (!tag.func_82582_d()) {
            stack.func_77982_d(tag);
        }
        return stack;
    }
    
    private static NBTTagCompound getMaterialTag(@Nonnull ItemStack mat) {
        mat = mat.func_77946_l();
        mat.func_190920_e(1);
        final NBTTagCompound itag = new NBTTagCompound();
        mat.func_77955_b(itag);
        return itag;
    }
}
