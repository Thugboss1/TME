// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.textures.SpriteSub;
import com.rwtema.extrautils2.backend.model.Textures;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockSludge extends XUBlockStatic
{
    static final PropertyInteger DECAY_LEVEL;
    public final int TICK_TIME = 128;
    
    public BlockSludge() {
        super(Material.field_151583_m);
        this.func_149711_c(0.0f);
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addWorldProperties((IProperty)BlockSludge.DECAY_LEVEL).build();
    }
    
    @Nonnull
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.BLOCK;
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        worldIn.func_180497_b(pos.func_185334_h(), (Block)this, 1 + worldIn.field_73012_v.nextInt(128), 0);
    }
    
    @Override
    public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
        super.neighborChangedBase(state, worldIn, pos, neighborBlock);
        worldIn.func_180497_b(pos, (Block)this, 128, 0);
    }
    
    public boolean isFluid(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return state.func_185904_a().func_76224_d() || state.func_177230_c() instanceof IFluidBlock;
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (worldIn.field_72995_K) {
            return;
        }
        final int i = (int)state.func_177229_b((IProperty)BlockSludge.DECAY_LEVEL);
        if (this.isFluid(worldIn, pos.func_177977_b())) {
            worldIn.func_180501_a(pos.func_177977_b(), state, 3);
        }
        boolean waterNearby = false;
        final boolean spread = false;
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            final BlockPos offset = pos.func_177972_a(facing);
            if (this.isFluid(worldIn, offset)) {
                waterNearby = true;
                if (!this.isFluid(worldIn, offset.func_177984_a())) {
                    final BlockPos down = offset.func_177977_b();
                    if (this.blocksWater(worldIn, down)) {
                        worldIn.func_175656_a(offset, state);
                    }
                    else {
                        final EnumFacing opposite = facing.func_176734_d();
                        for (final EnumFacing facing2 : EnumFacing.field_176754_o) {
                            if (facing2 != opposite) {
                                final BlockPos offset2 = offset.func_177972_a(facing2);
                                if (this.blocksWater(worldIn, offset2)) {
                                    worldIn.func_175656_a(offset, state);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!waterNearby) {
            waterNearby = this.isFluid(worldIn, pos.func_177984_a());
        }
        if (waterNearby) {
            return;
        }
        if (i == 3) {
            worldIn.func_175698_g(pos);
        }
        else {
            worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockSludge.DECAY_LEVEL, (Comparable)(i + 1)));
            worldIn.func_180497_b(pos, (Block)this, 128, 0);
        }
    }
    
    private boolean blocksWater(final World worldIn, final BlockPos offset1) {
        return worldIn.func_180495_p(offset1).func_177230_c() == this;
    }
    
    @Nonnull
    @Override
    public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        return (List<ItemStack>)ImmutableList.of();
    }
    
    @Override
    public void registerTextures() {
        for (int i = 0; i < 4; ++i) {
            Textures.textureNames.put("sludge_" + i, new SpriteSub("sludge", 0, i, 1, 4, 1));
        }
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        return BoxModel.newStandardBlock("sludge_" + state.func_177229_b((IProperty)BlockSludge.DECAY_LEVEL));
    }
    
    static {
        DECAY_LEVEL = PropertyInteger.func_177719_a("decay", 0, 3);
    }
}
