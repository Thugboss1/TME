// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.particle.IGLFXHandler;
import com.brandon3055.brandonscore.utils.Utils;
import codechicken.lib.vec.Vector3;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import codechicken.lib.math.MathHelper;
import com.brandon3055.brandonscore.utils.BCProfiler;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.api.ICrystalLink;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.api.IENetEffectTile;

public class CrystalFXBeam extends CrystalGLFXBase<IENetEffectTile>
{
    private final Vec3D linkTarget;
    private final boolean terminateSource;
    private final boolean terminateTarget;
    private long lSeed;
    private boolean bolt;
    private float powerLevel;
    private static final FXHandler BASIC_HANDLER;
    private static final FXHandler WYVERN_HANDLER;
    private static final FXHandler DRACONIC_HANDLER;
    
    public CrystalFXBeam(final World worldIn, final IENetEffectTile tile, final ICrystalLink linkTarget) {
        super(worldIn, tile);
        this.lSeed = 0L;
        this.bolt = false;
        this.powerLevel = 0.0f;
        this.field_94054_b = 3 + tile.getTier();
        this.field_70546_d = worldIn.field_73012_v.nextInt(1024);
        this.setPosition(tile.getBeamLinkPos(((TileEntity)linkTarget).func_174877_v()));
        this.terminateSource = tile.renderBeamTermination();
        this.linkTarget = linkTarget.getBeamLinkPos(((TileEntity)tile).func_174877_v());
        this.terminateTarget = linkTarget.renderBeamTermination();
    }
    
    public int func_70537_b() {
        return 1;
    }
    
    @Override
    public void func_189213_a() {
        BCProfiler.TICK.start("crystal_beam_fx_update");
        if (this.ticksTillDeath-- <= 0) {
            this.func_187112_i();
        }
        final float[] r = { 0.0f, 0.8f, 1.0f };
        final float[] g = { 0.8f, 0.1f, 0.7f };
        final float[] b = { 1.0f, 1.0f, 0.2f };
        this.field_70552_h = r[this.tile.getTier()];
        this.field_70553_i = g[this.tile.getTier()];
        this.field_70551_j = b[this.tile.getTier()];
        this.powerLevel = (float)MathHelper.approachExp((double)this.powerLevel, (double)this.fxState, 0.05);
        BCProfiler.TICK.stop();
    }
    
    @Override
    public void func_180434_a(final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (this.powerLevel <= 0.0f && !ClientEventHandler.playerHoldingWrench) {
            return;
        }
        BCProfiler.RENDER.start("crystal_beam_fx");
        double scale = 0.1 * this.powerLevel;
        if (ClientEventHandler.playerHoldingWrench) {
            scale = 0.1;
        }
        final Vector3 source = new Vector3(this.field_187126_f - CrystalFXBeam.field_70556_an, this.field_187127_g - CrystalFXBeam.field_70554_ao, this.field_187128_h - CrystalFXBeam.field_70555_ap);
        final Vector3 target = this.linkTarget.toVector3().subtract(CrystalFXBeam.field_70556_an, CrystalFXBeam.field_70554_ao, CrystalFXBeam.field_70555_ap);
        final Vector3 dirVec = source.copy().subtract(target).normalize();
        final Vector3 planeA = dirVec.copy().perpendicular().normalize();
        final Vector3 planeB = dirVec.copy().crossProduct(planeA);
        final Vector3 planeC = planeB.copy().rotate(0.7853981633974351, dirVec).normalize();
        final Vector3 planeD = planeB.copy().rotate(-0.7853981633974351, dirVec).normalize();
        planeA.multiply(scale);
        planeB.multiply(scale);
        planeC.multiply(scale);
        planeD.multiply(scale);
        final double dist = 0.2 * Utils.getDistanceAtoB(new Vec3D(source), new Vec3D(target));
        final double anim = (ClientEventHandler.elapsedTicks + partialTicks) / -15.0;
        Vector3 p1 = source.copy().add(planeA);
        Vector3 p2 = target.copy().add(planeA);
        Vector3 p3 = source.copy().subtract(planeA);
        Vector3 p4 = target.copy().subtract(planeA);
        this.bufferQuad(buffer, p1, p2, p3, p4, anim, dist);
        p1 = source.copy().add(planeB);
        p2 = target.copy().add(planeB);
        p3 = source.copy().subtract(planeB);
        p4 = target.copy().subtract(planeB);
        this.bufferQuad(buffer, p1, p2, p3, p4, anim, dist);
        p1 = source.copy().add(planeC);
        p2 = target.copy().add(planeC);
        p3 = source.copy().subtract(planeC);
        p4 = target.copy().subtract(planeC);
        this.bufferQuad(buffer, p1, p2, p3, p4, anim, dist);
        p1 = source.copy().add(planeD);
        p2 = target.copy().add(planeD);
        p3 = source.copy().subtract(planeD);
        p4 = target.copy().subtract(planeD);
        this.bufferQuad(buffer, p1, p2, p3, p4, anim, dist);
        scale *= 2.0;
        final double minU = 0.0;
        final double maxU = 0.53;
        final double minV = 0.0;
        final double maxV = 0.53;
        if (this.terminateSource) {
            buffer.func_181662_b(source.x - rotationX * scale - rotationXY * scale, source.y - rotationZ * scale, source.z - rotationYZ * scale - rotationXZ * scale).func_187315_a(maxU, maxV).func_181675_d();
            buffer.func_181662_b(source.x - rotationX * scale + rotationXY * scale, source.y + rotationZ * scale, source.z - rotationYZ * scale + rotationXZ * scale).func_187315_a(maxU, minV).func_181675_d();
            buffer.func_181662_b(source.x + rotationX * scale + rotationXY * scale, source.y + rotationZ * scale, source.z + rotationYZ * scale + rotationXZ * scale).func_187315_a(minU, minV).func_181675_d();
            buffer.func_181662_b(source.x + rotationX * scale - rotationXY * scale, source.y - rotationZ * scale, source.z + rotationYZ * scale - rotationXZ * scale).func_187315_a(minU, maxV).func_181675_d();
        }
        if (this.terminateTarget) {
            buffer.func_181662_b(target.x - rotationX * scale - rotationXY * scale, target.y - rotationZ * scale, target.z - rotationYZ * scale - rotationXZ * scale).func_187315_a(maxU, maxV).func_181675_d();
            buffer.func_181662_b(target.x - rotationX * scale + rotationXY * scale, target.y + rotationZ * scale, target.z - rotationYZ * scale + rotationXZ * scale).func_187315_a(maxU, minV).func_181675_d();
            buffer.func_181662_b(target.x + rotationX * scale + rotationXY * scale, target.y + rotationZ * scale, target.z + rotationYZ * scale + rotationXZ * scale).func_187315_a(minU, minV).func_181675_d();
            buffer.func_181662_b(target.x + rotationX * scale - rotationXY * scale, target.y - rotationZ * scale, target.z + rotationYZ * scale - rotationXZ * scale).func_187315_a(minU, maxV).func_181675_d();
        }
        BCProfiler.RENDER.stop();
    }
    
