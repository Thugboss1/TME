// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.blocks;

import forestry.cultivation.tiles.TileBog;
import forestry.cultivation.tiles.TileFarmEnder;
import forestry.cultivation.tiles.TileFarmNether;
import forestry.cultivation.tiles.TileFarmGourd;
import forestry.cultivation.tiles.TileFarmMushroom;
import forestry.cultivation.tiles.TileFarmCrops;
import forestry.cultivation.tiles.TileArboretum;
import forestry.cultivation.tiles.TilePlanter;
import forestry.core.blocks.IMachineProperties;
import forestry.core.blocks.IBlockTypeCustom;

public enum BlockTypePlanter implements IBlockTypeCustom
{
    ARBORETUM((Class<? extends TilePlanter>)TileArboretum.class, "arboretum"), 
    FARM_CROPS((Class<? extends TilePlanter>)TileFarmCrops.class, "farm_crop"), 
    FARM_MUSHROOM((Class<? extends TilePlanter>)TileFarmMushroom.class, "farm_mushroom"), 
    FARM_GOURD((Class<? extends TilePlanter>)TileFarmGourd.class, "farm_gourd"), 
    FARM_NETHER((Class<? extends TilePlanter>)TileFarmNether.class, "farm_nether"), 
    FARM_ENDER((Class<? extends TilePlanter>)TileFarmEnder.class, "farm_ender"), 
    PEAT_POG((Class<? extends TilePlanter>)TileBog.class, "peat_bog");
    
    private final IMachineProperties machineProperties;
    
    private BlockTypePlanter(final Class<? extends TilePlanter> teClass, final String name) {
        this.machineProperties = new PlanterProperties(teClass, name);
    }
    
    @Override
    public IMachineProperties getMachineProperties() {
        return this.machineProperties;
    }
    
    public String func_176610_l() {
        return this.getMachineProperties().func_176610_l();
    }
}
