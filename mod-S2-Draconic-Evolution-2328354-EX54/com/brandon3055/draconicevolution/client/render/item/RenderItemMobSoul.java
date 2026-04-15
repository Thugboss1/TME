// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.item;

import java.util.HashSet;
import net.minecraft.client.renderer.entity.RenderManager;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.entity.EntityList;
import com.brandon3055.draconicevolution.items.MobSoul;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.entity.Entity;
import java.util.Set;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemMobSoul implements IItemRenderer
{
    private static Set<Entity> brokenMobs;
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_ITEM;
    }
    
    public void renderItem(final ItemStack item, final ItemCameraTransforms.TransformType transformType) {
        final Entity mob = DEFeatures.mobSoul.getRenderEntity(item);
        if (RenderItemMobSoul.brokenMobs.contains(mob)) {
            return;
        }
        try {
            GlStateManager.func_179094_E();
            final float scale = 0.6f / Math.max(mob.field_70130_N, mob.field_70131_O);
            GlStateManager.func_179137_b(0.5, 0.175, 0.5);
            GlStateManager.func_179152_a(scale, scale, scale);
            if (transformType != ItemCameraTransforms.TransformType.GROUND && transformType != ItemCameraTransforms.TransformType.FIXED) {
                GlStateManager.func_179114_b((float)Math.sin((ClientEventHandler.elapsedTicks + Minecraft.func_71410_x().func_184121_ak()) / 50.0f) * 15.0f, 1.0f, 0.0f, -0.5f);
                GlStateManager.func_179114_b((ClientEventHandler.elapsedTicks + Minecraft.func_71410_x().func_184121_ak()) * 3.0f, 0.0f, 1.0f, 0.0f);
            }
            final RenderManager rendermanager = Minecraft.func_71410_x().func_175598_ae();
            rendermanager.func_188391_a(mob, 0.0, 0.0, 0.0, 0.0f, 1.0f, false);
            if (transformType != ItemCameraTransforms.TransformType.GROUND && transformType != ItemCameraTransforms.TransformType.FIXED) {
                GlStateManager.func_179091_B();
                GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
                GlStateManager.func_179090_x();
                GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
                GlStateManager.func_179140_f();
            }
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_179121_F();
        }
        catch (final Throwable e) {
            if (MobSoul.randomDisplayList != null) {
                MobSoul.randomDisplayList.remove(EntityList.func_75621_b(mob));
            }
            else {
                RenderItemMobSoul.brokenMobs.add(mob);
                LogHelper.error((Object)("Error rendering mob soul! " + mob));
                e.printStackTrace();
            }
        }
    }
    
    static {
        RenderItemMobSoul.brokenMobs = new HashSet<Entity>();
    }
}