    private void bufferQuad(final BufferBuilder buffer, final Vector3 p1, final Vector3 p2, final Vector3 p3, final Vector3 p4, final double anim, final double dist) {
        BCProfiler.RENDER.start("buffer_quad");
        buffer.func_181662_b(p1.x, p1.y, p1.z).func_187315_a(0.5, anim).func_181675_d();
        buffer.func_181662_b(p2.x, p2.y, p2.z).func_187315_a(0.5, dist + anim).func_181675_d();
        buffer.func_181662_b(p4.x, p4.y, p4.z).func_187315_a(1.0, dist + anim).func_181675_d();
        buffer.func_181662_b(p3.x, p3.y, p3.z).func_187315_a(1.0, anim).func_181675_d();
        BCProfiler.RENDER.stop();
    }
    
    public IGLFXHandler getFXHandler() {
        return (IGLFXHandler)((this.tile.getTier() == 0) ? CrystalFXBeam.BASIC_HANDLER : ((this.tile.getTier() == 1) ? CrystalFXBeam.WYVERN_HANDLER : CrystalFXBeam.DRACONIC_HANDLER));
    }
    
    static {
        BASIC_HANDLER = new FXHandler("textures/particle/energy_beam_basic.png");
        WYVERN_HANDLER = new FXHandler("textures/particle/energy_beam_wyvern.png");
        DRACONIC_HANDLER = new FXHandler("textures/particle/energy_beam_draconic.png");
    }
    
    public static class FXHandler implements IGLFXHandler
    {
        private String texture;
        private float green;
        
        public FXHandler(final String texture) {
            this.texture = texture;
            this.green = (texture.endsWith("textures/particle/energy_beam_wyvern.png") ? 0.3f : 1.0f);
        }
        
        public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
            GlStateManager.func_179131_c(1.0f, this.green, 1.0f, 1.0f);
            GlStateTracker.pushState();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_187403_b(3553, 10242, 10497.0f);
            GlStateManager.func_187403_b(3553, 10243, 10497.0f);
            GlStateManager.func_179129_p();
            GlStateManager.func_179092_a(516, 0.0f);
            ResourceHelperDE.bindTexture(this.texture);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            if (ClientEventHandler.playerHoldingWrench) {
                GlStateManager.func_179131_c(0.0f, 0.0f, 1.0f, 1.0f);
            }
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        }
        
        public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
            tessellator.func_78381_a();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateTracker.popState();
        }
    }
}
