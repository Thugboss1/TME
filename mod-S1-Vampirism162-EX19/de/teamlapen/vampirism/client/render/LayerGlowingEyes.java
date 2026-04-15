// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render;

import de.teamlapen.lib.lib.client.render.RenderUtil;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;

@SideOnly(Side.CLIENT)
public class LayerGlowingEyes<T extends EntityLivingBase> implements LayerRenderer<T>
{
    private final ResourceLocation RESOURCE_LOCATION;
    private final RenderLivingBase<T> render;
    private float brightness;
    
    public LayerGlowingEyes(final RenderLivingBase<T> render, final ResourceLocation eyes) {
        this.brightness = 120.0f;
        this.render = render;
        this.RESOURCE_LOCATION = eyes;
    }
    
    public void func_177141_a(@Nonnull final T entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        RenderUtil.renderGlowing(this.render, this.RESOURCE_LOCATION, this.brightness, entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
    }
    
    public LayerGlowingEyes<T> setBrightness(final float brightness) {
        this.brightness = brightness;
        return this;
    }
    
    public boolean func_177142_b() {
        return false;
    }
}
