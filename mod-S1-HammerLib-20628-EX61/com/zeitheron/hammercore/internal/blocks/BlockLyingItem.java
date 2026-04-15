// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks;

import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.event.LyingItemPickedUpEvent;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.internal.init.BlocksHC;
import net.minecraft.world.IBlockAccess;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.api.blocks.INoBlockstate;
import com.zeitheron.hammercore.api.INoItemBlock;
import com.zeitheron.hammercore.tile.TileLyingItem;
import com.zeitheron.hammercore.api.ITileBlock;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

public class BlockLyingItem extends Block implements ITileEntityProvider, ITileBlock<TileLyingItem>, INoItemBlock, INoBlockstate
{
    public static final AxisAlignedBB aabb;
    
    public BlockLyingItem() {
        super(Material.field_151576_e);
        this.func_149663_c("lying_item");
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileLyingItem item = WorldUtil.cast(world.func_175625_s(pos), TileLyingItem.class);
        return (item != null) ? item.lying.get().func_77946_l() : ItemStack.field_190927_a;
    }
    
    public static TileLyingItem place(final World world, final BlockPos pos, final ItemStack stack) {
        if (world.func_175667_e(pos) && world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos)) {
            world.func_175656_a(pos, BlocksHC.LYING_ITEM.func_176223_P());
            TileLyingItem tile = WorldUtil.cast(world.func_175625_s(pos), TileLyingItem.class);
            if (tile == null) {
                world.func_175690_a(pos, (TileEntity)(tile = new TileLyingItem()));
            }
            tile.lying.set(stack.func_77946_l());
            return tile;
        }
        return null;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockLyingItem.aabb;
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (entityIn instanceof EntityPlayer) {
            final TileLyingItem tile = WorldUtil.cast(worldIn.func_175625_s(pos), TileLyingItem.class);
            if (tile != null) {
                try {
                    final LyingItemPickedUpEvent evt = new LyingItemPickedUpEvent((EntityPlayer)entityIn, pos, tile.lying.get().func_77946_l(), tile.placedByPlayer.get() != Boolean.TRUE);
                    if (MinecraftForge.EVENT_BUS.post((Event)evt)) {
                        return;
                    }
                    final EntityItem ei = ((EntityPlayer)entityIn).func_71019_a(evt.drop, true);
                    if (ei != null) {
                        ei.func_174868_q();
                    }
                }
                finally {
                    worldIn.func_175698_g(pos);
                }
            }
        }
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return false;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileLyingItem();
    }
    
    public Class<TileLyingItem> getTileClass() {
        return TileLyingItem.class;
    }
    
    static {
        aabb = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
}
