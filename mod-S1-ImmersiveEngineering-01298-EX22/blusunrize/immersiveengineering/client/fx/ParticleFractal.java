// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.fx;

import blusunrize.immersiveengineering.api.Lib;
import java.util.ArrayDeque;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import java.util.Deque;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class ParticleFractal extends Particle
{
    public static final Deque<ParticleFractal> PARTICLE_FRACTAL_DEQUE;
    public static final float[][] COLOUR_RED;
    public static final float[][] COLOUR_ORANGE;
    public static final float[][] COLOUR_LIGHTNING;
    private Vec3d[] pointsList;
    private float[] colourOut;
    private float[] colourIn;
    
    public ParticleFractal(final World world, final double x, final double y, final double z, final double speedX, final double speedY, final double speedZ, Vec3d direction, final double scale, final int maxAge, final int points, final float[] colourOut, final float[] colourIn) {
        super(world, x, y, z, speedX, speedY, speedZ);
        this.field_70547_e = maxAge;
        this.field_187129_i *= 0.008999999612569809;
        this.field_187130_j *= 0.008999999612569809;
        this.field_187131_k *= 0.008999999612569809;
        this.colourOut = colourOut;
        this.colourIn = colourIn;
        this.pointsList = new Vec3d[points];
        direction = direction.func_186678_a(scale);
        final Vec3d startPos = direction.func_186678_a(-0.5);
        final Vec3d end = direction.func_186678_a(0.5);
        final Vec3d dist = end.func_178788_d(startPos);
        for (int i = 0; i < points; ++i) {
            final Vec3d sub = startPos.func_72441_c(dist.field_72450_a / points * i, dist.field_72448_b / points * i, dist.field_72449_c / points * i);
            final double fixPointDist = (i - points / 2) / (points / 2);
            final double mod = scale * 1.0 - 0.45 * Math.abs(fixPointDist);
            final double offX = (this.field_187136_p.nextDouble() - 0.5) * mod;
            final double offY = (this.field_187136_p.nextDouble() - 0.5) * mod;
            final double offZ = (this.field_187136_p.nextDouble() - 0.5) * mod;
            this.pointsList[i] = sub.func_72441_c(offX, offY, offZ);
        }
    }
    
    public ParticleFractal(final World world, final double x, final double y, final double z, final Vec3d direction, final double scale, final float[] colourOut, final float[] colourIn) {
        this(world, x, y, z, 0.0, 0.0, 0.0, direction, scale, 10, 16, colourOut, colourIn);
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        ParticleFractal.PARTICLE_FRACTAL_DEQUE.add(this);
    }
    
    public void render(final Tessellator tessellator, final BufferBuilder buffer, final float partialTicks) {
        float mod = (this.field_70546_d + partialTicks) / this.field_70547_e;
        int iStart = 0;
        int iEnd = this.pointsList.length;
        if (mod >= 0.76) {
            final float rem = (mod - 0.7599f) % 0.25f * 48.0f / 2.0f;
            iStart += (int)Math.ceil(rem);
            iEnd -= (int)Math.floor(rem);
        }
        mod = 0.3f + mod * mod;
        final Vec3d[] vectorsScaled = new Vec3d[iEnd];
        GlStateManager.func_187441_d(4.0f);
        buffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        for (int i = iStart; i < iEnd; ++i) {
            final Vec3d vecRender = this.pointsList[i].func_186678_a((double)mod);
            buffer.func_181662_b(this.field_187126_f + vecRender.field_72450_a, this.field_187127_g + vecRender.field_72448_b, this.field_187128_h + vecRender.field_72449_c).func_181666_a(this.colourOut[0], this.colourOut[1], this.colourOut[2], this.colourOut[3]).func_181675_d();
            vectorsScaled[i] = vecRender;
        }
        tessellator.func_78381_a();
        GlStateManager.func_187441_d(1.0f);
        buffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        for (int i = iEnd - 1; i >= iStart; --i) {
            buffer.func_181662_b(this.field_187126_f + vectorsScaled[i].field_72450_a, this.field_187127_g + vectorsScaled[i].field_72448_b, this.field_187128_h + vectorsScaled[i].field_72449_c).func_181666_a(this.colourIn[0], this.colourIn[1], this.colourIn[2], this.colourIn[3]).func_181675_d();
        }
        tessellator.func_78381_a();
        GL11.glPointSize(8.0f);
        buffer.func_181668_a(0, DefaultVertexFormats.field_181706_f);
        for (int i = iStart; i < iEnd; ++i) {
            buffer.func_181662_b(this.field_187126_f + vectorsScaled[i].field_72450_a, this.field_187127_g + vectorsScaled[i].field_72448_b, this.field_187128_h + vectorsScaled[i].field_72449_c).func_181666_a(this.colourOut[0], this.colourOut[1], this.colourOut[2], this.colourOut[3]).func_181675_d();
        }
        tessellator.func_78381_a();
        GL11.glPointSize(2.0f);
        buffer.func_181668_a(0, DefaultVertexFormats.field_181706_f);
        for (int i = iEnd - 1; i >= iStart; --i) {
            buffer.func_181662_b(this.field_187126_f + vectorsScaled[i].field_72450_a, this.field_187127_g + vectorsScaled[i].field_72448_b, this.field_187128_h + vectorsScaled[i].field_72449_c).func_181666_a(this.colourIn[0], this.colourIn[1], this.colourIn[2], this.colourIn[3]).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    static {
        PARTICLE_FRACTAL_DEQUE = new ArrayDeque<ParticleFractal>();
        COLOUR_RED = new float[][] { { 0.79f, 0.31f, 0.31f, 0.5f }, { 1.0f, 0.97f, 0.87f, 0.75f } };
        COLOUR_ORANGE = new float[][] { { Lib.COLOUR_F_ImmersiveOrange[0], Lib.COLOUR_F_ImmersiveOrange[1], Lib.COLOUR_F_ImmersiveOrange[2], 0.5f }, { 1.0f, 0.97f, 0.87f, 0.75f } };
        COLOUR_LIGHTNING = new float[][] { { 0.3019608f, 0.2901961f, 0.59607846f, 0.75f }, { 1.0f, 1.0f, 1.0f, 1.0f } };
    }
}
