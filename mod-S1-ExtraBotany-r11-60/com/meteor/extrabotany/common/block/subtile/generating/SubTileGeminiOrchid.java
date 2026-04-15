// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.block.Block;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.fluids.BlockFluidClassic;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import com.meteor.extrabotany.api.subtile.SubTileGeneratingNature;

public class SubTileGeminiOrchid extends SubTileGeneratingNature
{
    private static final BlockPos[] OFFSETS;
    
    @Override
    public void onUpdate() {
        if (this.redstoneSignal > 0) {
            return;
        }
        super.onUpdate();
        int tempMax = 700;
        int tempMin = 700;
        for (int i = 0; i < SubTileGeminiOrchid.OFFSETS.length; ++i) {
            final BlockPos pos = this.getPos().func_177971_a((Vec3i)SubTileGeminiOrchid.OFFSETS[i]);
            final Block block = this.getWorld().func_180495_p(pos).func_177230_c();
            if (block != null) {
                if (block == Blocks.field_150353_l) {
                    tempMax = Math.max(tempMax, FluidRegistry.LAVA.getTemperature());
                    tempMin = Math.min(tempMin, FluidRegistry.LAVA.getTemperature());
                }
                else if (block == Blocks.field_150355_j) {
                    tempMax = Math.max(tempMax, FluidRegistry.WATER.getTemperature());
                    tempMin = Math.min(tempMin, FluidRegistry.WATER.getTemperature());
                }
                else if (block instanceof BlockFluidClassic) {
                    tempMax = Math.max(tempMax, ((BlockFluidClassic)block).getTemperature());
                    tempMin = Math.min(tempMin, ((BlockFluidClassic)block).getTemperature());
                }
            }
        }
        final float buff = this.isEnabled() ? 1.2f : 1.0f;
        if (this.mana < this.getMaxMana() && this.ticksExisted % 8 == 0) {
            this.mana += (int)(Math.abs(tempMax - tempMin) / 100 * buff * ConfigHandler.EFF_GEMINIORCHID);
        }
    }
    
    @Override
    public int getRate() {
        return 6;
    }
    
    @Override
    public boolean willConsume() {
        return true;
    }
    
    public int getMaxMana() {
        return 1000;
    }
    
    public boolean isPassiveFlower() {
        return true;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
    
    static {
        OFFSETS = new BlockPos[] { new BlockPos(0, 0, 1), new BlockPos(0, 0, -1), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(-1, 0, 1), new BlockPos(-1, 0, -1), new BlockPos(1, 0, 1), new BlockPos(1, 0, -1) };
    }
}
