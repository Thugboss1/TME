// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model.layer;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.init.MobEffects;
import baubles.common.Config;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public abstract class LayerBauble implements LayerRenderer<EntityPlayer>
{
    protected final RenderPlayer renderPlayer;
    protected ModelPlayer model;
    
    public LayerBauble(final RenderPlayer renderPlayer) {
        this(renderPlayer, new ModelPlayer(0.5f, false));
    }
    
    public LayerBauble(final RenderPlayer renderPlayer, final ModelPlayer model) {
        this.renderPlayer = renderPlayer;
        (this.model = model).func_178719_a(false);
    }
    
    public final void doRenderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (!Config.renderBaubles || player.func_70660_b(MobEffects.field_76441_p) != null) {
            return;
        }
        GlStateManager.func_179145_e();
        GlStateManager.func_179091_B();
        this.model.func_178686_a((ModelBase)this.renderPlayer.func_177087_b());
        this.model.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, (Entity)player);
        GlStateManager.func_179094_E();
        this.renderLayer(player, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
        GlStateManager.func_179121_F();
    }
    
    protected abstract void renderLayer(@Nonnull final EntityPlayer p0, final float p1, final float p2, final float p3, final float p4, final float p5, final float p6, final float p7);
    
    public boolean func_177142_b() {
        return false;
    }
}
