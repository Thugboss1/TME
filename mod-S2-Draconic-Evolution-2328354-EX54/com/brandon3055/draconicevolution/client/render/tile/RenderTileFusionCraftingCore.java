// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.client.render.effect.EffectTrackerFusionCrafting;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.MinecraftForgeClient;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileFusionCraftingCore extends TESRBase<TileFusionCraftingCore>
{
    public void render(final TileFusionCraftingCore te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        if (MinecraftForgeClient.getRenderPass() == 0) {
            final ItemStack stack = te.getStackInCore(1).func_190926_b() ? te.getStackInCore(0) : te.getStackInCore(1);
            if (!stack.func_190926_b()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
                GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
                GlStateManager.func_179114_b((ClientEventHandler.elapsedTicks + partialTicks) * 0.8f, 0.0f, -1.0f, 0.0f);
                this.renderItem(stack);
                GlStateManager.func_179121_F();
            }
        }
        else {
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            if (player == null) {
                return;
            }
            EffectTrackerFusionCrafting.interpPosX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
            EffectTrackerFusionCrafting.interpPosY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
            EffectTrackerFusionCrafting.interpPosZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
            te.renderEffects(partialTicks);
        }
    }
}
