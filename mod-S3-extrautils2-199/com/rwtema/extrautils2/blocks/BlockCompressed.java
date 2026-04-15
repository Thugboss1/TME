// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import com.google.common.base.Throwables;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import com.rwtema.extrautils2.utils.blockaccess.BlockAccessDelegate;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.textures.SpriteCompressed;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyInteger;
import com.rwtema.extrautils2.backend.XUBlockFull;

public class BlockCompressed extends XUBlockFull
{
    public final PropertyInteger property_compression;
    private final IBlockState baseState;
    private final String texture;
    private final int max_n;
    private final Block baseBlock;
    
    public BlockCompressed(final IBlockState baseState, final String texture, final int max_n) {
        super(baseState.func_185904_a());
        this.baseState = baseState;
        this.baseBlock = baseState.func_177230_c();
        this.texture = texture;
        this.max_n = max_n;
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.property_compression = PropertyInteger.func_177719_a("compression_level_" + texture.toLowerCase(), 1, max_n);
        this.setBlockState(new XUBlockStateCreator(this, false, (IProperty<?>[])new IProperty[] { (IProperty)this.property_compression }));
    }
    
    @Override
    public void registerTextures() {
        for (int i = 0; i <= this.max_n; ++i) {
            Textures.textureNames.put("compr_" + this.texture + "_" + i, new SpriteCompressed(this.texture, i, MathHelper.func_76129_c((float)(this.max_n * 8)) + 0.5f));
        }
    }
    
    @Override
    public String getTexture(final IBlockState state, final EnumFacing side) {
        final int i = (int)state.func_177229_b((IProperty)this.property_compression);
        return "compr_" + this.texture + "_" + i;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player) {
        return ForgeHooks.canHarvestBlock(this.baseBlock, player, (IBlockAccess)new BlockAccessDelegate(world) {
            @Nonnull
            @Override
            public IBlockState func_180495_p(@Nonnull final BlockPos p) {
                return p.equals((Object)pos) ? BlockCompressed.this.baseState : super.func_180495_p(pos);
            }
        }, pos);
    }
    
    public boolean isFireSource(@Nonnull final World worldIn, final BlockPos pos, final EnumFacing side) {
        final IBlockState oldState = worldIn.func_180495_p(pos);
        try {
            worldIn.func_180501_a(pos, this.baseState, 4);
            final boolean v = this.baseBlock.isFireSource(worldIn, pos, side);
            worldIn.func_180501_a(pos, oldState, 4);
            return v;
        }
        catch (final Throwable err) {
            worldIn.func_180501_a(pos, oldState, 4);
            throw Throwables.propagate(err);
        }
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        final int value = (int)state.func_177229_b((IProperty)this.property_compression);
        return value <= 6;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, @Nonnull final Entity exploder, final Explosion explosion) {
        final int value = (int)world.func_180495_p(pos).func_177229_b((IProperty)this.property_compression);
        return this.baseBlock.func_149638_a(exploder) * (int)Math.pow(1.5, value - 1);
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        final IBlockState state = (IBlockState)this.xuBlockState.getStateFromItemStack(stack);
        final int value = (int)state.func_177229_b((IProperty)this.property_compression);
        tooltip.add(Lang.translateArgs("%s Blocks", StringHelper.format(Math.pow(9.0, value))));
    }
    
    public float func_176195_g(final IBlockState state, final World worldIn, final BlockPos pos) {
        final int value = (int)worldIn.func_180495_p(pos).func_177229_b((IProperty)this.property_compression);
        final IBlockState oldState = worldIn.func_180495_p(pos);
        try {
            worldIn.func_180501_a(pos, this.baseState, 4);
            final float v = this.baseState.func_185887_b(worldIn, pos) * (float)Math.pow(2.25, value - 1);
            worldIn.func_180501_a(pos, oldState, 4);
            return v;
        }
        catch (final Throwable err) {
            worldIn.func_180501_a(pos, oldState, 4);
            throw Throwables.propagate(err);
        }
    }
}
