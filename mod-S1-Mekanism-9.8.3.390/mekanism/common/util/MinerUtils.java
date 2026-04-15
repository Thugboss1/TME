// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.util.Arrays;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import java.util.ArrayList;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.init.Blocks;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityShulkerBox;
import net.minecraft.item.Item;
import net.minecraft.block.BlockShulkerBox;
import java.util.Collections;
import net.minecraft.world.WorldServer;
import mekanism.common.Mekanism;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import mekanism.api.Coord4D;
import net.minecraft.world.World;
import java.lang.reflect.Method;
import net.minecraft.block.Block;
import java.util.List;

public final class MinerUtils
{
    public static final List<Block> specialSilkIDs;
    private static Method getSilkTouchDrop;
    
    public static List<ItemStack> getDrops(final World world, final Coord4D coord, final boolean silk, final BlockPos minerPosition) {
        final IBlockState state = coord.getBlockState((IBlockAccess)world);
        final Block block = state.func_177230_c();
        final EntityPlayer fakePlayer = Mekanism.proxy.getDummyPlayer((WorldServer)world, minerPosition).get();
        if (block.isAir(state, (IBlockAccess)world, coord.getPos())) {
            return Collections.emptyList();
        }
        if (block instanceof BlockShulkerBox) {
            final ItemStack shulkerBoxItem = new ItemStack(Item.func_150898_a(block));
            final TileEntity tileentity = world.func_175625_s(coord.getPos());
            if (tileentity instanceof TileEntityShulkerBox) {
                final TileEntityShulkerBox tileentityshulkerbox = (TileEntityShulkerBox)tileentity;
                if (!tileentityshulkerbox.func_190590_r() && tileentityshulkerbox.func_190582_F()) {
                    final NBTTagCompound itemTag = new NBTTagCompound();
                    final NBTTagCompound nbtBlockEntity = new NBTTagCompound();
                    itemTag.func_74782_a("BlockEntityTag", (NBTBase)((TileEntityShulkerBox)tileentity).func_190580_f(nbtBlockEntity));
                    shulkerBoxItem.func_77982_d(itemTag);
                    if (tileentityshulkerbox.func_145818_k_()) {
                        shulkerBoxItem.func_151001_c(tileentityshulkerbox.func_70005_c_());
                    }
                }
            }
            return Collections.singletonList(shulkerBoxItem);
        }
        if (!silk || (!block.canSilkHarvest(world, coord.getPos(), state, fakePlayer) && !MinerUtils.specialSilkIDs.contains(block))) {
            final List<ItemStack> blockDrops = block.getDrops((IBlockAccess)world, coord.getPos(), state, 0);
            if (blockDrops.size() > 0) {
                ForgeEventFactory.fireBlockHarvesting((List)blockDrops, world, coord.getPos(), state, 0, 1.0f, false, fakePlayer);
            }
            else if (block == Blocks.field_185766_cS) {
                blockDrops.add(new ItemStack(Blocks.field_185766_cS));
            }
            return blockDrops;
        }
        Object it = null;
        if (MinerUtils.getSilkTouchDrop != null) {
            try {
                it = MinerUtils.getSilkTouchDrop.invoke(block, state);
            }
            catch (final InvocationTargetException | IllegalAccessException e) {
                Mekanism.logger.error("Block.getSilkTouchDrop errored", (Throwable)e);
            }
        }
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        if (it instanceof ItemStack && !((ItemStack)it).func_190926_b()) {
            ret.add((ItemStack)it);
        }
        else {
            final Item item = Item.func_150898_a(block);
            if (item != Items.field_190931_a) {
                ret.add(new ItemStack(item, 1, item.func_77614_k() ? block.func_176201_c(state) : 0));
            }
        }
        if (ret.size() > 0) {
            ForgeEventFactory.fireBlockHarvesting((List)ret, world, coord.getPos(), state, 0, 1.0f, true, fakePlayer);
            return ret;
        }
        return Collections.emptyList();
    }
    
    static {
        specialSilkIDs = Arrays.asList(Blocks.field_150432_aD, Blocks.field_185766_cS);
        MinerUtils.getSilkTouchDrop = null;
        try {
            MinerUtils.getSilkTouchDrop = ReflectionHelper.findMethod((Class)Block.class, "getSilkTouchDrop", "func_180643_i", new Class[] { IBlockState.class });
        }
        catch (final ReflectionHelper.UnableToFindMethodException e) {
            Mekanism.logger.error("Unable to find method Block.getSilkTouchDrop");
        }
    }
}
