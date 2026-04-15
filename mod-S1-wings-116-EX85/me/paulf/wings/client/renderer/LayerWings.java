// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.renderer;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import net.minecraft.entity.Entity;
import me.paulf.wings.client.flight.FlightView;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import me.paulf.wings.client.flight.FlightViews;
import me.paulf.wings.server.apparatus.FlightApparatuses;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public final class LayerWings implements LayerRenderer<EntityLivingBase>
{
    private final RenderLivingBase<?> renderer;
    private final TransformFunction transform;
    
    public LayerWings(final RenderLivingBase<?> renderer, final TransformFunction transform) {
        this.renderer = renderer;
        this.transform = transform;
    }
    
    public void func_177141_a(final EntityLivingBase player, final float limbSwing, final float limbSwingAmount, final float delta, final float age, final float yawHead, final float headPitch, final float scale) {
        final ItemStack stack;
        final FlightView flight;
        if (!player.func_82150_aj() && !(stack = FlightApparatuses.find(player)).func_190926_b() && (flight = FlightViews.get(player)) != null) {
            flight.ifFormPresent(form -> {
                this.renderer.func_110776_a(form.getTexture());
                GlStateManager.func_179094_E();
                this.transform.apply(player, scale);
                GlStateManager.func_179089_o();
                form.render(delta, scale);
                if (stack.func_77962_s()) {
                    LayerArmorBase.func_188364_a((RenderLivingBase)this.renderer, player, (ModelBase)new ModelBase() {
                        final /* synthetic */ FlightView.FormRenderer val$form;
                        
                        public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float delta, final float yawHead, final float pitch, final float scale) {
                            this.val$form.render(delta, scale);
                        }
                    }, limbSwing, limbSwingAmount, delta, delta, yawHead, headPitch, scale);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                }
                GlStateManager.func_179129_p();
                GlStateManager.func_179121_F();
            });
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    @FunctionalInterface
    public interface TransformFunction
    {
        void apply(final EntityLivingBase p0, final float p1);
    }
}
