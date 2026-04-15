// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.proxy;

import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import forestry.energy.render.RenderEngine;
import forestry.core.tiles.TileEngine;
import forestry.core.blocks.MachinePropertiesTesr;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyEnergyClient extends ProxyEnergy
{
    @Override
    public void setRenderDefaultEngine(final MachinePropertiesTesr<? extends TileEngine> machineProperties, final String gfxBase) {
        machineProperties.setRenderer(new RenderEngine(gfxBase));
    }
}
