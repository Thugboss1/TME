// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.flight;

import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.server.apparatus.FlightApparatuses;
import me.paulf.wings.client.flight.state.StateIdle;
import me.paulf.wings.client.flight.state.State;
import me.paulf.wings.client.apparatus.WingForm;
import net.minecraft.item.Item;
import me.paulf.wings.util.function.FloatConsumer;
import me.paulf.wings.client.apparatus.FlightApparatusView;
import me.paulf.wings.client.apparatus.FlightApparatusViews;
import net.minecraft.item.ItemStack;
import me.paulf.wings.util.Mth;
import java.util.function.Consumer;
import net.minecraft.init.Items;
import me.paulf.wings.util.SmoothingFunction;
import net.minecraft.entity.player.EntityPlayer;
import me.paulf.wings.server.flight.Flight;

public final class FlightViewDefault implements FlightView
{
    private final Flight flight;
    private final WingState absentAnimator;
    private final EntityPlayer player;
    private final SmoothingFunction eyeHeightFunc;
    private WingState animator;
    
    public FlightViewDefault(final EntityPlayer player, final Flight flight) {
        this.absentAnimator = new WingState(Items.field_190931_a, (Strategy)new Strategy() {
            @Override
            public void update(final EntityPlayer player) {
            }
            
            @Override
            public void ifFormPresent(final Consumer<FormRenderer> consumer) {
            }
        });
        this.eyeHeightFunc = SmoothingFunction.create(t -> Mth.easeOutCirc(Mth.easeInOut(t)));
        this.animator = this.absentAnimator;
        this.player = player;
        this.flight = flight;
    }
    
    @Override
    public void ifFormPresent(final Consumer<FormRenderer> consumer) {
        this.animator.ifFormPresent(consumer);
    }
    
    @Override
    public void tick(final ItemStack wings) {
        if (!wings.func_190926_b()) {
            final FlightApparatusView view = FlightApparatusViews.get(wings);
            if (view == null) {
                this.animator = this.animator.next();
            }
            else {
                this.animator = this.animator.next(wings, view);
            }
            this.animator.update(this.player);
        }
    }
    
    @Override
    public void tickEyeHeight(final float value, final float delta, final FloatConsumer valueOut) {
        this.eyeHeightFunc.accept(this.flight.getFlyingAmount(delta), SmoothingFunction.Sign.valueOf(this.flight.isFlying()), value, valueOut);
    }
    
    private final class WingState
    {
        private final Item item;
        private final Strategy behavior;
        
        private WingState(final Item item, final Strategy behavior) {
            this.item = item;
            this.behavior = behavior;
        }
        
        private WingState next() {
            return FlightViewDefault.this.absentAnimator;
        }
        
        private WingState next(final ItemStack stack, final FlightApparatusView view) {
            final Item item = stack.func_77973_b();
            if (this.item.equals(item)) {
                return this;
            }
            return this.newState(item, view.getForm());
        }
        
        private <T extends Animator> WingState newState(final Item item, final WingForm<T> shape) {
            return new WingState(item, new WingStrategy<Object>(shape));
        }
        
        private void update(final EntityPlayer player) {
            this.behavior.update(player);
        }
        
        private void ifFormPresent(final Consumer<FormRenderer> consumer) {
            this.behavior.ifFormPresent(consumer);
        }
        
        private class WingStrategy<T extends Animator> implements Strategy
        {
            private final WingForm<T> shape;
            private final T animator;
            private State state;
            
            public WingStrategy(final WingForm<T> shape) {
                this.shape = shape;
                this.animator = shape.createAnimator();
                this.state = new StateIdle();
            }
            
            @Override
            public void update(final EntityPlayer player) {
                this.animator.update();
                final State state = this.state.update(FlightViewDefault.this.flight, player.field_70165_t - player.field_70169_q, player.field_70163_u - player.field_70167_r, player.field_70161_v - player.field_70166_s, player, FlightApparatuses.find((EntityLivingBase)player));
                if (!this.state.equals(state)) {
                    state.beginAnimation(this.animator);
                }
                this.state = state;
            }
            
            @Override
            public void ifFormPresent(final Consumer<FormRenderer> consumer) {
                consumer.accept(new FormRenderer() {
                    @Override
                    public ResourceLocation getTexture() {
                        return WingStrategy.this.shape.getTexture();
                    }
                    
                    @Override
                    public void render(final float delta, final float scale) {
                        WingStrategy.this.shape.getModel().render(WingStrategy.this.animator, delta, scale);
                    }
                });
            }
        }
    }
    
    private interface Strategy
    {
        void update(final EntityPlayer p0);
        
        void ifFormPresent(final Consumer<FormRenderer> p0);
    }
}
