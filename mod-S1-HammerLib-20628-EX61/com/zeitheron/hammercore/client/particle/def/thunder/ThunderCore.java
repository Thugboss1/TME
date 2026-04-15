// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle.def.thunder;

import java.util.Comparator;
import java.util.List;
import java.util.Collections;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Random;
import java.util.HashMap;
import java.util.ArrayList;

public class ThunderCore
{
    ArrayList<Segment> segments;
    ThVector3 start;
    ThVector3 end;
    HashMap splitparents;
    public float multiplier;
    public float length;
    public int numsegments0;
    public int increment;
    private int numsplits;
    private boolean finalized;
    private boolean canhittarget;
    private Random rand;
    public long seed;
    public int particleAge;
    public int particleMaxAge;
    private AxisAlignedBB boundingBox;
    private World world;
    public static final float speed = 3.0f;
    public static final int fadetime = 20;
    
    public ThunderCore(final World world, final ThVector3 jammervec, final ThVector3 targetvec, final long seed) {
        this.segments = new ArrayList<Segment>();
        this.splitparents = new HashMap();
        this.canhittarget = true;
        this.world = world;
        this.start = jammervec;
        this.end = targetvec;
        this.seed = seed;
        this.rand = new Random(seed);
        this.numsegments0 = 1;
        this.increment = 1;
        this.length = this.end.copy().sub(this.start).length();
        this.particleMaxAge = 3 + this.rand.nextInt(3) - 1;
        this.multiplier = 1.0f;
        this.particleAge = -(int)(this.length * 3.0f);
        this.boundingBox = new AxisAlignedBB((double)Math.min(this.start.x, this.end.x), (double)Math.min(this.start.y, this.end.y), (double)Math.min(this.start.z, this.end.z), (double)Math.max(this.start.x, this.end.x), (double)Math.max(this.start.y, this.end.y), (double)Math.max(this.start.z, this.end.z)).func_72317_d((double)(this.length / 2.0f), (double)(this.length / 2.0f), (double)(this.length / 2.0f));
        this.segments.add(new Segment(this.start, this.end));
    }
    
    public ThunderCore(final World world, final Entity detonator, final Entity target, final long seed) {
        this(world, new ThVector3(detonator), new ThVector3(target), seed);
    }
    
    public ThunderCore(final World world, final Entity detonator, final Entity target, final long seed, final int speed) {
        this(world, new ThVector3(detonator), new ThVector3(target.field_70165_t, target.field_70163_u + target.func_70047_e() - 0.699999988079071, target.field_70161_v), seed);
        this.increment = speed;
        this.multiplier = 0.4f;
    }
    
    public ThunderCore(final World world, final double x1, final double y1, final double z1, final double x, final double y, final double z, final long seed, final int duration, final float multi, final int speed) {
        this(world, new ThVector3(x1, y1, z1), new ThVector3(x, y, z), seed);
        this.particleMaxAge = duration + this.rand.nextInt(duration) - duration / 2;
        this.multiplier = multi;
        this.increment = speed;
    }
    
    public void setMultiplier(final float m) {
        this.multiplier = m;
    }
    
    public void fractal(final int splits, final float amount, final float splitchance, final float splitlength, final float splitangle) {
        if (this.finalized) {
            return;
        }
        final ArrayList<Segment> oldsegments = this.segments;
        this.segments = new ArrayList<Segment>();
        Segment prev = null;
        for (final Segment segment : oldsegments) {
            prev = segment.prev;
            final ThVector3 subsegment = segment.diff.copy().scale(1.0f / splits);
            final BoltPoint[] newpoints = new BoltPoint[splits + 1];
            final ThVector3 startpoint = segment.startpoint.point;
            newpoints[0] = segment.startpoint;
            newpoints[splits] = segment.endpoint;
            for (int i = 1; i < splits; ++i) {
                final ThVector3 randoff = ThVector3.getPerpendicular(segment.diff).rotate(this.rand.nextFloat() * 360.0f, segment.diff);
                randoff.scale((this.rand.nextFloat() - 0.5f) * amount);
                final ThVector3 basepoint = startpoint.copy().add(subsegment.copy().scale((float)i));
                newpoints[i] = new BoltPoint(basepoint, randoff);
            }
            for (int i = 0; i < splits; ++i) {
                final Segment next = new Segment(newpoints[i], newpoints[i + 1], segment.light, segment.segmentno * splits + i, segment.splitno);
                if ((next.prev = prev) != null) {
                    prev.next = next;
                }
                if (i != 0 && this.rand.nextFloat() < splitchance) {
                    final ThVector3 splitrot = ThVector3.xCrossProduct(next.diff).rotate(this.rand.nextFloat() * 360.0f, next.diff);
                    final ThVector3 diff = next.diff.copy().rotate((this.rand.nextFloat() * 0.66f + 0.33f) * splitangle, splitrot).scale(splitlength);
                    ++this.numsplits;
                    this.splitparents.put(this.numsplits, next.splitno);
                    final Segment split = new Segment(newpoints[i], new BoltPoint(newpoints[i + 1].basepoint, newpoints[i + 1].offsetvec.copy().add(diff)), segment.light / 2.0f, next.segmentno, this.numsplits);
                    split.prev = prev;
                    this.segments.add(split);
                }
                prev = next;
                this.segments.add(next);
            }
            if (segment.next != null) {
                segment.next.prev = prev;
            }
        }
        this.numsegments0 *= splits;
    }
    
