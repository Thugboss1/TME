// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks.def;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.Particle;
import com.zeitheron.thaumicadditions.client.fx.FXTextureAtlasSpriteDigging;
import com.zeitheron.thaumicadditions.proxy.ClientProxy;
import net.minecraft.client.Minecraft;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public abstract class BlockRendered extends Block
{
    public BlockRendered(final Material material) {
        super(material);
    }
    
    public BlockRendered(final Material material, final MapColor color) {
        super(material, color);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        final IBlockState state = world.func_180495_p(pos).func_185899_b((IBlockAccess)world, pos);
        for (int i = 4, j = 0; j < i; ++j) {
            for (int k = 0; k < i; ++k) {
                for (int l = 0; l < i; ++l) {
                    final double d0 = (j + 0.5) / 4.0;
                    final double d2 = (k + 0.5) / 4.0;
                    final double d3 = (l + 0.5) / 4.0;
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new FXTextureAtlasSpriteDigging(world, pos.func_177958_n() + d0, pos.func_177956_o() + d2, pos.func_177952_p() + d3, d0 - 0.5, d2 - 0.5, d3 - 0.5, state, ClientProxy.getSprite(this.getParticleSprite(world, pos))).func_174846_a(pos));
                }
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult target, final ParticleManager manager) {
        final BlockPos pos = target.func_178782_a();
        final EnumFacing side = target.field_178784_b;
        if (state.func_185901_i() != EnumBlockRenderType.INVISIBLE) {
            final int i = pos.func_177958_n();
            final int j = pos.func_177956_o();
            final int k = pos.func_177952_p();
            final float f = 0.1f;
            final AxisAlignedBB axisalignedbb = state.func_185900_c((IBlockAccess)world, pos);
            double d0 = i + world.field_73012_v.nextDouble() * (axisalignedbb.field_72336_d - axisalignedbb.field_72340_a - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72340_a;
            double d2 = j + world.field_73012_v.nextDouble() * (axisalignedbb.field_72337_e - axisalignedbb.field_72338_b - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72338_b;
            double d3 = k + world.field_73012_v.nextDouble() * (axisalignedbb.field_72334_f - axisalignedbb.field_72339_c - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72339_c;
            final double consta = 0.10000000149011612;
            if (side == EnumFacing.DOWN) {
                d2 = j + axisalignedbb.field_72338_b - consta;
            }
            if (side == EnumFacing.UP) {
                d2 = j + axisalignedbb.field_72337_e + consta;
            }
            if (side == EnumFacing.NORTH) {
                d3 = k + axisalignedbb.field_72339_c - consta;
            }
            if (side == EnumFacing.SOUTH) {
                d3 = k + axisalignedbb.field_72334_f + consta;
            }
            if (side == EnumFacing.WEST) {
                d0 = i + axisalignedbb.field_72340_a - consta;
            }
            if (side == EnumFacing.EAST) {
                d0 = i + axisalignedbb.field_72336_d + consta;
            }
            Minecraft.func_71410_x().field_71452_i.func_78873_a(new FXTextureAtlasSpriteDigging(world, d0, d2, d3, 0.0, 0.0, 0.0, state, ClientProxy.getSprite(this.getParticleSprite(world, pos))).func_174846_a(pos).func_70543_e(0.2f).func_70541_f(0.6f));
        }
        return true;
    }
    
    public boolean addLandingEffects(final IBlockState state, final WorldServer worldObj, final BlockPos blockPosition, final IBlockState iblockstate, final EntityLivingBase entity, final int numberOfParticles) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public abstract String getParticleSprite(final World p0, final BlockPos p1);
}
