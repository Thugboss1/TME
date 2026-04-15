// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.IModel;
import appeng.client.render.model.SkyCompassModel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import appeng.client.render.tesr.SkyCompassTESR;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.bootstrap.BlockRenderingCustomizer;

public class SkyCompassRendering extends BlockRenderingCustomizer
{
    private static final ModelResourceLocation ITEM_MODEL;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.tesr((TileEntitySpecialRenderer<?>)new SkyCompassTESR());
        itemRendering.model(SkyCompassRendering.ITEM_MODEL);
        itemRendering.builtInModel("models/block/builtin/sky_compass", (IModel)new SkyCompassModel());
    }
    
    static {
        ITEM_MODEL = new ModelResourceLocation("appliedenergistics2:sky_compass", "normal");
    }
}
