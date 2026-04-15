// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.fx;

import net.minecraft.client.Minecraft;
import net.minecraft.block.Block;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import net.minecraft.client.renderer.Tessellator;
import vazkii.botania.client.core.handler.LightningHandler;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Collections;
import java.util.ArrayList;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.world.World;
import java.util.List;
import java.util.Random;
import gnu.trove.map.hash.TIntIntHashMap;
import net.minecraft.client.particle.Particle;

public class FXLightning extends Particle
{
    private static final int fadetime = 20;
    private final TIntIntHashMap splitParents;
    private final double length;
    private final Random rand;
    private final int colorOuter;
    private final int colorInner;
    private List<FXLightningSegment> segments;
    private int segmentCount;
    private int splitCount;
    private float speed;
    
    public FXLightning(final World world, final Vector3 sourcevec, final Vector3 targetvec, final float ticksPerMeter, final long seed, final int colorOuter, final int colorInner) {
        super(world, sourcevec.x, sourcevec.y, sourcevec.z);
        this.splitParents = new TIntIntHashMap();
        this.segments = new ArrayList<FXLightningSegment>();
        this.segmentCount = 1;
        this.speed = 1.5f;
        this.rand = new Random(seed);
        this.speed = ticksPerMeter;
        this.colorOuter = colorOuter;
        this.colorInner = colorInner;
        this.length = targetvec.subtract(sourcevec).mag();
        this.field_70547_e = 20 + this.rand.nextInt(20) - 10;
        this.field_70546_d = -(int)(this.length * this.speed);
        this.segments.add(new FXLightningSegment(sourcevec, targetvec));
        this.fractal(2, this.length / 1.5, 0.699999988079071, 0.699999988079071, 45.0);
        this.fractal(2, this.length / 4.0, 0.5, 0.800000011920929, 50.0);
        this.fractal(2, this.length / 15.0, 0.5, 0.8999999761581421, 55.0);
        this.fractal(2, this.length / 30.0, 0.5, 1.0, 60.0);
        this.fractal(2, this.length / 60.0, 0.0, 0.0, 0.0);
        this.fractal(2, this.length / 100.0, 0.0, 0.0, 0.0);
        this.fractal(2, this.length / 400.0, 0.0, 0.0, 0.0);
        this.calculateCollisionAndDiffs();
        Collections.sort(this.segments, (o1, o2) -> Float.compare(o2.light, o1.light));
    }
    
    public void func_180434_a(final BufferBuilder wr, final Entity entity, final float partialTicks, final float rotX, final float rotZ, final float rotYZ, final float rotXY, final float rotXZ) {
        LightningHandler.queuedLightningBolts.offer(this);
    }
    
