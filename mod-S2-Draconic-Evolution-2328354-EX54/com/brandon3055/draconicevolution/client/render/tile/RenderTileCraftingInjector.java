// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCraftingInjector;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileCraftingInjector extends TESRBase<TileCraftingInjector>
{
    public void render(final TileCraftingInjector te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        if (te.currentCraftingInventory != null && te.currentCraftingInventory.getCraftingStage() > 1000) {
            return;
        }
        if (te.func_70301_a(0) != null) {
            GlStateManager.func_179094_E();
            final EnumFacing facing = EnumFacing.func_82600_a((int)te.facing.value);
            GlStateManager.func_179137_b(x + 0.5 + facing.func_82601_c() * 0.45, y + 0.5 + facing.func_96559_d() * 0.45, z + 0.5 + facing.func_82599_e() * 0.45);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            if (facing.func_176740_k() == EnumFacing.Axis.Y) {
                if (facing == EnumFacing.DOWN) {
                    GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                }
            }
            else {
                GlStateManager.func_179114_b(90.0f, (float)facing.func_82599_e(), 0.0f, (float)(facing.func_82601_c() * -1));
            }
            GlStateManager.func_179114_b((ClientEventHandler.elapsedTicks + partialTicks) * 0.8f, 0.0f, -1.0f, 0.0f);
            this.renderItem(te.func_70301_a(0));
            GlStateManager.func_179121_F();
        }
    }
}
