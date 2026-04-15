// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks.plants;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import thaumcraft.client.fx.FXDispatcher;
import thaumcraft.common.world.aura.AuraHandler;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.BlockBush;

public class BlockPuriflower extends BlockBush
{
    public BlockPuriflower() {
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149663_c("puriflower");
        this.field_149784_t = 8;
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        worldIn.func_175684_a(pos, (Block)this, worldIn.field_73012_v.nextInt(1000) + 400);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        worldIn.func_175684_a(pos, (Block)this, worldIn.field_73012_v.nextInt(1000) + 400);
        this.func_176475_e(worldIn, pos, state);
        final float flux = AuraHandler.getFlux(worldIn, pos);
        final float rem = Math.min(flux, 0.5f);
        if (rem > 0.0f) {
            AuraHandler.drainFlux(worldIn, pos, rem, false);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (rand.nextInt(5) == 0) {
            final float xr = pos.func_177958_n() + 0.5f + (rand.nextFloat() - rand.nextFloat()) * 0.5f;
            final float yr = pos.func_177956_o() + 0.3f;
            final float zr = pos.func_177952_p() + 0.5f + (rand.nextFloat() - rand.nextFloat()) * 0.5f;
            final int rgb = 52479;
            FXDispatcher.INSTANCE.drawWispyMotes((double)xr, (double)yr, (double)zr, 0.0, 0.0, 0.0, 10, ColorHelper.getRed(rgb), ColorHelper.getGreen(rgb), ColorHelper.getBlue(rgb), 0.001f);
        }
    }
}
