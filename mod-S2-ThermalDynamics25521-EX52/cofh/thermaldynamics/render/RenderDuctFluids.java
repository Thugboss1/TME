// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.world.IBlockAccess;
import codechicken.lib.render.CCRenderState;
import org.apache.commons.lang3.Validate;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.fluid.DuctUnitFluid;
import cofh.thermaldynamics.duct.tiles.TileDuctFluid;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderDuctFluids extends TileEntitySpecialRenderer<TileDuctFluid>
{
    public static final RenderDuctFluids INSTANCE;
    
    public void render(final TileDuctFluid tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final DuctUnitFluid fluid = (DuctUnitFluid)Validate.notNull((Object)tile.getDuct(DuctToken.FLUID));
        this.renderFluids(fluid, x, y, z);
    }
    
    public void renderFluids(final DuctUnitFluid fluid, final double x, final double y, final double z) {
        final int[] connections = fluid.getRenderFluidConnections();
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.preRenderWorld((IBlockAccess)fluid.parent.func_145831_w(), fluid.parent.func_174877_v());
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179140_f();
        RenderDuct.INSTANCE.renderFluid(ccrs, fluid.myRenderFluid, connections, fluid.getRenderFluidLevel(), x, y, z);
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
    
    static {
        INSTANCE = new RenderDuctFluids();
    }
}
