// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.internal.items.ICustomEnchantColorItem;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.zeitheron.hammercore.client.render.item.IItemRender;
import com.zeitheron.hammercore.client.render.item.ItemRenderingHandler;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.api.items.IRenderAwareItem;
import com.zeitheron.hammercore.client.render.shader.GlShaderStack;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.item.Item;
import java.util.Map;

public class ItemColorHelper
{
    public static final int DEFAULT_GLINT_COLOR = -8372020;
    public static final Map<Item, List<IEnchantmentColorManager>> managers;
    static ItemStack target;
    
    public static void addManager(final IEnchantmentColorManager mgr, final Iterable<Item> its) {
        for (final Item it : its) {
            addManager(it, mgr);
        }
    }
    
    public static void addManager(final IEnchantmentColorManager mgr, final Item... its) {
        for (final Item it : its) {
            addManager(it, mgr);
        }
    }
    
    public static void addManager(final Item it, final IEnchantmentColorManager mgr) {
        List<IEnchantmentColorManager> mgrs = ItemColorHelper.managers.get(it);
        if (mgrs == null) {
            ItemColorHelper.managers.put(it, mgrs = new ArrayList<IEnchantmentColorManager>());
        }
        mgrs.add(mgr);
    }
    
    public static void renderItemModelIntoGUIPre(final ItemStack stack, final int x, final int y, final IBakedModel bakedmodel) {
        GlShaderStack.glsPushShader();
        final IRenderAwareItem bruh;
        if ((bruh = IRenderAwareItem.get(stack)) != null) {
            bruh.preRenderInGUI(stack, x, y, bakedmodel);
        }
        final TextureManager txmgr = Minecraft.func_71410_x().func_110434_K();
        GlStateManager.func_179094_E();
        txmgr.func_110577_a(TextureMap.field_110575_b);
        txmgr.func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        GlStateManager.func_179091_B();
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179109_b((float)x, (float)y, 450.0f);
        if (!stack.func_190926_b()) {
            for (final IItemRender render : ItemRenderingHandler.INSTANCE.getRenderHooks(stack.func_77973_b())) {
                if (render != null) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    render.renderItem(stack, bakedmodel, ItemCameraTransforms.TransformType.GUI);
                    GlStateManager.func_179121_F();
                }
            }
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
        txmgr.func_110577_a(TextureMap.field_110575_b);
        txmgr.func_110581_b(TextureMap.field_110575_b).func_174935_a();
    }
    
    public static void renderItemModelIntoGUIPost(final ItemStack stack, final int x, final int y, final IBakedModel bakedmodel) {
        final IRenderAwareItem bruh;
        if ((bruh = IRenderAwareItem.get(stack)) != null) {
            bruh.postRenderInGUI(stack, x, y, bakedmodel);
        }
        GlShaderStack.glsPopShader();
    }
    
    public static void renderItemModel(final ItemStack stack, final IBakedModel bakedmodel, final ItemCameraTransforms.TransformType transform) {
        if (!stack.func_190926_b()) {
            for (final IItemRender render : ItemRenderingHandler.INSTANCE.getRenderHooks(stack.func_77973_b())) {
                if (render != null) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179091_B();
                    render.renderItem(stack, bakedmodel, transform);
                    GlStateManager.func_179121_F();
                }
            }
        }
    }
    
    public static void setTargetStackAndHandleRender(final ItemStack stack) {
        ItemColorHelper.target = stack;
        if (!stack.func_190926_b()) {
            for (final IItemRender render : ItemRenderingHandler.INSTANCE.getRenderHooks(stack.func_77973_b())) {
                if (render != null) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179091_B();
                    render.renderItem(stack);
                    GlStateManager.func_179121_F();
                }
            }
        }
    }
    
    public static int getCustomColor(final int prev) {
        if (!(ItemColorHelper.target.func_77973_b() instanceof ICustomEnchantColorItem)) {
            try {
                final Class<?> ColorRunes = Class.forName("vazkii.quark.misc.feature.ColorRunes");
                ColorRunes.getMethod("setTargetStack", ItemStack.class).invoke(null, ItemColorHelper.target);
                final int col = (int)ColorRunes.getDeclaredMethod("getColor", Integer.TYPE).invoke(null, -8372020);
                if (col != -8372020) {
                    return col;
                }
            }
            catch (final Throwable t) {}
        }
        return getColorFromStack(ItemColorHelper.target, prev);
    }
    
    public static int getColorFromStack(final ItemStack stack, final int prev) {
        if (stack.func_190926_b()) {
            return prev;
        }
        int retColor = prev;
        boolean truncate = true;
        if (stack.func_77973_b() instanceof ICustomEnchantColorItem) {
            final int color = ((ICustomEnchantColorItem)stack.func_77973_b()).getEnchantEffectColor(stack);
            truncate = ((ICustomEnchantColorItem)stack.func_77973_b()).shouldTruncateColorBrightness(stack);
            retColor = (0xFF000000 | color);
        }
        final List<IEnchantmentColorManager> mgrs = ItemColorHelper.managers.get(stack.func_77973_b());
        if (mgrs != null) {
            final int s = mgrs.size();
            if (s > 0) {
                for (int i = 0; i < s; ++i) {
                    final IEnchantmentColorManager m = mgrs.get(i);
                    if (m != null && m.applies(stack)) {
                        retColor = m.apply(stack, retColor);
                    }
                }
            }
        }
        if (stack.func_77942_o()) {
            final NBTTagCompound nbt = stack.func_77978_p();
            if (nbt.func_150297_b("HCCustomEnch", 8)) {
                try {
                    retColor = Integer.parseInt(nbt.func_74779_i("HCCustomEnch"), 16);
                }
                catch (final Throwable t2) {}
            }
        }
        if (truncate) {
            int r = retColor >> 16 & 0xFF;
            int g = retColor >> 8 & 0xFF;
            int b = retColor & 0xFF;
            final int t = r + g + b;
            if (t > 396) {
                final float mul = 396.0f / t;
                r *= (int)mul;
                g *= (int)mul;
                b *= (int)mul;
                retColor = -16777216 + (r << 16) + (g << 8) + b;
            }
        }
        return retColor;
    }
    
    static {
        managers = new HashMap<Item, List<IEnchantmentColorManager>>();
    }
}
