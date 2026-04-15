// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDissEnchanter;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileDissEnchanter extends TESRBase<TileDissEnchanter>
{
    public void render(final TileDissEnchanter te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        final ItemStack input = te.func_70301_a(0);
        if (!input.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x + 0.5, y + 0.75 + 0.3, z + 0.5);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179114_b((ClientEventHandler.elapsedTicks + partialTicks) * 0.8f, 0.0f, -1.0f, 0.0f);
            this.renderItem(input);
            GlStateManager.func_179121_F();
        }
        final ItemStack books = te.func_70301_a(1);
        if (!books.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x + 0.5, y + 0.76, z + 0.5);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            this.renderItem(books);
            GlStateManager.func_179121_F();
        }
    }
}
