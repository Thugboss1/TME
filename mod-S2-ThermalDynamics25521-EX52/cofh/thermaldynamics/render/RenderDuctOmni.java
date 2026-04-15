// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.fluid.DuctUnitFluid;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderDuctOmni extends RenderDuctItems
{
    public static final TileEntitySpecialRenderer<TileGrid> INSTANCE;
    
    @Override
    public void render(final TileGrid tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.render(tile, x, y, z, partialTicks, destroyStage, alpha);
        final DuctUnitFluid ductUnitFluid = tile.getDuct(DuctToken.FLUID);
        if (ductUnitFluid != null) {
            RenderDuctFluids.INSTANCE.renderFluids(ductUnitFluid, x, y, z);
        }
    }
    
    static {
        INSTANCE = new RenderDuctOmni();
    }
}
