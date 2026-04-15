// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render;

import net.minecraft.entity.EntityLivingBase;
import java.util.Map;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import de.teamlapen.vampirism.util.IPlayerFace;
import net.minecraft.entity.EntityCreature;

@SideOnly(Side.CLIENT)
public class LayerPlayerFaceOverlay<T extends EntityCreature & IPlayerFace> implements LayerRenderer<T>
{
    private final RenderBiped<T> renderBiped;
    
    public LayerPlayerFaceOverlay(final RenderBiped<T> renderBiped) {
        this.renderBiped = renderBiped;
    }
    
    public void doRenderLayer(final T entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        ResourceLocation loc = DefaultPlayerSkin.func_177335_a();
        final GameProfile prof = entitylivingbaseIn.getPlayerFaceProfile();
        if (prof != null) {
            final Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> map = Minecraft.func_71410_x().func_152342_ad().func_152788_a(prof);
            if (map.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                loc = Minecraft.func_71410_x().func_152342_ad().func_152792_a((MinecraftProfileTexture)map.get(MinecraftProfileTexture.Type.SKIN), MinecraftProfileTexture.Type.SKIN);
            }
        }
        this.renderBiped.func_110776_a(loc);
        GlStateManager.func_179094_E();
        if (entitylivingbaseIn.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        GlStateManager.func_187408_a(GlStateManager.Profile.PLAYER_SKIN);
        ((ModelBiped)this.renderBiped.func_177087_b()).field_78116_c.func_78785_a(scale);
        ((ModelBiped)this.renderBiped.func_177087_b()).field_178720_f.func_78785_a(scale);
        GlStateManager.func_179121_F();
    }
    
    public boolean func_177142_b() {
        return true;
    }
}
