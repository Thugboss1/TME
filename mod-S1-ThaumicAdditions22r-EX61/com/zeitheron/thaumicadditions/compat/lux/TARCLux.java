// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.compat.lux;

import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import com.zeitheron.hammercore.api.lighting.ColoredLight;
import java.lang.management.ManagementFactory;
import com.zeitheron.lux.api.event.GatherLightsEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.Map;
import com.zeitheron.thaumicadditions.TAReconstructed;
import com.zeitheron.hammercore.utils.base.Cast;
import thaumcraft.common.blocks.world.ore.BlockCrystal;
import thaumcraft.api.aspects.Aspect;
import java.util.HashMap;
import com.zeitheron.lux.api.LuxManager;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.Block;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.world.gen.NoiseGeneratorSimplex;
import com.zeitheron.hammercore.mod.ModuleLoader;
import com.zeitheron.thaumicadditions.compat.ITARC;

@ModuleLoader(requiredModid = "lux")
public class TARCLux implements ITARC
{
    public static final NoiseGeneratorSimplex SIMPLEX;
    
    @Override
    public void init() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initClient() {
        for (final EnumDyeColor dye : EnumDyeColor.values()) {
            final Block blk = BlocksTC.nitor.get(dye);
            final int color = dye.func_193350_e();
            LuxManager.registerBlockLight(blk, (world, pos, state, e) -> {
                final float flicker = (float)TARCLux.SIMPLEX.func_151605_a(pos.func_177958_n() * 80 + ManagementFactory.getRuntimeMXBean().getUptime() / 500.0, (double)(160 * pos.func_177952_p() * pos.func_177956_o())) + 1.0f;
                e.add(ColoredLight.builder().pos(pos).color(color, false).radius(15.0f + flicker / 2.0f).build());
            });
        }
        final Map<Block, Integer> crystals = new HashMap<Block, Integer>();
        crystals.put(BlocksTC.crystalAir, Aspect.AIR.getColor());
        crystals.put(BlocksTC.crystalEarth, Aspect.EARTH.getColor());
        crystals.put(BlocksTC.crystalEntropy, Aspect.ENTROPY.getColor());
        crystals.put(BlocksTC.crystalFire, Aspect.FIRE.getColor());
        crystals.put(BlocksTC.crystalOrder, Aspect.ORDER.getColor());
        crystals.put(BlocksTC.crystalTaint, Aspect.FLUX.getColor());
        crystals.put(BlocksTC.crystalWater, Aspect.WATER.getColor());
        for (final Block crystal : crystals.keySet()) {
            final BlockCrystal c = (BlockCrystal)Cast.cast((Object)crystal, (Class)BlockCrystal.class);
            if (c != null) {
                final int color2 = crystals.get(crystal);
                LuxManager.registerBlockLight((Block)c, (world, pos, state, e) -> {
                    boolean r = false;
                    for (final EnumFacing f : EnumFacing.field_82609_l) {
                        if (!world.func_180495_p(pos.func_177972_a(f)).isSideSolid((IBlockAccess)world, pos.func_177972_a(f), f.func_176734_d())) {
                            r = true;
                            break;
                        }
                    }
                    if (!r) {
                        return;
                    }
                    final int size = (int)state.func_177229_b((IProperty)BlockCrystal.SIZE);
                    final float flicker = (float)TARCLux.SIMPLEX.func_151605_a(pos.func_177958_n() * 80 + ManagementFactory.getRuntimeMXBean().getUptime() / 2000.0, (double)(160 * pos.func_177952_p() * pos.func_177956_o())) * 2.0f;
                    e.add(ColoredLight.builder().pos(pos).color2(color2, false).radius(flicker / 2.0f * size + (size + 1) * 1.5f).build());
                });
            }
        }
        LuxManager.registerBlockLight(BlocksTC.shimmerleaf, (world, pos, state, e) -> {
            final float flicker = (float)TARCLux.SIMPLEX.func_151605_a(80 * pos.func_177958_n() + ManagementFactory.getRuntimeMXBean().getUptime() / 2000.0, (double)(160 * pos.func_177952_p() * pos.func_177956_o())) + 1.0f;
            e.add(ColoredLight.builder().pos(pos).color(0.1f, 0.3f, 0.3f, 1.0f).radius(flicker * 2.0f + 3.0f).build());
        });
        LuxManager.registerBlockLight(BlocksTC.vishroom, (world, pos, state, e) -> {
            final float flicker = (float)TARCLux.SIMPLEX.func_151605_a(80 * pos.func_177958_n() + ManagementFactory.getRuntimeMXBean().getUptime() / 2000.0, (double)(160 * pos.func_177952_p() * pos.func_177956_o())) + 1.0f;
            e.add(ColoredLight.builder().pos(pos).color(0.4f, 0.0f, 0.4f, 1.0f).radius(flicker * 2.0f + 3.0f).build());
        });
        LuxManager.registerBlockLight(BlocksTC.cinderpearl, (world, pos, state, e) -> {
            final float flicker = (float)TARCLux.SIMPLEX.func_151605_a(80 * pos.func_177958_n() + ManagementFactory.getRuntimeMXBean().getUptime() / 2000.0, (double)(160 * pos.func_177952_p() * pos.func_177956_o())) + 1.0f;
            e.add(ColoredLight.builder().pos(pos).color(0.5f, 0.3f, 0.0f, 1.0f).radius(flicker * 2.0f + 5.0f).build());
        });
        TAReconstructed.LOG.info("ColoredLux compat initialized.");
    }
    
    static {
        SIMPLEX = new NoiseGeneratorSimplex();
    }
}
