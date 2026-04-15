// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render;

import net.minecraft.tileentity.TileEntity;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.generators.client.model.ModelGasGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.TileEntityGasGenerator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderGasGenerator extends TileEntitySpecialRenderer<TileEntityGasGenerator>
{
    private ModelGasGenerator model;
    
    public RenderGasGenerator() {
        this.model = new ModelGasGenerator();
    }
    
    public void render(final TileEntityGasGenerator tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        this.func_147499_a(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "GasGenerator.png"));
        MekanismRenderer.rotate(tileEntity.facing, 90.0f, 270.0f, 180.0f, 0.0f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        this.model.render(0.0625f);
        GlStateManager.func_179121_F();
    }
}
