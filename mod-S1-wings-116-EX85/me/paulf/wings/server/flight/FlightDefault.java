// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.flight;

import net.minecraft.item.Item;
import net.minecraft.nbt.NBTBase;
import java.util.function.Supplier;
import net.minecraft.nbt.NBTTagCompound;
import me.paulf.wings.util.NBTSerializer;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.server.apparatus.FlightApparatuses;
import net.minecraft.entity.player.EntityPlayer;
import me.paulf.wings.util.Mth;
import java.util.function.Consumer;
import me.paulf.wings.server.apparatus.FlightApparatus;
import net.minecraft.init.Items;
import com.google.common.collect.Lists;
import java.util.List;
import me.paulf.wings.util.CubicBezier;

public final class FlightDefault implements Flight
{
    private static final CubicBezier FLY_AMOUNT_CURVE;
    private static final int INITIAL_TIME_FLYING = 0;
    private static final int MAX_TIME_FLYING = 20;
    private static final float MIN_SPEED = 0.03f;
    private static final float MAX_SPEED = 0.0715f;
    private static final float Y_BOOST = 0.05f;
    private static final float FALL_REDUCTION = 0.9f;
    private static final float PITCH_OFFSET = 30.0f;
    private final List<FlyingListener> flyingListeners;
    private final List<SyncListener> syncListeners;
    private final WingState voidState;
    private int prevTimeFlying;
    private int timeFlying;
    private boolean isFlying;
    private WingState state;
    
    public FlightDefault() {
        this.flyingListeners = Lists.newArrayList();
        this.syncListeners = Lists.newArrayList();
        this.voidState = new WingState(Items.field_190931_a, FlightApparatus.FlightState.VOID);
        this.prevTimeFlying = 0;
        this.timeFlying = 0;
        this.state = this.voidState;
    }
    
    @Override
    public void setIsFlying(final boolean isFlying, final PlayerSet players) {
        if (this.isFlying != isFlying) {
            this.isFlying = isFlying;
            this.flyingListeners.forEach(FlyingListener.onChangeUsing(isFlying));
            this.sync(players);
        }
    }
    
    @Override
    public boolean isFlying() {
        return this.isFlying;
    }
    
    @Override
    public void setTimeFlying(final int timeFlying) {
        this.timeFlying = timeFlying;
    }
    
    @Override
    public int getTimeFlying() {
        return this.timeFlying;
    }
    
    @Override
    public float getFlyingAmount(final float delta) {
        return FlightDefault.FLY_AMOUNT_CURVE.eval(Mth.lerp((float)this.getPrevTimeFlying(), (float)this.getTimeFlying(), delta) / 20.0f);
    }
    
    private void setPrevTimeFlying(final int prevTimeFlying) {
        this.prevTimeFlying = prevTimeFlying;
    }
    
    private int getPrevTimeFlying() {
        return this.prevTimeFlying;
    }
    
    @Override
    public void registerFlyingListener(final FlyingListener listener) {
        this.flyingListeners.add(listener);
    }
    
    @Override
    public void registerSyncListener(final SyncListener listener) {
        this.syncListeners.add(listener);
    }
    
    @Override
    public boolean canFly(final EntityPlayer player) {
        final ItemStack stack = FlightApparatuses.find((EntityLivingBase)player);
        final FlightApparatus apparatus = FlightApparatuses.get(stack);
        return apparatus != null && apparatus.isUsable(player, stack);
    }
    
    @Override
    public boolean canLand(final EntityPlayer player, final ItemStack wings) {
        final FlightApparatus apparatus = FlightApparatuses.get(wings);
        return apparatus != null && apparatus.isLandable(player, wings);
    }
    
    private void onWornUpdate(final EntityPlayer player, final ItemStack wings) {
        if (player.func_70613_aW()) {
            if (this.isFlying()) {
                final float speed = (float)MathHelper.func_151238_b(0.029999999329447746, 0.07150000333786011, (double)player.field_191988_bg);
                final float elevationBoost = Mth.transform(Math.abs(player.field_70125_A), 45.0f, 90.0f, 1.0f, 0.0f);
                final float pitch = -Mth.toRadians(player.field_70125_A - 30.0f * elevationBoost);
                final float yaw = -Mth.toRadians(player.field_70177_z) - 3.1415927f;
                final float vxz = -MathHelper.func_76134_b(pitch);
                final float vy = MathHelper.func_76126_a(pitch);
                final float vz = MathHelper.func_76134_b(yaw);
                final float vx = MathHelper.func_76126_a(yaw);
                player.field_70159_w += vx * vxz * speed;
                player.field_70181_x += vy * speed + 0.05000000074505806 * ((player.field_70125_A > 0.0f) ? elevationBoost : 1.0);
                player.field_70179_y += vz * vxz * speed;
            }
            if (this.canLand(player, wings)) {
                if (player.field_70181_x < 0.0) {
                    player.field_70181_x *= 0.8999999761581421;
                }
                player.field_70143_R = 0.0f;
            }
        }
        if (!player.field_70170_p.field_72995_K) {
            final FlightApparatus apparatus = FlightApparatuses.get(wings);
            if (apparatus == null) {
                this.state = this.state.next();
            }
            else if (apparatus.isUsable(player, wings)) {
                (this.state = this.state.next(wings, apparatus)).onUpdate(player, wings);
            }
            else if (this.isFlying()) {
                this.setIsFlying(false, PlayerSet.ofAll());
                this.state = this.state.next();
            }
        }
    }
    
