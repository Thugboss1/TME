// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import vazkii.botania.api.mana.ILens;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import vazkii.botania.common.block.tile.mana.TilePrism;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTilePrism extends TileEntitySpecialRenderer<TilePrism>
{
    public void render(@Nonnull final TilePrism prism, final double x, final double y, final double z, final float partTicks, final int digProgress, final float unused) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        final float pos = (float)Math.sin((ClientTickHandler.ticksInGame + partTicks) * 0.05f) * 0.5f * 0.9375f - 0.5f;
        final ItemStack stack = prism.getItemHandler().getStackInSlot(0);
        if (!stack.func_190926_b()) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            if (stack.func_77973_b() instanceof ILens) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.5f, 0.5f, pos);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.NONE);
                GlStateManager.func_179121_F();
            }
        }
        GlStateManager.func_179121_F();
    }
}
