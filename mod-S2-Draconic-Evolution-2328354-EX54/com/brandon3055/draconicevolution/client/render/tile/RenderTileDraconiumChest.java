// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.model.ModelChest;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDraconiumChest;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileDraconiumChest extends TESRBase<TileDraconiumChest>
{
    public static ModelChest modelChest;
    
    public void render(final TileDraconiumChest te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        final float lidAngle = te.prevLidAngle + (te.lidAngle - te.prevLidAngle) * partialTicks;
        render((EnumFacing)te.facing.value, te.colour.value, x, y, z, partialTicks, lidAngle, destroyStage);
    }
    
    public static void render(final EnumFacing facing, final int colour, final double x, final double y, final double z, final float partialTicks, float lidAngle, final int destroyStage) {
        final float red = (50 + (colour >> 16 & 0xFF)) / 255.0f;
        final float green = (50 + (colour >> 8 & 0xFF)) / 255.0f;
        final float blue = (50 + (colour & 0xFF)) / 255.0f;
        GlStateManager.func_179126_j();
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179132_a(true);
        final int i = facing.ordinal();
        if (destroyStage >= 0) {
            ResourceHelperDE.bindTexture(RenderTileDraconiumChest.field_178460_a[destroyStage]);
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(4.0f, 4.0f, 1.0f);
            GlStateManager.func_179109_b(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.func_179128_n(5888);
        }
        else {
            ResourceHelperDE.bindTexture("textures/models/draconium_chest.png");
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        if (destroyStage < 0) {
            GlStateManager.func_179131_c(red, green, blue, 1.0f);
        }
        GlStateManager.func_179109_b((float)x, (float)y + 1.0f, (float)z + 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        int j = 0;
        if (i == 2) {
            j = 180;
        }
        else if (i == 3) {
            j = 0;
        }
        else if (i == 4) {
            j = 90;
        }
        else if (i == 5) {
            j = -90;
        }
        GlStateManager.func_179114_b((float)j, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        lidAngle = 1.0f - lidAngle;
        lidAngle = 1.0f - lidAngle * lidAngle * lidAngle;
        RenderTileDraconiumChest.modelChest.field_78234_a.field_78795_f = -(lidAngle * 1.5707964f);
        RenderTileDraconiumChest.modelChest.func_78231_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (destroyStage >= 0) {
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5888);
        }
    }
    
    static {
        RenderTileDraconiumChest.modelChest = new ModelChest();
    }
}
