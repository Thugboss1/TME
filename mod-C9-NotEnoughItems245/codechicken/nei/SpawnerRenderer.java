// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.world.World;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import codechicken.lib.util.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.render.item.IItemRenderer;

public class SpawnerRenderer implements IItemRenderer
{
    public static void load(final ItemMobSpawner item) {
        ModelRegistryHelper.registerItemRenderer((Item)item, (IItemRenderer)new SpawnerRenderer());
    }
    
    public void renderItem(final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        int meta = stack.func_77952_i();
        if (meta == 0) {
            meta = ItemMobSpawner.idPig;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final World world = (World)mc.field_71441_e;
        final IBakedModel baseModel = mc.func_175599_af().func_175037_a().func_178083_a().func_174953_a(new ModelResourceLocation("mob_spawner"));
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
        mc.func_175599_af().func_180454_a(stack, baseModel);
        GlStateManager.func_179121_F();
        try {
            final Entity entity = (Entity)ItemMobSpawner.getEntity(meta);
            entity.func_70029_a(world);
            final float scale = 0.6f / Math.max(entity.field_70131_O, entity.field_70130_N);
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.5, 0.4, 0.5);
            GlStateManager.func_179114_b((float)(ClientUtils.getRenderTime() * 10.0), 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179137_b(0.0, -0.4, 0.0);
            GlStateManager.func_179152_a(scale, scale, scale);
            entity.func_70012_b(0.0, 0.0, 0.0, 0.0f, 0.0f);
            mc.func_175598_ae().func_188391_a(entity, 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
            GlStateManager.func_179140_f();
            GlStateManager.func_179121_F();
            GlStateManager.func_179091_B();
            OpenGlHelper.func_77473_a(OpenGlHelper.field_77476_b);
            GlStateManager.func_179090_x();
            OpenGlHelper.func_77473_a(OpenGlHelper.field_77478_a);
        }
        catch (final Exception e) {
            if (Tessellator.func_178181_a().func_178180_c().field_179010_r) {
                Tessellator.func_178181_a().func_78381_a();
            }
        }
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return true;
    }
}
