// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.tileentity.TileEntity;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.client.model.ModelQuantumEntangloporter;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityQuantumEntangloporter;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderQuantumEntangloporter extends TileEntitySpecialRenderer<TileEntityQuantumEntangloporter>
{
    private ModelQuantumEntangloporter model;
    
    public RenderQuantumEntangloporter() {
        this.model = new ModelQuantumEntangloporter();
    }
    
    public void render(final TileEntityQuantumEntangloporter tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        this.func_147499_a(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "QuantumEntangloporter.png"));
        MekanismRenderer.rotate(tileEntity.facing, 0.0f, 180.0f, 90.0f, 270.0f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        this.model.render(0.0625f, this.field_147501_a.field_147553_e, false);
        GlStateManager.func_179121_F();
        MekanismRenderer.machineRenderer().func_192841_a(tileEntity, x, y, z, partialTick, destroyStage, alpha);
    }
}
