// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.flight;

import com.google.common.collect.ImmutableMap;
import net.minecraft.world.gen.NoiseGeneratorSimplex;
import net.minecraft.util.math.Vec3d;
import me.paulf.wings.util.Mth;

public final class AnimatorAvian implements Animator
{
    private static final int LAND_TRANSITION_DURATION = 2;
    private static final int GLIDE_TRANSITION_DURATION = 60;
    private static final int IDLE_TRANSITION_DURATION = 18;
    private static final int LIFT_TRANSITION_DURATION = 20;
    private static final int FALL_TRANSITION_DURATION = 8;
    private final Movement restPosition;
    private Movement movement;
    private float prevFlapCycle;
    private float flapCycle;
    
    public AnimatorAvian() {
        this.restPosition = new RestPosition();
        this.movement = new IdleMovement();
    }
    
    private void beginMovement(final Movement movement, final int transitionDuration) {
        this.setMovement(new Transition(this.movement, movement, transitionDuration));
    }
    
    private void setMovement(final Movement movement) {
        this.movement.onEnd();
        this.movement = movement;
    }
    
    private void flap(final float amount) {
        this.flapCycle += amount;
    }
    
    private float getFlapTime(final float delta) {
        return Mth.lerp(this.prevFlapCycle, this.flapCycle, delta);
    }
    
    @Override
    public void beginLand() {
        this.beginMovement(new LandMovement(), 2);
    }
    
    @Override
    public void beginGlide() {
        this.beginMovement(new GlideMovement(), 60);
    }
    
    @Override
    public void beginIdle() {
        this.beginMovement(new IdleMovement(), 18);
    }
    
    @Override
    public void beginLift() {
        this.beginMovement(new LiftMovement(), 20);
    }
    
    @Override
    public void beginFall() {
        this.beginMovement(new FallMovement(), 8);
    }
    
    public Vec3d getWingRotation(final int index, final float delta) {
        return this.movement.getWingRotation(index, delta);
    }
    
    public Vec3d getFeatherRotation(final int index, final float delta) {
        return this.movement.getFeatherRotation(index, delta);
    }
    
    @Override
    public void update() {
        this.prevFlapCycle = this.flapCycle;
        this.flap(this.movement.update());
    }
    
    private float getWeight(final int index) {
        return Math.min(Math.abs(index - 1), 2) / 2.0f;
    }
    
    private interface Movement
    {
        Vec3d getWingRotation(final int p0, final float p1);
        
        Vec3d getFeatherRotation(final int p0, final float p1);
        
        float update();
        
        default void onEnd() {
        }
    }
    
    private final class RestPosition implements Movement
    {
        private final WingPose wing;
        private final WingPose feather;
        
        private RestPosition() {
            this.wing = builder().with(0, 0.0, -23.5, -16.0).with(1, 0.0, 13.0, 29.0).with(2, 0.0, 12.0, -28.0).with(3, 0.0, 4.0, 18.3).build();
            this.feather = builder().with(0, 0.0, 0.0, 23.48).build();
        }
        
        @Override
        public Vec3d getWingRotation(final int index, final float delta) {
            return this.wing.get(index);
        }
        
        @Override
        public Vec3d getFeatherRotation(final int index, final float delta) {
            return this.feather.get(index);
        }
        
        @Override
        public float update() {
            return 0.0f;
        }
    }
    
    private final class LandMovement implements Movement
    {
        @Override
        public Vec3d getWingRotation(final int index, final float delta) {
            final float pos = AnimatorAvian.this.getWeight(index + 1);
            final float time = AnimatorAvian.this.getFlapTime(delta);
            final float cycle = time - pos * 1.2f;
            final double x = (Math.sin(cycle + 1.5707963705062866) - 1.0) / 2.0 * 20.0 + (1.0 - pos) * 50.0;
            final double y = (Math.sin(cycle) * 20.0 + (1.0 - pos) * 14.0) * (1.0 - pos * (Math.min(Math.sin(cycle + 3.1415927f), 0.0) / 2.0 + 1.0) * Math.sin(time));
            return AnimatorAvian.this.restPosition.getWingRotation(index, delta).func_72441_c(x, y, 4.0);
        }
        
