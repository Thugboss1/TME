// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render;

import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.generators.client.model.ModelSolarGenerator;
import mekanism.generators.common.tile.TileEntitySolarGenerator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderSolarGenerator extends TileEntitySpecialRenderer<TileEntitySolarGenerator>
{
    private ModelSolarGenerator model;
    
    public RenderSolarGenerator() {
        this.model = new ModelSolarGenerator();
    }
    
    public void render(final TileEntitySolarGenerator tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        this.func_147499_a(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "SolarGenerator.png"));
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        this.model.render(0.0625f);
        GlStateManager.func_179121_F();
    }
}
