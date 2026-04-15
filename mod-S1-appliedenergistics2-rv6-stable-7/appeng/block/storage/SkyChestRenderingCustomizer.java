// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.storage;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import appeng.client.render.tesr.SkyChestTESR;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.bootstrap.BlockRenderingCustomizer;

public class SkyChestRenderingCustomizer extends BlockRenderingCustomizer
{
    private final BlockSkyChest.SkyChestType type;
    
    public SkyChestRenderingCustomizer(final BlockSkyChest.SkyChestType type) {
        this.type = type;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.tesr(new SkyChestTESR());
        final String modelName = this.getModelFromType();
        final ModelResourceLocation model = new ModelResourceLocation("appliedenergistics2:" + modelName, "inventory");
        itemRendering.model(model).variants((ResourceLocation)model);
    }
    
    private String getModelFromType() {
        String modelName = null;
        switch (this.type) {
            default: {
                modelName = "sky_stone_chest";
                break;
            }
            case BLOCK: {
                modelName = "smooth_sky_stone_chest";
                break;
            }
        }
        return modelName;
    }
}