        @Override
        public Vec3d getFeatherRotation(final int index, final float delta) {
            return AnimatorAvian.this.restPosition.getFeatherRotation(index, delta);
        }
        
        @Override
        public float update() {
            return 0.67f;
        }
    }
    
    private final class GlideMovement implements Movement
    {
        private final NoiseGeneratorSimplex noise;
        private int time;
        
        private GlideMovement() {
            this.noise = new NoiseGeneratorSimplex();
        }
        
        @Override
        public Vec3d getWingRotation(final int index, final float delta) {
            final float pos = AnimatorAvian.this.getWeight(index);
            final float time = AnimatorAvian.this.getFlapTime(delta);
            final double y = (Math.sin(time) * 5.0 - 14.0) * pos;
            return AnimatorAvian.this.restPosition.getWingRotation(index, delta).func_72441_c(0.0, y, 0.0);
        }
        
        @Override
        public Vec3d getFeatherRotation(final int index, final float delta) {
            final double x = this.noise.func_151605_a((this.time + delta) * 0.17, index * 0.13) * 1.25;
            return AnimatorAvian.this.restPosition.getFeatherRotation(index, delta).func_72441_c(x, 0.0, 0.0);
        }
        
        @Override
        public float update() {
            ++this.time;
            return 0.045f;
        }
    }
    
    private final class IdleMovement implements Movement
    {
        private final WingPose wing;
        private final WingPose feather;
        
        private IdleMovement() {
            this.wing = builder().with(0, 40.0, -60.0, -50.0).with(1, 72.0, 10.0, 100.0).with(2, 0.0, -10.0, -120.0).with(3, 10.0, 0.0, 100.0).build();
            this.feather = builder().with(0, 10.0, 20.0, 23.48).with(1, 0.0, 20.0, -70.0).with(2, 0.0, 10.0, 40.0).with(3, -20.0, 0.0, 20.0).build();
        }
        
        @Override
        public Vec3d getWingRotation(final int index, final float delta) {
            final float pos = AnimatorAvian.this.getWeight(index);
            final float time = AnimatorAvian.this.getFlapTime(delta);
            return this.wing.get(index).func_72441_c(0.0, Math.sin(time) * 3.0 * pos, 0.0);
        }
        
        @Override
        public Vec3d getFeatherRotation(final int index, final float delta) {
            final float pos = AnimatorAvian.this.getWeight(index);
            final float time = AnimatorAvian.this.getFlapTime(delta);
            return this.feather.get(index).func_72441_c(0.0, -Math.sin(time) * 5.0 * pos, 0.0);
        }
        
        @Override
        public float update() {
            return 0.035f;
        }
    }
    
    private final class LiftMovement implements Movement
    {
        private final int beginDuration = 100;
        private int beginTime;
        
        @Override
        public Vec3d getWingRotation(final int index, final float delta) {
            final float pos = AnimatorAvian.this.getWeight(index);
            final float time = AnimatorAvian.this.getFlapTime(delta);
            final float cycle = time - pos * 1.2f;
            final double x = (Math.sin(cycle + 1.5707963705062866) - 1.0) / 2.0 * 16.0 + 8.0;
            final double y = (Math.sin(cycle) * 26.0 + 12.0) * (1.0 - pos * (Math.min(Math.sin(cycle + 3.1415927f), 0.0) / 2.0 + 1.0) * Math.sin(time));
            return AnimatorAvian.this.restPosition.getWingRotation(index, delta).func_72441_c(x, y, 0.0);
        }
        
        @Override
        public Vec3d getFeatherRotation(final int index, final float delta) {
            return AnimatorAvian.this.restPosition.getFeatherRotation(index, delta);
        }
        
        @Override
        public float update() {
            final float a = 0.375f;
            final float b = 0.225f;
            final float n = (float)this.beginTime;
            this.getClass();
            final float flap = Mth.lerp(a, b, n / 100.0f);
            final int beginTime = this.beginTime;
            this.getClass();
            if (beginTime < 100) {
                ++this.beginTime;
            }
            return flap;
        }
    }
    
