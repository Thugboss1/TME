// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.flight;

import net.minecraft.util.ResourceLocation;
import me.paulf.wings.client.apparatus.WingForm;
import me.paulf.wings.util.function.FloatConsumer;
import me.paulf.wings.client.apparatus.FlightApparatusView;
import net.minecraft.item.ItemStack;
import me.paulf.wings.client.apparatus.FlightApparatusViews;
import me.paulf.wings.server.apparatus.FlightApparatuses;
import net.minecraft.init.Items;
import java.util.function.Consumer;
import net.minecraft.item.Item;
import net.minecraft.entity.EntityLivingBase;

public class FlightViewStatic implements FlightView
{
    private final EntityLivingBase entity;
    private Item item;
    private final Consumer<Consumer<FormRenderer>> emptyState;
    private Consumer<Consumer<FormRenderer>> state;
    
    public FlightViewStatic(final EntityLivingBase entity) {
        this.item = Items.field_190931_a;
        this.emptyState = (consumer -> {});
        this.state = this.emptyState;
        this.entity = entity;
    }
    
    @Override
    public void ifFormPresent(final Consumer<FormRenderer> consumer) {
        final ItemStack stack = FlightApparatuses.find(this.entity);
        if (!this.item.equals(stack.func_77973_b())) {
            this.item = stack.func_77973_b();
            final FlightApparatusView view = FlightApparatusViews.get(stack);
            if (view == null) {
                this.state = this.emptyState;
            }
            else {
                this.state = new PresentState<Object>(view.getForm());
            }
        }
        this.state.accept(consumer);
    }
    
    @Override
    public void tick(final ItemStack wings) {
    }
    
    @Override
    public void tickEyeHeight(final float value, final float delta, final FloatConsumer valueOut) {
    }
    
    private static final class PresentState<T extends Animator> implements FormRenderer, Consumer<Consumer<FormRenderer>>
    {
        final WingForm<T> form;
        final T animator;
        
        PresentState(final WingForm<T> form) {
            this.form = form;
            this.animator = form.createAnimator();
        }
        
        @Override
        public ResourceLocation getTexture() {
            return this.form.getTexture();
        }
        
        @Override
        public void render(final float delta, final float scale) {
            this.form.getModel().render(this.animator, delta, scale);
        }
        
        @Override
        public void accept(final Consumer<FormRenderer> consumer) {
            consumer.accept(this);
        }
    }
}