    public void renderBolt(final int pass, final boolean inner) {
        ++ParticleRenderDispatcher.lightningCount;
        final BufferBuilder wr = Tessellator.func_178181_a().func_178180_c();
        final float boltAge = (this.field_70546_d < 0) ? 0.0f : (this.field_70546_d / (float)this.field_70547_e);
        float mainAlpha;
        if (pass == 0) {
            mainAlpha = (1.0f - boltAge) * 0.4f;
        }
        else {
            mainAlpha = 1.0f - boltAge * 0.5f;
        }
        final int expandTime = (int)(this.length * this.speed);
        final int renderstart = (int)((expandTime / 2 - this.field_70547_e + this.field_70546_d) / (float)(expandTime / 2) * this.segmentCount);
        final int renderend = (int)((this.field_70546_d + expandTime) / (float)expandTime * this.segmentCount);
        for (final FXLightningSegment rendersegment : this.segments) {
            if (rendersegment.segmentNo >= renderstart) {
                if (rendersegment.segmentNo > renderend) {
                    continue;
                }
                final Vector3 playerVec = getRelativeViewVector(rendersegment.startPoint.point).multiply(-1.0);
                final double width = 0.02500000037252903 * (playerVec.mag() / 5.0 + 1.0) * (1.0f + rendersegment.light) * 0.5;
                final Vector3 diff1 = playerVec.crossProduct(rendersegment.prevDiff).normalize().multiply(width / rendersegment.sinPrev);
                final Vector3 diff2 = playerVec.crossProduct(rendersegment.nextDiff).normalize().multiply(width / rendersegment.sinNext);
                final Vector3 startvec = rendersegment.startPoint.point;
                final Vector3 endvec = rendersegment.endPoint.point;
                final int color = inner ? this.colorInner : this.colorOuter;
                final int r = (color & 0xFF0000) >> 16;
                final int g = (color & 0xFF00) >> 8;
                final int b = color & 0xFF;
                final int a = (int)(mainAlpha * rendersegment.light * 255.0f);
                wr.func_181662_b(endvec.x - diff2.x, endvec.y - diff2.y, endvec.z - diff2.z).func_187315_a(0.5, 0.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                wr.func_181662_b(startvec.x - diff1.x, startvec.y - diff1.y, startvec.z - diff1.z).func_187315_a(0.5, 0.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                wr.func_181662_b(startvec.x + diff1.x, startvec.y + diff1.y, startvec.z + diff1.z).func_187315_a(0.5, 1.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                wr.func_181662_b(endvec.x + diff2.x, endvec.y + diff2.y, endvec.z + diff2.z).func_187315_a(0.5, 1.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                if (rendersegment.next == null) {
                    final Vector3 roundend = rendersegment.endPoint.point.add(rendersegment.diff.normalize().multiply(width));
                    wr.func_181662_b(roundend.x - diff2.x, roundend.y - diff2.y, roundend.z - diff2.z).func_187315_a(0.0, 0.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                    wr.func_181662_b(endvec.x - diff2.x, endvec.y - diff2.y, endvec.z - diff2.z).func_187315_a(0.5, 0.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                    wr.func_181662_b(endvec.x + diff2.x, endvec.y + diff2.y, endvec.z + diff2.z).func_187315_a(0.5, 1.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                    wr.func_181662_b(roundend.x + diff2.x, roundend.y + diff2.y, roundend.z + diff2.z).func_187315_a(0.0, 1.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                }
                if (rendersegment.prev != null) {
                    continue;
                }
                final Vector3 roundend = rendersegment.startPoint.point.subtract(rendersegment.diff.normalize().multiply(width));
                wr.func_181662_b(startvec.x - diff1.x, startvec.y - diff1.y, startvec.z - diff1.z).func_187315_a(0.5, 0.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                wr.func_181662_b(roundend.x - diff1.x, roundend.y - diff1.y, roundend.z - diff1.z).func_187315_a(0.0, 0.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                wr.func_181662_b(roundend.x + diff1.x, roundend.y + diff1.y, roundend.z + diff1.z).func_187315_a(0.0, 1.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
                wr.func_181662_b(startvec.x + diff1.x, startvec.y + diff1.y, startvec.z + diff1.z).func_187315_a(0.5, 1.0).func_187314_a(240, 240).func_181669_b(r, g, b, a).func_181675_d();
            }
        }
    }
    
    private void fractal(final int splits, final double amount, final double splitChance, final double splitLength, final double splitAngle) {
        final List<FXLightningSegment> oldSegments = this.segments;
        this.segments = new ArrayList<FXLightningSegment>();
        for (final FXLightningSegment segment : oldSegments) {
            FXLightningSegment prev = segment.prev;
            final Vector3 subsegment = segment.diff.multiply(1.0f / splits);
            final FXLightningBoltPoint[] newpoints = new FXLightningBoltPoint[splits + 1];
            final Vector3 startpoint = segment.startPoint.point;
            newpoints[0] = segment.startPoint;
            newpoints[splits] = segment.endPoint;
            for (int i = 1; i < splits; ++i) {
                Vector3 randoff = segment.diff.perpendicular().normalize().rotate(this.rand.nextFloat() * 360.0f, segment.diff);
                randoff = randoff.multiply((this.rand.nextFloat() - 0.5f) * amount * 2.0);
                final Vector3 basepoint = startpoint.add(subsegment.multiply(i));
                newpoints[i] = new FXLightningBoltPoint(basepoint, randoff);
            }
            for (int i = 0; i < splits; ++i) {
                final FXLightningSegment next = new FXLightningSegment(newpoints[i], newpoints[i + 1], segment.light, segment.segmentNo * splits + i, segment.splitNo);
                if ((next.prev = prev) != null) {
                    prev.next = next;
                }
                if (i != 0 && this.rand.nextFloat() < splitChance) {
                    final Vector3 splitrot = next.diff.xCrossProduct().rotate(this.rand.nextFloat() * 360.0f, next.diff);
                    final Vector3 diff = next.diff.rotate((this.rand.nextFloat() * 0.66f + 0.33f) * splitAngle, splitrot).multiply(splitLength);
                    ++this.splitCount;
                    this.splitParents.put(this.splitCount, next.splitNo);
                    final FXLightningSegment split = new FXLightningSegment(newpoints[i], new FXLightningBoltPoint(newpoints[i + 1].basepoint, newpoints[i + 1].offsetvec.add(diff)), segment.light / 2.0f, next.segmentNo, this.splitCount);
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
        this.segmentCount *= splits;
    }
    
    private float rayTraceResistance(final Vector3 start, final Vector3 end, final float prevresistance) {
        final RayTraceResult mop = this.field_187122_b.func_72933_a(start.toVec3D(), end.toVec3D());
        if (mop == null) {
            return prevresistance;
        }
        if (mop.field_72313_a != RayTraceResult.Type.BLOCK) {
            return prevresistance;
        }
        final Block block = this.field_187122_b.func_180495_p(mop.func_178782_a()).func_177230_c();
        if (this.field_187122_b.func_175623_d(mop.func_178782_a())) {
            return prevresistance;
        }
        return prevresistance + block.func_149638_a((Entity)null) + 0.3f;
    }
    
    private void calculateCollisionAndDiffs() {
        final TIntIntHashMap lastactivesegment = new TIntIntHashMap();
        Collections.sort(this.segments, (o1, o2) -> {
            final int comp = Integer.valueOf(o1.splitNo).compareTo(o2.splitNo);
            if (comp == 0) {
                return Integer.valueOf(o1.segmentNo).compareTo(o2.segmentNo);
            }
            else {
                return comp;
            }
        });
        int lastSplitCalc = 0;
        int lastActiveSegment = 0;
        float splitResistance = 0.0f;
        for (final FXLightningSegment segment : this.segments) {
            if (segment.splitNo > lastSplitCalc) {
                lastactivesegment.put(lastSplitCalc, lastActiveSegment);
                lastSplitCalc = segment.splitNo;
                lastActiveSegment = lastactivesegment.get(this.splitParents.get(segment.splitNo));
                splitResistance = ((lastActiveSegment < segment.segmentNo) ? 50.0f : 0.0f);
            }
            if (splitResistance >= 40.0f * segment.light) {
                continue;
            }
            splitResistance = this.rayTraceResistance(segment.startPoint.point, segment.endPoint.point, splitResistance);
            lastActiveSegment = segment.segmentNo;
        }
        lastactivesegment.put(lastSplitCalc, lastActiveSegment);
        lastSplitCalc = 0;
        lastActiveSegment = lastactivesegment.get(0);
        final Iterator<FXLightningSegment> iterator = this.segments.iterator();
        while (iterator.hasNext()) {
            final FXLightningSegment segment = iterator.next();
            if (lastSplitCalc != segment.splitNo) {
                lastSplitCalc = segment.splitNo;
                lastActiveSegment = lastactivesegment.get(segment.splitNo);
            }
            if (segment.segmentNo > lastActiveSegment) {
                iterator.remove();
            }
            segment.calcEndDiffs();
        }
    }
    
    private static Vector3 getRelativeViewVector(final Vector3 pos) {
        final Entity renderEntity = Minecraft.func_71410_x().func_175606_aa();
        return new Vector3((float)renderEntity.field_70165_t - pos.x, (float)renderEntity.field_70163_u + renderEntity.func_70047_e() - pos.y, (float)renderEntity.field_70161_v - pos.z);
    }
}