    private final class FallMovement implements Movement
    {
        private final NoiseGeneratorSimplex noise;
        private final WingPose wing;
        private int time;
        
        private FallMovement() {
            this.noise = new NoiseGeneratorSimplex();
            this.wing = builder().with(0, 30.0, -23.0, -50.0).with(1, -10.0, 5.0, -10.0).with(2, -30.0, -20.0, -20.0).with(3, -20.0, 0.0, 20.0).build();
        }
        
        @Override
        public Vec3d getWingRotation(final int index, final float delta) {
            final double n = this.noise.func_151605_a((this.time + delta) * 0.18, index * 0.13) * 0.92 * (index + 1);
            return this.wing.get(index).func_72441_c(n, 0.0, n);
        }
        
        @Override
        public Vec3d getFeatherRotation(final int index, final float delta) {
            final double n = this.noise.func_151605_a((this.time + delta) * 0.2, index * 0.13) * 1.75;
            return new Vec3d(-n, n * 4.0, 0.0);
        }
        
        @Override
        public float update() {
            ++this.time;
            return 0.0f;
        }
    }
    
    private final class Transition implements Movement
    {
        private final Movement start;
        private final Movement end;
        private final int duration;
        private int lastTime;
        private int time;
        private boolean isActive;
        
        private Transition(final Movement start, final Movement end, final int duration) {
            this.isActive = true;
            this.start = start;
            this.end = end;
            this.duration = duration;
        }
        
        @Override
        public Vec3d getWingRotation(final int index, final float delta) {
            return this.lerpRotation(index, delta, Movement::getWingRotation);
        }
        
        @Override
        public Vec3d getFeatherRotation(final int index, final float delta) {
            return this.lerpRotation(index, delta, Movement::getFeatherRotation);
        }
        
        private Vec3d lerpRotation(final int index, final float delta, final RotationGetter getter) {
            final Vec3d startRot = getter.get(this.start, index, delta);
            final Vec3d endRot = getter.get(this.end, index, delta);
            final float t = Mth.easeInOut(Mth.lerp((float)this.lastTime, (float)this.time, delta) / this.duration);
            return new Vec3d(Mth.lerpDegrees(startRot.field_72450_a, endRot.field_72450_a, t), Mth.lerpDegrees(startRot.field_72448_b, endRot.field_72448_b, t), Mth.lerpDegrees(startRot.field_72449_c, endRot.field_72449_c, t));
        }
        
        @Override
        public float update() {
            this.lastTime = this.time;
            final float flapStart = this.start.update();
            final float flapEnd = this.end.update();
            final float flap = Mth.lerp(flapStart, flapEnd, this.time / (float)this.duration);
            if (this.time < this.duration) {
                ++this.time;
            }
            else if (this.isActive) {
                AnimatorAvian.this.setMovement(this.end);
            }
            return flap;
        }
        
        @Override
        public void onEnd() {
            this.isActive = false;
        }
    }
    
    private static final class WingPose
    {
        private final ImmutableMap<Integer, Vec3d> rotations;
        
        private WingPose(final ImmutableMap<Integer, Vec3d> rotations) {
            this.rotations = rotations;
        }
        
        public Vec3d get(final int index) {
            return (Vec3d)this.rotations.getOrDefault((Object)index, (Object)Vec3d.field_186680_a);
        }
        
        private static Builder builder() {
            return new Builder();
        }
        
        private static final class Builder
        {
            private final ImmutableMap.Builder<Integer, Vec3d> rotations;
            
            private Builder() {
                this.rotations = (ImmutableMap.Builder<Integer, Vec3d>)ImmutableMap.builder();
            }
            
            private Builder with(final int index, final double x, final double y, final double z) {
                this.rotations.put((Object)index, (Object)new Vec3d(x, y, z));
                return this;
            }
            
            private WingPose build() {
                return new WingPose(this.rotations.build());
            }
        }
    }
    
    @FunctionalInterface
    private interface RotationGetter
    {
        Vec3d get(final Movement p0, final int p1, final float p2);
    }
}
