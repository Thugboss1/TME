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

public class TARenderHelperServer implements ITARenderHelper
{
    @Override
    public void renderGlowingSphere(final World world, final double x, final double y, final double z, final int color) {
    }
    
    @Override
    public void renderBurst(final World world, final double x, final double y, final double z, final float size, final int color) {
    }
    
    @Override
    public void renderSpark(final World world, final double x, final double y, final double z, final float size, final int color, final boolean colorAlpha) {
    }
    
    @Override
    public void renderArc(final World world, final double x, final double y, final double z, final double dx, final double dy, final double dz, final int color, final double height) {
    }
    
    @Override
    public void renderFluxRift(final FluxRiftReconstructor rift, final int stability, final float partialTicks, final int tessLevel, final boolean ignoreGoggles) {
    }
    
    @Override
    public void renderFluxRiftOutline(final FluxRiftReconstructor rift, final int stability, final float partialTicks, final int tessLevel, final float r, final float g, final float b, final float a, final boolean bindTexture, final int joinType) {
    }
    
    @Override
    public void renderFluxRiftSolidLayer(final FluxRiftReconstructor rift, final int stability, final float partialTicks, final int tessLevel, final float r, final float g, final float b, final float a, final boolean bindTexture, final int joinType) {
    }
    
    @Override
    public void renderDimensionalFracture(final boolean open, final long worldTime, final long timeOpened, final long openingDuration, final float partialTicks, final int tessLevel, final boolean ignoreGoggles, final float r, final float g, final float b, final float a) {
    }
    
    @Override
    public void renderDimensionalFractureSolidLayer(final boolean open, final long worldTime, final long timeOpened, final long openingDuration, final float partialTicks, final int tessLevel, final float r, final float g, final float b, final float a, final boolean bindTexture, final int joinType) {
    }
    
    @Override
    public void renderWispyMotes(final World world, final double x, final double y, final double z, final double dx, final double dy, final double dz, final int age, final float r, final float g, final float b, final float gravity) {
    }
    
    @Override
    public void renderFireMote(final World world, final float x, final float y, final float z, final float vx, final float vy, final float vz, final float r, final float g, final float b, final float a, final float scale) {
    }
    
    @Override
    public void renderSmokeSpiral(final World world, final double x, final double y, final double z, final float rad, final int start, final int minY, final int color) {
    }
    
    @Override
    public void renderTerraformerParticle(final World world, final double x, final double y, final double z, final double vx, final double vy, final double vz, final int color) {
    }
    
    @Override
    public void renderRiftMoverParticle(final World world, final double x, final double y, final double z, final double vx, final double vy, final double vz) {
    }
    
    @Override
    public void renderObeliskParticles(final World world, final double x, final double y, final double z) {
    }
    
    @Override
    public void renderParticleTrail(final World world, final double x, final double y, final double z, final double vx, final double vy, final double vz, final float r, final float g, final float b) {
    }
    
    @Override
    public void renderStarfieldGlass(final ShaderType type, final TileStarfieldGlass tile, final double pX, final double pY, final double pZ) {
    }
    
    @Override
    public void renderObelisk(final ShaderType type, final TileObelisk tile, final double pX, final double pY, final double pZ) {
    }
    
    @Override
    public void renderRiftBarrier(final ShaderType type, final TileRiftBarrier tile, final double pX, final double pY, final double pZ) {
    }
    
    @Override
    public void renderWisp(final double x, final double y, final double z, final Entity target) {
    }
    
    @Override
    public void renderVent(final double x, final double y, final double z, final double vx, final double vy, final double vz, final int color, final float scale) {
    }
    
    @Override
    public void renderWispParticles(final double x, final double y, final double z, final double vx, final double vy, final double vz, final int color, final int delay) {
    }
    
    @Override
    public void renderFollowingParticles(final World world, final double x, final double y, final double z, final Entity toFollow, final float r, final float g, final float b) {
    }
    
    @Override
    public void drawCube() {
    }
    
    @Override
    public void drawCube(final double min, final double max) {
    }
    
    @Override
    public Vec3d estimateImpulseCannonFiringPoint(final EntityLivingBase entity, final float partialTicks) {
        return Vec3d.field_186680_a;
    }
    
    @Override
    public boolean shadersAvailable() {
        return false;
    }
    
    @Override
    public boolean stencilAvailable() {
        return false;
    }
}
