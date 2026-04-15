// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import forestry.core.tiles.TileEscritoire;
import forestry.core.proxy.Proxies;
import forestry.core.tiles.TileAnalyzer;

public enum BlockTypeCoreTesr implements IBlockTypeTesr
{
    ANALYZER((IMachinePropertiesTesr)createAnalyzerProperties(TileAnalyzer.class, "analyzer")), 
    ESCRITOIRE((IMachinePropertiesTesr)createEscritoireProperties(TileEscritoire.class, "escritoire"));
    
    public static final BlockTypeCoreTesr[] VALUES;
    private final IMachinePropertiesTesr machineProperties;
    
    private static IMachinePropertiesTesr<? extends TileAnalyzer> createAnalyzerProperties(final Class<? extends TileAnalyzer> teClass, final String name) {
        final MachinePropertiesTesr<? extends TileAnalyzer> machineProperties = new MachinePropertiesTesr<TileAnalyzer>(teClass, name, "forestry:blocks/" + name + ".0");
        Proxies.render.setRendererAnalyzer(machineProperties);
        return machineProperties;
    }
    
    private static IMachinePropertiesTesr<? extends TileEscritoire> createEscritoireProperties(final Class<? extends TileEscritoire> teClass, final String name) {
        final MachinePropertiesTesr<? extends TileEscritoire> machineProperties = new MachinePropertiesTesr<TileEscritoire>(teClass, name, "forestry:blocks/" + name + ".0");
        Proxies.render.setRenderEscritoire(machineProperties);
        return machineProperties;
    }
    
    private BlockTypeCoreTesr(final IMachinePropertiesTesr machineProperties) {
        this.machineProperties = machineProperties;
    }
    
    @Override
    public IMachinePropertiesTesr getMachineProperties() {
        return this.machineProperties;
    }
    
    public String func_176610_l() {
        return this.getMachineProperties().func_176610_l();
    }
    
    static {
        VALUES = values();
    }
}
