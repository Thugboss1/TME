// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.blocks;

import forestry.lepidopterology.tiles.TileLepidopteristChest;
import forestry.core.blocks.IMachineProperties;
import forestry.core.proxy.Proxies;
import forestry.core.blocks.MachinePropertiesTesr;
import forestry.core.tiles.TileNaturalistChest;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.core.blocks.IMachinePropertiesTesr;
import forestry.core.blocks.IBlockTypeTesr;

public enum BlockTypeLepidopterologyTesr implements IBlockTypeTesr
{
    LEPICHEST((Class<T>)TileLepidopteristChest.class, "lepi_chest", "lepichest", TileNaturalistChest.chestBoundingBox);
    
    public static final BlockTypeLepidopterologyTesr[] VALUES;
    private final IMachinePropertiesTesr<?> machineProperties;
    
    private <T extends TileNaturalistChest> BlockTypeLepidopterologyTesr(final Class<T> teClass, final String name, final String renderName, final AxisAlignedBB boundingBox) {
        final MachinePropertiesTesr<T> machineProperties = new MachinePropertiesTesr<T>(teClass, name, boundingBox, "forestry:blocks/" + name + ".0", false);
        Proxies.render.setRenderChest(machineProperties, renderName);
        this.machineProperties = machineProperties;
    }
    
    @Override
    public IMachinePropertiesTesr<?> getMachineProperties() {
        return this.machineProperties;
    }
    
    public String func_176610_l() {
        return this.getMachineProperties().func_176610_l();
    }
    
    static {
        VALUES = values();
    }
}
