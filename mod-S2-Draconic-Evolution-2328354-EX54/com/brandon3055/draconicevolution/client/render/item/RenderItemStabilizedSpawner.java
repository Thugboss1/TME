// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.item;

import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileStabilizedSpawner;
import java.util.List;
import com.brandon3055.brandonscore.utils.ModelUtils;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import com.brandon3055.brandonscore.client.render.TESRBase;
import net.minecraft.client.renderer.OpenGlHelper;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.blocks.tileentity.TileStabilizedSpawner;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.model.ModelRegistryHelper;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.registry.IRegistry;
import java.util.function.Function;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemStabilizedSpawner implements IItemRenderer
{
    private static ItemStack[] CORE_RENDER_ITEMS;
    private IBakedModel baseModel;
    
    public RenderItemStabilizedSpawner(final Function<IRegistry<ModelResourceLocation, IBakedModel>, IBakedModel> getter) {
        ModelRegistryHelper.registerPreBakeCallback(modelRegistry -> this.baseModel = getter.apply(modelRegistry));
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    public void renderItem(final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        Entity entity = null;
        TileStabilizedSpawner.SpawnerTier tier = TileStabilizedSpawner.SpawnerTier.BASIC;
        if (stack.func_77942_o() && stack.func_190925_c("BCTileData").func_150297_b("BCManagedData", 10)) {
            final NBTTagCompound dataTag = stack.func_190925_c("BCTileData").func_74775_l("BCManagedData");
            final int tierIndex = dataTag.func_74771_c("spawnerTier");
            if (tierIndex >= 0 && tierIndex < TileStabilizedSpawner.SpawnerTier.values().length) {
                tier = TileStabilizedSpawner.SpawnerTier.values()[tierIndex];
            }
            final String mobID = dataTag.func_74775_l("mobSoul").func_74775_l("tag").func_74779_i("EntityName");
            entity = (mobID.isEmpty() ? null : DEFeatures.mobSoul.getRenderEntity(mobID));
        }
        Minecraft.func_71410_x().func_175599_af().func_191965_a(this.baseModel, -1);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.5f, 0.0f, 0.5f);
        if (entity != null) {
            GlStateManager.func_179094_E();
            float f = 0.53125f;
            final float f2 = Math.max(entity.field_70130_N, entity.field_70131_O);
            if (f2 > 1.0) {
                f /= f2;
            }
            final float partialTicks = Minecraft.func_71410_x().func_184121_ak();
            GlStateManager.func_179109_b(0.0f, 0.4f, 0.0f);
            GlStateManager.func_179114_b((ClientEventHandler.elapsedTicks + partialTicks) * 10.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -0.2f, 0.0f);
            GlStateManager.func_179114_b(-30.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(f, f, f);
            entity.func_70012_b(0.0, 0.0, 0.0, 0.0f, 0.0f);
            Minecraft.func_71410_x().func_175598_ae().func_188391_a(entity, 0.0, 0.0, 0.0, 0.0f, partialTicks, false);
            GlStateManager.func_179121_F();
            if (transformType != ItemCameraTransforms.TransformType.GROUND) {
                GlStateManager.func_179091_B();
                GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
                GlStateManager.func_179090_x();
                GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
                GlStateManager.func_179140_f();
            }
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        }
        final ItemStack core = RenderItemStabilizedSpawner.CORE_RENDER_ITEMS[tier.ordinal()];
        final IBakedModel bakedModel = TESRBase.getStackModel(core);
        final List<BakedQuad> quads = bakedModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L);
        GlStateManager.func_179137_b(-0.25, 1.225, -0.25);
        GlStateManager.func_179139_a(0.5, 0.5, 0.5);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        final float lastBrightnessX = OpenGlHelper.lastBrightnessX;
        final float lastBrightnessY = OpenGlHelper.lastBrightnessY;
        TextureUtils.bindBlockTexture();
        ModelUtils.renderQuads((List)quads);
        GlStateManager.func_179140_f();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 200.0f, 200.0f);
        RenderTileStabilizedSpawner.renderEffect(quads);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lastBrightnessX, lastBrightnessY);
        GlStateManager.func_179145_e();
        GlStateManager.func_179137_b(0.0, 0.0, 1.9);
        ModelUtils.renderQuads((List)quads);
        GlStateManager.func_179140_f();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 200.0f, 200.0f);
        RenderTileStabilizedSpawner.renderEffect(quads);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lastBrightnessX, lastBrightnessY);
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
    
    static {
        RenderItemStabilizedSpawner.CORE_RENDER_ITEMS = new ItemStack[] { new ItemStack((Item)DEFeatures.draconicCore), new ItemStack((Item)DEFeatures.wyvernCore), new ItemStack((Item)DEFeatures.awakenedCore), new ItemStack((Item)DEFeatures.chaoticCore) };
    }
}
