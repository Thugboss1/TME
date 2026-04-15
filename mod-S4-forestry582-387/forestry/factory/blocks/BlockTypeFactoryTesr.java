// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.blocks;

import forestry.factory.tiles.TileMillRainmaker;
import forestry.factory.tiles.TileStill;
import forestry.factory.tiles.TileSqueezer;
import forestry.factory.tiles.TileMoistener;
import forestry.factory.tiles.TileFermenter;
import forestry.factory.tiles.TileCentrifuge;
import forestry.factory.tiles.TileCarpenter;
import forestry.factory.tiles.TileBottler;
import forestry.core.blocks.IMachineProperties;
import forestry.core.tiles.TileMill;
import forestry.core.proxy.Proxies;
import forestry.core.blocks.MachinePropertiesTesr;
import forestry.core.tiles.TileBase;
import forestry.core.blocks.IMachinePropertiesTesr;
import forestry.core.blocks.IBlockTypeTesr;

public enum BlockTypeFactoryTesr implements IBlockTypeTesr
{
    BOTTLER((Class<T>)TileBottler.class, "bottler"), 
    CARPENTER((Class<T>)TileCarpenter.class, "carpenter"), 
    CENTRIFUGE((Class<T>)TileCentrifuge.class, "centrifuge"), 
    FERMENTER((Class<T>)TileFermenter.class, "fermenter"), 
    MOISTENER((Class<T>)TileMoistener.class, "moistener"), 
    SQUEEZER((Class<T>)TileSqueezer.class, "squeezer"), 
    STILL((Class<T>)TileStill.class, "still"), 
    RAINMAKER((Class<T>)TileMillRainmaker.class, "rainmaker", "textures/blocks/rainmaker_");
    
    public static final BlockTypeFactoryTesr[] VALUES;
    private final IMachinePropertiesTesr<?> machineProperties;
    
    private <T extends TileBase> BlockTypeFactoryTesr(final Class<T> teClass, final String name) {
        final MachinePropertiesTesr<T> machineProperties = new MachinePropertiesTesr<T>(teClass, name, "forestry:blocks/" + name + ".0");
        Proxies.render.setRenderDefaultMachine(machineProperties, "textures/blocks/" + name + "_");
        this.machineProperties = machineProperties;
    }
    
    private <T extends TileMill> BlockTypeFactoryTesr(final Class<T> teClass, final String name, final String renderMillTexture) {
        final MachinePropertiesTesr<T> machineProperties = new MachinePropertiesTesr<T>(teClass, name, "forestry:blocks/" + name + ".0");
        Proxies.render.setRenderMill(machineProperties, renderMillTexture);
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
