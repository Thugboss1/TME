// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile;

import mekanism.common.capabilities.Capabilities;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.MekanismUtils;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import net.minecraft.util.EnumFacing;
import mekanism.common.config.MekanismConfig;
import mekanism.api.IEvaporationSolar;
import mekanism.common.base.IBoundingBlock;

public class TileEntityAdvancedSolarGenerator extends TileEntitySolarGenerator implements IBoundingBlock, IEvaporationSolar
{
    public TileEntityAdvancedSolarGenerator() {
        super("AdvancedSolarGenerator", 200000.0, MekanismConfig.current().generators.advancedSolarGeneration.val() * 2.0);
    }
    
    @Override
    public boolean sideIsOutput(final EnumFacing side) {
        return side == this.facing;
    }
    
    @Override
    protected float getConfiguredMax() {
        return (float)MekanismConfig.current().generators.advancedSolarGeneration.val();
    }
    
    public void onPlace() {
        final Coord4D current = Coord4D.get((TileEntity)this);
        MekanismUtils.makeBoundingBlock(this.field_145850_b, this.func_174877_v().func_177982_a(0, 1, 0), current);
        for (int x = -1; x <= 1; ++x) {
            for (int z = -1; z <= 1; ++z) {
                MekanismUtils.makeBoundingBlock(this.field_145850_b, this.func_174877_v().func_177982_a(x, 2, z), current);
            }
        }
    }
    
    public void onBreak() {
        this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, 1, 0));
        for (int x = -1; x <= 1; ++x) {
            for (int z = -1; z <= 1; ++z) {
                this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(x, 2, z));
            }
        }
        this.func_145843_s();
        this.field_145850_b.func_175698_g(this.func_174877_v());
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.EVAPORATION_SOLAR_CAPABILITY || super.hasCapability((Capability)capability, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.EVAPORATION_SOLAR_CAPABILITY) {
            return (T)Capabilities.EVAPORATION_SOLAR_CAPABILITY.cast((Object)this);
        }
        return (T)super.getCapability((Capability)capability, side);
    }
    
    @Override
    protected boolean canSeeSky() {
        return this.field_145850_b.func_175678_i(this.func_174877_v().func_177981_b(3));
    }
}
