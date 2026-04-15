// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.blocks;

import forestry.energy.tiles.TileEuGenerator;
import forestry.energy.tiles.TileEngineElectric;
import forestry.energy.tiles.TileEngineClockwork;
import forestry.energy.tiles.TileEngineBiogas;
import forestry.energy.tiles.TileEnginePeat;
import forestry.core.blocks.IMachineProperties;
import forestry.core.proxy.Proxies;
import forestry.core.tiles.TileBase;
import forestry.energy.ModuleEnergy;
import forestry.core.blocks.MachinePropertiesTesr;
import forestry.core.tiles.TileEngine;
import forestry.core.blocks.IMachinePropertiesTesr;
import forestry.core.blocks.IBlockTypeTesr;

public enum BlockTypeEngine implements IBlockTypeTesr
{
    PEAT(createEngineProperties(TileEnginePeat.class, "peat", "/engine_copper")), 
    BIOGAS(createEngineProperties(TileEngineBiogas.class, "biogas", "/engine_bronze")), 
    CLOCKWORK(createEngineProperties(TileEngineClockwork.class, "clockwork", "/engine_clock")), 
    ELECTRICAL(createEngineProperties(TileEngineElectric.class, "electrical", "/engine_tin")), 
    GENERATOR(createMachineProperties(TileEuGenerator.class, "generator", "/generator"));
    
    public static final BlockTypeEngine[] VALUES;
    private final IMachinePropertiesTesr<?> machineProperties;
    
    private BlockTypeEngine(final IMachinePropertiesTesr<?> machineProperties) {
        this.machineProperties = machineProperties;
    }
    
    protected static IMachinePropertiesTesr<?> createEngineProperties(final Class<? extends TileEngine> teClass, final String name, final String textureName) {
        final MachinePropertiesTesr<? extends TileEngine> machinePropertiesEngine = new MachinePropertiesTesr<TileEngine>(teClass, name, "forestry:blocks" + textureName + ".0", false);
        ModuleEnergy.proxy.setRenderDefaultEngine(machinePropertiesEngine, "textures/blocks" + textureName + "_");
        return machinePropertiesEngine;
    }
    
    protected static IMachinePropertiesTesr<?> createMachineProperties(final Class<? extends TileBase> teClass, final String name, final String textureName) {
        final MachinePropertiesTesr<? extends TileBase> machinePropertiesTesr = new MachinePropertiesTesr<TileBase>(teClass, name, "forestry:blocks" + textureName + ".0");
        Proxies.render.setRenderDefaultMachine(machinePropertiesTesr, "textures/blocks" + textureName + "_");
        return machinePropertiesTesr;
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