    @Override
    public void tick(final EntityPlayer player, final ItemStack wings) {
        if (!wings.func_190926_b()) {
            this.onWornUpdate(player, wings);
        }
        else if (!player.field_70170_p.field_72995_K && this.isFlying()) {
            this.setIsFlying(false, PlayerSet.ofAll());
        }
        this.setPrevTimeFlying(this.getTimeFlying());
        if (this.isFlying()) {
            if (this.getTimeFlying() < 20) {
                this.setTimeFlying(this.getTimeFlying() + 1);
            }
            else if (player.func_175144_cb() && player.field_70122_E) {
                this.setIsFlying(false, PlayerSet.ofOthers());
            }
        }
        else if (this.getTimeFlying() > 0) {
            this.setTimeFlying(this.getTimeFlying() - 1);
        }
    }
    
    @Override
    public void onFlown(final EntityPlayer player, final ItemStack wings, final Vec3d direction) {
        final FlightApparatus apparatus;
        if (!wings.func_190926_b() && (apparatus = FlightApparatuses.get(wings)) != null) {
            if (this.isFlying()) {
                apparatus.onFlight(player, wings, direction);
            }
            else if (player.field_70181_x < -0.5) {
                apparatus.onLanding(player, wings, direction);
            }
        }
    }
    
    @Override
    public void clone(final Flight other) {
        this.setIsFlying(other.isFlying());
        this.setTimeFlying(other.getTimeFlying());
    }
    
    @Override
    public void sync(final PlayerSet players) {
        this.syncListeners.forEach(SyncListener.onSyncUsing(players));
    }
    
    @Override
    public void serialize(final PacketBuffer buf) {
        buf.writeBoolean(this.isFlying());
        buf.func_150787_b(this.getTimeFlying());
    }
    
    @Override
    public void deserialize(final PacketBuffer buf) {
        this.setIsFlying(buf.readBoolean());
        this.setTimeFlying(buf.func_150792_a());
    }
    
    static {
        FLY_AMOUNT_CURVE = new CubicBezier(0.37f, 0.13f, 0.3f, 1.12f);
    }
    
    public static final class Serializer implements NBTSerializer<FlightDefault, NBTTagCompound>
    {
        private static final String IS_FLYING = "isFlying";
        private static final String TIME_FLYING = "timeFlying";
        private final Supplier<FlightDefault> factory;
        
        public Serializer(final Supplier<FlightDefault> factory) {
            this.factory = factory;
        }
        
        @Override
        public NBTTagCompound serialize(final FlightDefault instance) {
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74757_a("isFlying", instance.isFlying());
            compound.func_74768_a("timeFlying", instance.getTimeFlying());
            return compound;
        }
        
        @Override
        public FlightDefault deserialize(final NBTTagCompound compound) {
            final FlightDefault f = this.factory.get();
            f.setIsFlying(compound.func_74767_n("isFlying"));
            f.setTimeFlying(compound.func_74762_e("timeFlying"));
            return f;
        }
    }
    
    private final class WingState
    {
        private final Item item;
        private final FlightApparatus.FlightState activity;
        
        private WingState(final Item item, final FlightApparatus.FlightState activity) {
            this.item = item;
            this.activity = activity;
        }
        
        private WingState next() {
            return FlightDefault.this.voidState;
        }
        
        private WingState next(final ItemStack stack, final FlightApparatus wf) {
            final Item item = stack.func_77973_b();
            if (this.item.equals(item)) {
                return this;
            }
            return new WingState(item, wf.createState(FlightDefault.this));
        }
        
        private void onUpdate(final EntityPlayer player, final ItemStack stack) {
            this.activity.onUpdate(player, stack);
        }
    }
}
