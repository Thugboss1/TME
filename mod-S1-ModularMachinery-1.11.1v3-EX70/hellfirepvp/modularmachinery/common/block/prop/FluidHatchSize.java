// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.block.prop;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Optional;
import hellfirepvp.modularmachinery.common.util.HybridGasTank;
import hellfirepvp.modularmachinery.common.base.Mods;
import hellfirepvp.modularmachinery.common.util.HybridTank;
import hellfirepvp.modularmachinery.common.tiles.base.TileEntitySynchronized;
import net.minecraft.util.IStringSerializable;

public enum FluidHatchSize implements IStringSerializable
{
    TINY(100), 
    SMALL(400), 
    NORMAL(1000), 
    REINFORCED(2000), 
    BIG(4500), 
    HUGE(8000), 
    LUDICROUS(16000), 
    VACUUM(32000);
    
    private int size;
    private final int defaultConfigurationValue;
    
    private FluidHatchSize(final int defaultConfigurationValue) {
        this.defaultConfigurationValue = defaultConfigurationValue;
    }
    
    public HybridTank buildTank(final TileEntitySynchronized tileEntity, final boolean canFill, final boolean canDrain) {
        HybridTank tank;
        if (Mods.MEKANISM.isPresent()) {
            tank = this.buildMekTank(tileEntity);
        }
        else {
            tank = this.buildDefaultTank(tileEntity);
        }
        tank.setCanFill(canFill);
        tank.setCanDrain(canDrain);
        return tank;
    }
    
    private HybridTank buildDefaultTank(final TileEntitySynchronized tileEntity) {
        return new HybridTank(this.size) {
            protected void onContentsChanged() {
                super.onContentsChanged();
                tileEntity.markForUpdate();
            }
        };
    }
    
    @Optional.Method(modid = "mekanism")
    private HybridTank buildMekTank(final TileEntitySynchronized tileEntity) {
        return new HybridGasTank(this.size) {
            protected void onContentsChanged() {
                super.onContentsChanged();
                tileEntity.markForUpdate();
            }
        };
    }
    
    public int getSize() {
        return this.size;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase();
    }
    
    public static void loadFromConfig(final Configuration cfg) {
        for (final FluidHatchSize size : values()) {
            size.size = cfg.getInt("size", "fluidhatch." + size.name().toUpperCase(), size.defaultConfigurationValue, 1, Integer.MAX_VALUE, "Defines the tank size for the size-type of fluid hatch.");
        }
    }
}
