// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.client.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import magicbees.util.Config;
import magicbees.tile.TileEntityEffectJar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileEntityEffectJarRenderer extends TileEntitySpecialRenderer<TileEntityEffectJar>
{
    public void render(final TileEntityEffectJar te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!Config.fancyJarRenderer || !Minecraft.func_71410_x().field_71474_y.field_74347_j) {
            return;
        }
        final ItemStack stack = te.getDrone();
        final RenderItem itemRenderer = Minecraft.func_71410_x().func_175599_af();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.3125, z + 0.5);
        GlStateManager.func_179152_a(0.625f, 0.625f, 0.625f);
        final int angle = (int)(te.func_145831_w().func_72820_D() % 360L);
        GlStateManager.func_179114_b((float)(angle * 3), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(0.0, Math.cos(Math.toRadians(angle)) * 0.1, 0.0);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.func_74519_b();
        final IBakedModel ibakedmodel = itemRenderer.func_184393_a(stack, te.func_145831_w(), (EntityLivingBase)null);
        final IBakedModel transformedModel = ForgeHooksClient.handleCameraTransforms(ibakedmodel, ItemCameraTransforms.TransformType.GROUND, false);
        itemRenderer.func_180454_a(stack, transformedModel);
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
    }
}
