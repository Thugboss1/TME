// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.tileentity.TileEntity;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelChest;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityPersonalChest;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderPersonalChest extends TileEntitySpecialRenderer<TileEntityPersonalChest>
{
    private ModelChest model;
    
    public RenderPersonalChest() {
        this.model = new ModelChest();
    }
    
    public void render(final TileEntityPersonalChest tileEntity, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y + 1.0f, (float)z);
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        this.func_147499_a(MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "PersonalChest.png"));
        MekanismRenderer.rotate(tileEntity.facing, 270.0f, 90.0f, 0.0f, 180.0f);
        switch (tileEntity.facing) {
            case NORTH: {
                GlStateManager.func_179109_b(1.0f, 0.0f, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179109_b(1.0f, 0.0f, -1.0f);
                break;
            }
        }
        float lidangle = tileEntity.prevLidAngle + (tileEntity.lidAngle - tileEntity.prevLidAngle) * partialTick;
        lidangle = 1.0f - lidangle;
        lidangle = 1.0f - lidangle * lidangle * lidangle;
        this.model.field_78234_a.field_78795_f = -(lidangle * 3.141593f / 2.0f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        this.model.func_78231_a();
        GlStateManager.func_179121_F();
    }
}
