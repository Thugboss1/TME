// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.render.tile;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemBlock;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.TileEntity;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileCapacitorSupplier;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileCapacitorSupplier extends TESRBase<TileCapacitorSupplier>
{
    public void render(final TileCapacitorSupplier te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, a);
        final ItemStack stack = te.func_70301_a(0).func_77946_l();
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateTracker.pushState();
            GlStateManager.func_179137_b(x + 0.5, y + 0.9, z + 0.5);
            if (stack.func_77973_b().func_77616_k(stack) || !(stack.func_77973_b() instanceof ItemBlock)) {
                GlStateManager.func_179152_a(0.3f, 0.3f, 0.3f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
            }
            else if (stack.func_77973_b() instanceof ItemBlock) {
                final float f = 0.2f;
                GlStateManager.func_179152_a(f, f, f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
            }
            else {
                GlStateManager.func_179152_a(0.2f, 0.2f, 0.2f);
                GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
            }
            GlStateManager.func_179121_F();
            GlStateTracker.popState();
        }
    }
}
