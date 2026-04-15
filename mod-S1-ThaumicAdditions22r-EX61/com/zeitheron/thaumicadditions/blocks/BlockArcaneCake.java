// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.stats.StatList;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.config.ConfigsTAR;
import java.util.Random;
import com.zeitheron.thaumicadditions.api.EdibleAspect;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import com.zeitheron.thaumicadditions.tiles.TileArcaneCake;
import com.zeitheron.hammercore.api.ITileBlock;
import net.minecraft.block.BlockCake;

public class BlockArcaneCake extends BlockCake implements ITileBlock<TileArcaneCake>
{
    public BlockArcaneCake() {
        this.func_149663_c("cake");
        this.func_149672_a(SoundType.field_185854_g);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockArcaneCake.field_176589_a, (Comparable)0));
        this.func_149675_a(true);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        TileArcaneCake tile = (TileArcaneCake)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileArcaneCake.class);
        if (tile == null) {
            tile = new TileArcaneCake();
            worldIn.func_175690_a(pos, (TileEntity)tile);
        }
        tile.aspects.add(EdibleAspect.getSalt(stack));
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (rand.nextInt(ConfigsTAR.cateRestoreRate) == 0) {
            final int bites = (int)state.func_177229_b((IProperty)BlockArcaneCake.field_176589_a);
            if (bites > 0) {
                final TileArcaneCake cake = (TileArcaneCake)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileArcaneCake.class);
                worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockArcaneCake.field_176589_a, (Comparable)(bites - 1)), 3);
                if (cake != null) {
                    cake.func_145829_t();
                    worldIn.func_175690_a(pos, (TileEntity)cake);
                }
            }
        }
        super.func_180650_b(worldIn, pos, state, rand);
    }
    
    protected boolean func_180682_b(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (player instanceof FakePlayer) {
            return false;
        }
        player.func_71029_a(StatList.field_188076_J);
        player.func_71024_bL().func_75122_a(4, 1.0f);
        final int i = (int)state.func_177229_b((IProperty)BlockArcaneCake.field_176589_a);
        final TileArcaneCake cake = (TileArcaneCake)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileArcaneCake.class);
        if (cake != null) {
            EdibleAspect.execute((EntityLivingBase)player, cake.aspects);
        }
        if (i < 6) {
            worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockArcaneCake.field_176589_a, (Comparable)(i + 1)), 3);
            cake.func_145829_t();
            worldIn.func_175690_a(pos, (TileEntity)cake);
        }
        else {
            worldIn.func_175698_g(pos);
        }
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockArcaneCake.field_185595_b[(int)state.func_177229_b((IProperty)BlockArcaneCake.field_176589_a)];
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            return this.func_180682_b(worldIn, pos, state, playerIn);
        }
        final ItemStack itemstack = playerIn.func_184586_b(hand);
        return this.func_180682_b(worldIn, pos, state, playerIn) || itemstack.func_190926_b();
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return super.func_176196_c(worldIn, pos) && this.canBlockStay(worldIn, pos);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!this.canBlockStay(worldIn, pos)) {
            worldIn.func_175698_g(pos);
        }
    }
    
    private boolean canBlockStay(final World worldIn, final BlockPos pos) {
        return worldIn.func_180495_p(pos.func_177977_b()).func_185904_a().func_76220_a();
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Items.field_190931_a;
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack((Block)BlocksTAR.CAKE);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockArcaneCake.field_176589_a, (Comparable)meta);
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockArcaneCake.field_176589_a);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockArcaneCake.field_176589_a });
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        return (7 - (int)blockState.func_177229_b((IProperty)BlockArcaneCake.field_176589_a)) * 2;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public Class<TileArcaneCake> getTileClass() {
        return TileArcaneCake.class;
    }
}
