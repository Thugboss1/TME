// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util;

import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftBarrier;
import thecodex6824.thaumicaugmentation.common.tile.TileObelisk;
import thecodex6824.thaumicaugmentation.common.tile.TileStarfieldGlass;
import thecodex6824.thaumicaugmentation.api.util.FluxRiftReconstructor;
import net.minecraft.world.World;

public interface ITARenderHelper
{
    void renderGlowingSphere(final World p0, final double p1, final double p2, final double p3, final int p4);
    
    void renderBurst(final World p0, final double p1, final double p2, final double p3, final float p4, final int p5);
    
    void renderSpark(final World p0, final double p1, final double p2, final double p3, final float p4, final int p5, final boolean p6);
    
    void renderArc(final World p0, final double p1, final double p2, final double p3, final double p4, final double p5, final double p6, final int p7, final double p8);
    
    void renderFluxRift(final FluxRiftReconstructor p0, final int p1, final float p2, final int p3, final boolean p4);
    
    void renderFluxRiftOutline(final FluxRiftReconstructor p0, final int p1, final float p2, final int p3, final float p4, final float p5, final float p6, final float p7, final boolean p8, final int p9);
    
    void renderFluxRiftSolidLayer(final FluxRiftReconstructor p0, final int p1, final float p2, final int p3, final float p4, final float p5, final float p6, final float p7, final boolean p8, final int p9);
    
    void renderDimensionalFracture(final boolean p0, final long p1, final long p2, final long p3, final float p4, final int p5, final boolean p6, final float p7, final float p8, final float p9, final float p10);
    
    void renderDimensionalFractureSolidLayer(final boolean p0, final long p1, final long p2, final long p3, final float p4, final int p5, final float p6, final float p7, final float p8, final float p9, final boolean p10, final int p11);
    
    void renderWispyMotes(final World p0, final double p1, final double p2, final double p3, final double p4, final double p5, final double p6, final int p7, final float p8, final float p9, final float p10, final float p11);
    
    void renderFireMote(final World p0, final float p1, final float p2, final float p3, final float p4, final float p5, final float p6, final float p7, final float p8, final float p9, final float p10, final float p11);
    
    void renderSmokeSpiral(final World p0, final double p1, final double p2, final double p3, final float p4, final int p5, final int p6, final int p7);
    
    void renderTerraformerParticle(final World p0, final double p1, final double p2, final double p3, final double p4, final double p5, final double p6, final int p7);
    
    void renderRiftMoverParticle(final World p0, final double p1, final double p2, final double p3, final double p4, final double p5, final double p6);
    
    void renderObeliskParticles(final World p0, final double p1, final double p2, final double p3);
    
    void renderParticleTrail(final World p0, final double p1, final double p2, final double p3, final double p4, final double p5, final double p6, final float p7, final float p8, final float p9);
    
    void renderStarfieldGlass(final ShaderType p0, final TileStarfieldGlass p1, final double p2, final double p3, final double p4);
    
    void renderObelisk(final ShaderType p0, final TileObelisk p1, final double p2, final double p3, final double p4);
    
    void renderRiftBarrier(final ShaderType p0, final TileRiftBarrier p1, final double p2, final double p3, final double p4);
    
    void renderWisp(final double p0, final double p1, final double p2, final Entity p3);
    
    void renderVent(final double p0, final double p1, final double p2, final double p3, final double p4, final double p5, final int p6, final float p7);
    
    void renderWispParticles(final double p0, final double p1, final double p2, final double p3, final double p4, final double p5, final int p6, final int p7);
    
    void renderFollowingParticles(final World p0, final double p1, final double p2, final double p3, final Entity p4, final float p5, final float p6, final float p7);
    
    void drawCube();
    
    void drawCube(final double p0, final double p1);
    
    Vec3d estimateImpulseCannonFiringPoint(final EntityLivingBase p0, final float p1);
    
    boolean shadersAvailable();
    
    boolean stencilAvailable();
}