    public void defaultFractal() {
        this.fractal(2, this.length * this.multiplier / 8.0f, 0.7f, 0.1f, 45.0f);
        this.fractal(2, this.length * this.multiplier / 12.0f, 0.5f, 0.1f, 50.0f);
        this.fractal(2, this.length * this.multiplier / 17.0f, 0.5f, 0.1f, 55.0f);
        this.fractal(2, this.length * this.multiplier / 23.0f, 0.5f, 0.1f, 60.0f);
        this.fractal(2, this.length * this.multiplier / 30.0f, 0.0f, 0.0f, 0.0f);
        this.fractal(2, this.length * this.multiplier / 34.0f, 0.0f, 0.0f, 0.0f);
        this.fractal(2, this.length * this.multiplier / 40.0f, 0.0f, 0.0f, 0.0f);
    }
    
    public void defaultFractal(final int splits, final float baseAngle) {
        this.fractal(splits, this.length * this.multiplier / 8.0f, 0.7f, 0.1f, baseAngle);
        this.fractal(splits, this.length * this.multiplier / 12.0f, 0.5f, 0.1f, baseAngle + 5.0f);
        this.fractal(splits, this.length * this.multiplier / 17.0f, 0.5f, 0.1f, baseAngle + 10.0f);
        this.fractal(splits, this.length * this.multiplier / 23.0f, 0.5f, 0.1f, baseAngle + 15.0f);
        this.fractal(splits, this.length * this.multiplier / 30.0f, 0.0f, 0.0f, baseAngle - 45.0f);
        this.fractal(splits, this.length * this.multiplier / 34.0f, 0.0f, 0.0f, baseAngle - 45.0f);
        this.fractal(splits, this.length * this.multiplier / 40.0f, 0.0f, 0.0f, baseAngle - 45.0f);
    }
    
    private void calculateCollisionAndDiffs() {
        final HashMap<Integer, Integer> lastactivesegment = new HashMap<Integer, Integer>();
        Collections.sort(this.segments, new SegmentSorter());
        int lastsplitcalc = 0;
        int lastactiveseg = 0;
        float splitresistance = 0.0f;
        for (final Segment segment : this.segments) {
            if (segment.splitno > lastsplitcalc) {
                lastactivesegment.put(lastsplitcalc, lastactiveseg);
                lastsplitcalc = segment.splitno;
                lastactiveseg = lastactivesegment.get(this.splitparents.get(segment.splitno));
                splitresistance = ((lastactiveseg >= segment.segmentno) ? 0.0f : 50.0f);
            }
            if (splitresistance < 40.0f * segment.light) {
                lastactiveseg = segment.segmentno;
            }
        }
        lastactivesegment.put(lastsplitcalc, lastactiveseg);
        lastsplitcalc = 0;
        lastactiveseg = lastactivesegment.get(0);
        final Iterator<Segment> iterator2 = this.segments.iterator();
        while (iterator2.hasNext()) {
            final Segment segment2 = iterator2.next();
            if (lastsplitcalc != segment2.splitno) {
                lastsplitcalc = segment2.splitno;
                lastactiveseg = lastactivesegment.get(segment2.splitno);
            }
            if (segment2.segmentno > lastactiveseg) {
                iterator2.remove();
            }
            segment2.calcEndDiffs();
        }
        if (lastactivesegment.get(0) + 1 < this.numsegments0) {
            this.canhittarget = false;
        }
    }
    
