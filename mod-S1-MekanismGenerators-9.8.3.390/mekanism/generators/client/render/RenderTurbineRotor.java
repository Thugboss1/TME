// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render;

import net.minecraft.tileentity.TileEntity;
import mekanism.common.Mekanism;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.generators.client.model.ModelTurbine;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.turbine.TileEntityTurbineRotor;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderTurbineRotor extends TileEntitySpecialRenderer<TileEntityTurbineRotor>
{
    private static final float BASE_SPEED = 512.0f;
    public static boolean internalRender;
    private ModelTurbine model;
    
    public RenderTurbineRotor() {
        this.model = new ModelTurbine();
    }
    
    public void render(final TileEntityTurbineRotor tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        this.renderAModelAt(tileEntity, x, y, z, partialTick);
    }
    
    private void renderAModelAt(final TileEntityTurbineRotor tileEntity, final double x, final double y, final double z, final float partialTick) {
        if (tileEntity.getMultiblock() != null && !RenderTurbineRotor.internalRender) {
            return;
        }
        GlStateManager.func_179094_E();
        this.func_147499_a(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "Turbine.png"));
        final int baseIndex = tileEntity.getPosition() * 2;
        float rotateSpeed = 0.0f;
        if (tileEntity.getMultiblock() != null && SynchronizedTurbineData.clientRotationMap.containsKey(tileEntity.getMultiblock())) {
            rotateSpeed = SynchronizedTurbineData.clientRotationMap.get(tileEntity.getMultiblock());
        }
        if (!Mekanism.proxy.isPaused()) {
            tileEntity.rotationLower = (tileEntity.rotationLower + rotateSpeed * 512.0f * (1.0f / (baseIndex + 1))) % 360.0f;
            tileEntity.rotationUpper = (tileEntity.rotationUpper + rotateSpeed * 512.0f * (1.0f / (baseIndex + 2))) % 360.0f;
        }
        if (tileEntity.getHousedBlades() > 0) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)x + 0.5f, (float)y - 1.0f, (float)z + 0.5f);
            GlStateManager.func_179114_b(tileEntity.rotationLower, 0.0f, 1.0f, 0.0f);
            this.model.render(0.0625f, baseIndex);
            GlStateManager.func_179121_F();
        }
        if (tileEntity.getHousedBlades() == 2) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)x + 0.5f, (float)y - 0.5f, (float)z + 0.5f);
            GlStateManager.func_179114_b(tileEntity.rotationUpper, 0.0f, 1.0f, 0.0f);
            this.model.render(0.0625f, baseIndex + 1);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        RenderTurbineRotor.internalRender = false;
    }
}
