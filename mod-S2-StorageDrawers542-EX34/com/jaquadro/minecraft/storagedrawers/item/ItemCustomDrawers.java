// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.google.common.base.Function;

public class ItemCustomDrawers extends ItemDrawers
{
    private Function nameFunction;
    
    public ItemCustomDrawers(final Block block) {
        this(block, (Function)new Function() {
            @Nullable
            public Object apply(final Object input) {
                final ItemStack stack = (ItemStack)input;
                return EnumBasicDrawer.byMetadata(stack.func_77960_j()).getUnlocalizedName();
            }
        });
    }
    
    protected ItemCustomDrawers(final Block block, final Function function) {
        super(block);
        this.func_77627_a(true);
        this.nameFunction = function;
    }
    
    public String func_77667_c(@Nonnull final ItemStack stack) {
        return super.func_77658_a() + "." + this.nameFunction.apply((Object)stack);
    }
    
    @Override
    public boolean placeBlockAt(@Nonnull final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState)) {
            return false;
        }
        final TileEntityDrawers tile = (TileEntityDrawers)world.func_175625_s(pos);
        if (tile != null && stack.func_77942_o() && !stack.func_77978_p().func_74764_b("tile")) {
            if (stack.func_77978_p().func_74764_b("MatS")) {
                tile.material().setSide(new ItemStack(stack.func_77978_p().func_74775_l("MatS")));
            }
            if (stack.func_77978_p().func_74764_b("MatT")) {
                tile.material().setTrim(new ItemStack(stack.func_77978_p().func_74775_l("MatT")));
            }
            if (stack.func_77978_p().func_74764_b("MatF")) {
                tile.material().setFront(new ItemStack(stack.func_77978_p().func_74775_l("MatF")));
            }
        }
        return true;
    }
    
    @Nonnull
    public static ItemStack makeItemStack(final IBlockState blockState, final int count, @Nonnull final ItemStack matSide, @Nonnull final ItemStack matTrim, @Nonnull final ItemStack matFront) {
        final Block block = blockState.func_177230_c();
        final Item item = Item.func_150898_a(block);
        if (!(item instanceof ItemCustomDrawers)) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        if (!matSide.func_190926_b()) {
            tag.func_74782_a("MatS", (NBTBase)getMaterialTag(matSide));
        }
        if (!matTrim.func_190926_b()) {
            tag.func_74782_a("MatT", (NBTBase)getMaterialTag(matTrim));
        }
        if (!matFront.func_190926_b()) {
            tag.func_74782_a("MatF", (NBTBase)getMaterialTag(matFront));
        }
        final ItemStack stack = new ItemStack(item, count, block.func_176201_c(blockState));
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
