// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import forestry.core.blocks.IMachineProperties;
import forestry.core.tiles.TileNaturalistChest;
import forestry.core.proxy.Proxies;
import forestry.core.blocks.MachinePropertiesTesr;
import forestry.apiculture.tiles.TileApiaristChest;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.core.blocks.IMachinePropertiesTesr;
import forestry.core.blocks.IBlockTypeTesr;

public enum BlockTypeApicultureTesr implements IBlockTypeTesr
{
    APIARIST_CHEST((Class<T>)TileApiaristChest.class, "api_chest", "apiaristchest", TileNaturalistChest.chestBoundingBox);
    
    public static final BlockTypeApicultureTesr[] VALUES;
    private final IMachinePropertiesTesr<?> machineProperties;
    
    private <T extends TileApiaristChest> BlockTypeApicultureTesr(final Class<T> teClass, final String name, final String textureName, final AxisAlignedBB boundingBox) {
        final MachinePropertiesTesr<T> machineProperties = new MachinePropertiesTesr<T>(teClass, name, boundingBox, "forestry:blocks/" + name + ".0", false);
        Proxies.render.setRenderChest(machineProperties, textureName);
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
