// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity.gaia;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import java.util.Map;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.client.ClientProxy;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.Minecraft;
import com.meteor.extrabotany.ExtraBotany;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.EntityLiving;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.meteor.extrabotany.common.entity.gaia.EntityGaiaIII;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderGaiaIII extends RenderBiped<EntityGaiaIII>
{
    private static final ResourceLocation GAIA_TEXTURES;
    
    public RenderGaiaIII(final RenderManager renderManager) {
        super(renderManager, (ModelBiped)new ModelPlayer(0.0f, false), 0.0f);
    }
    
    public void doRender(@Nonnull final EntityGaiaIII dopple, final double par2, final double par4, final double par6, final float par8, final float par9) {
        super.func_76986_a((EntityLiving)dopple, par2, par4, par6, par8, par9);
    }
    
    @Nonnull
    public ResourceLocation getEntityTexture(@Nonnull final EntityGaiaIII entity) {
        ResourceLocation resourceLocation = DefaultPlayerSkin.func_177335_a();
        if (new GameProfile((UUID)null, entity.func_95999_t()) != null) {
            ExtraBotany.proxy.preloadSkin(new GameProfile((UUID)null, entity.func_95999_t()));
            final Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> map = Minecraft.func_71410_x().func_152342_ad().func_152788_a(new GameProfile((UUID)null, entity.func_95999_t()));
            if (map.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                resourceLocation = Minecraft.func_71410_x().func_152342_ad().func_152792_a((MinecraftProfileTexture)map.get(MinecraftProfileTexture.Type.SKIN), MinecraftProfileTexture.Type.SKIN);
            }
        }
        if (resourceLocation != null) {
            return resourceLocation;
        }
        if (ClientProxy.halloween && ConfigHandler.ENABLE_FEATURES) {
            return new ResourceLocation("extrabotany:textures/entity/gaia3_pumpkin.png");
        }
        return RenderGaiaIII.GAIA_TEXTURES;
    }
    
    static {
        GAIA_TEXTURES = new ResourceLocation("extrabotany:textures/entity/gaia3.png");
    }
}
