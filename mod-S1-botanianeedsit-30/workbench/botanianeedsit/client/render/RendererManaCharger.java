// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import workbench.botanianeedsit.common.tile.ManaChargerTile;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RendererManaCharger extends TileEntitySpecialRenderer<ManaChargerTile>
{
    public void render(final ManaChargerTile charger, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!charger.func_145831_w().func_175668_a(charger.func_174877_v(), false)) {
            return;
        }
        final ItemStack stack = charger.getItemHandler().getStackInSlot(0);
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179109_b(1.0f, 1.0f, -0.4f);
            GlStateManager.func_179114_b((float)charger._rotation, 0.0f, 0.0f, 1.0f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
            GlStateManager.func_179121_F();
        }
    }
}
