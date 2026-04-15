// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.proxy;

import forestry.core.fluids.Fluids;
import net.minecraft.block.Block;
import forestry.core.tiles.TileNaturalistChest;
import forestry.core.tiles.TileAnalyzer;
import forestry.core.tiles.TileEscritoire;
import forestry.core.tiles.TileMill;
import forestry.core.tiles.TileBase;
import forestry.core.blocks.MachinePropertiesTesr;

public class ProxyRender
{
    public boolean fancyGraphicsEnabled() {
        return false;
    }
    
    public void initRendering() {
    }
    
    public void setRenderDefaultMachine(final MachinePropertiesTesr<? extends TileBase> machineProperties, final String gfxBase) {
    }
    
    public void setRenderMill(final MachinePropertiesTesr<? extends TileMill> machineProperties, final String gfxBase) {
    }
    
    public void setRenderMill(final MachinePropertiesTesr<? extends TileMill> machineProperties, final String gfxBase, final byte charges) {
    }
    
    public void setRenderEscritoire(final MachinePropertiesTesr<? extends TileEscritoire> machineProperties) {
    }
    
    public void setRendererAnalyzer(final MachinePropertiesTesr<? extends TileAnalyzer> machineProperties) {
    }
    
    public void setRenderChest(final MachinePropertiesTesr<? extends TileNaturalistChest> machineProperties, final String textureName) {
    }
    
    public void registerModels() {
    }
    
    public void registerItemAndBlockColors() {
    }
    
    public void registerFluidStateMapper(final Block block, final Fluids fluid) {
    }
}