    public void finalizeBolt() {
        if (this.finalized) {
            return;
        }
        this.finalized = true;
        this.calculateCollisionAndDiffs();
        Collections.sort(this.segments, new SegmentLightSorter());
    }
    
    public void onUpdate() {
        this.particleAge += this.increment;
        if (this.particleAge > this.particleMaxAge) {
            this.particleAge = this.particleMaxAge;
        }
    }
    
    public class BoltPoint
    {
        ThVector3 point;
        ThVector3 basepoint;
        ThVector3 offsetvec;
        final ThunderCore this$0;
        
        public BoltPoint(final ThVector3 basepoint, final ThVector3 offsetvec) {
            this.this$0 = ThunderCore.this;
            this.point = basepoint.copy().add(offsetvec);
            this.basepoint = basepoint;
            this.offsetvec = offsetvec;
        }
    }
    
    public class Segment
    {
        public BoltPoint startpoint;
        public BoltPoint endpoint;
        public ThVector3 diff;
        public Segment prev;
        public Segment next;
        public ThVector3 nextdiff;
        public ThVector3 prevdiff;
        public float sinprev;
        public float sinnext;
        public float light;
        public int segmentno;
        public int splitno;
        final ThunderCore this$0;
        
        public void calcDiff() {
            this.diff = this.endpoint.point.copy().sub(this.startpoint.point);
        }
        
        public void calcEndDiffs() {
            if (this.prev != null) {
                final ThVector3 prevdiffnorm = this.prev.diff.copy().normalize();
                final ThVector3 thisdiffnorm = this.diff.copy().normalize();
                this.prevdiff = thisdiffnorm.add(prevdiffnorm).normalize();
                this.sinprev = (float)Math.sin(ThVector3.anglePreNorm(thisdiffnorm, prevdiffnorm.scale(-1.0f)) / 2.0f);
            }
            else {
                this.prevdiff = this.diff.copy().normalize();
                this.sinprev = 1.0f;
            }
            if (this.next != null) {
                final ThVector3 nextdiffnorm = this.next.diff.copy().normalize();
                final ThVector3 thisdiffnorm = this.diff.copy().normalize();
                this.nextdiff = thisdiffnorm.add(nextdiffnorm).normalize();
                this.sinnext = (float)Math.sin(ThVector3.anglePreNorm(thisdiffnorm, nextdiffnorm.scale(-1.0f)) / 2.0f);
            }
            else {
                this.nextdiff = this.diff.copy().normalize();
                this.sinnext = 1.0f;
            }
        }
        
        @Override
        public String toString() {
            return String.valueOf(this.startpoint.point.toString()) + " " + this.endpoint.point.toString();
        }
        
        public Segment(final BoltPoint start, final BoltPoint end, final float light, final int segmentnumber, final int splitnumber) {
            this.this$0 = ThunderCore.this;
            this.startpoint = start;
            this.endpoint = end;
            this.light = light;
            this.segmentno = segmentnumber;
            this.splitno = splitnumber;
            this.calcDiff();
        }
        
        public Segment(final ThunderCore this$0, final ThVector3 start, final ThVector3 end) {
            this(this$0, this$0.new BoltPoint(start, new ThVector3(0.0, 0.0, 0.0)), this$0.new BoltPoint(end, new ThVector3(0.0, 0.0, 0.0)), 1.0f, 0, 0);
        }
    }
    
    public class SegmentLightSorter implements Comparator
    {
        final ThunderCore this$0;
        
        public int compare(final Segment o1, final Segment o2) {
            return Float.compare(o2.light, o1.light);
        }
        
        @Override
        public int compare(final Object obj, final Object obj1) {
            return this.compare((Segment)obj, (Segment)obj1);
        }
        
        public SegmentLightSorter() {
            this.this$0 = ThunderCore.this;
        }
    }
    
    public class SegmentSorter implements Comparator
    {
        final ThunderCore this$0;
        
        public int compare(final Segment o1, final Segment o2) {
            final int comp = Integer.valueOf(o1.splitno).compareTo(o2.splitno);
            if (comp == 0) {
                return Integer.valueOf(o1.segmentno).compareTo(o2.segmentno);
            }
            return comp;
        }
        
        @Override
        public int compare(final Object obj, final Object obj1) {
            return this.compare((Segment)obj, (Segment)obj1);
        }
        
        public SegmentSorter() {
            this.this$0 = ThunderCore.this;
        }
    }
}
