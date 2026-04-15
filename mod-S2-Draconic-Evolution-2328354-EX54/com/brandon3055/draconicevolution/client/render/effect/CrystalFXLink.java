// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.render.state.GlStateTracker;
import com.brandon3055.brandonscore.client.particle.IGLFXHandler;
import codechicken.lib.vec.Vector3;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalWirelessIO;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;

public class CrystalFXLink extends CrystalGLFXBase<TileCrystalBase>
{
    private final Vec3D linkTarget;
    private final boolean terminateSource;
    private final boolean terminateTarget;
    public int timeout;
    private static final FXHandler HANDLER;
    
    public CrystalFXLink(final World worldIn, final TileCrystalBase tile, final Vec3D linkTarget) {
        super(worldIn, tile);
        this.timeout = 0;
        this.field_94054_b = 3 + tile.getTier();
        this.field_70546_d = worldIn.field_73012_v.nextInt(1024);
        this.setPosition(tile.getBeamLinkPos(linkTarget.getPos()));
        this.terminateSource = true;
        this.linkTarget = linkTarget;
        final EnumFacing face = (tile instanceof TileCrystalWirelessIO) ? ((TileCrystalWirelessIO)tile).getReceiversFaces().get(linkTarget.getPos()) : null;
        if (face != null) {
            linkTarget.add(face.func_82601_c() * 0.6, face.func_96559_d() * 0.6, face.func_82599_e() * 0.6);
        }
        this.terminateTarget = true;
    }
    
    public int func_70537_b() {
        return 1;
    }
    
    @Override
    public void func_189213_a() {
        if (!ClientEventHandler.playerHoldingWrench && this.timeout <= 0) {
            this.func_187112_i();
        }
        else if (this.timeout > 0) {
            --this.timeout;
        }
    }
    
    @Override
    public void func_180434_a(final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        double scale = 0.1 + this.timeout * 0.005;
        final Vector3 source = new Vector3(this.field_187126_f - CrystalFXLink.field_70556_an, this.field_187127_g - CrystalFXLink.field_70554_ao, this.field_187128_h - CrystalFXLink.field_70555_ap);
        final Vector3 target = this.linkTarget.toVector3().subtract(CrystalFXLink.field_70556_an, CrystalFXLink.field_70554_ao, CrystalFXLink.field_70555_ap);
        final Vector3 dirVec = source.copy().subtract(target).normalize();
        final Vector3 planeA = dirVec.copy().perpendicular().normalize();
        final Vector3 planeB = dirVec.copy().crossProduct(planeA);
        final Vector3 planeC = planeB.copy().rotate(0.7853981633974351, dirVec).normalize();
        final Vector3 planeD = planeB.copy().rotate(-0.7853981633974351, dirVec).normalize();
        planeA.multiply(scale);
        planeB.multiply(scale);
        planeC.multiply(scale);
        planeD.multiply(scale);
        final double dist = 0.2 * source.copy().subtract(target).mag();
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
    }
    
    private void bufferQuad(final BufferBuilder buffer, final Vector3 p1, final Vector3 p2, final Vector3 p3, final Vector3 p4, final double anim, final double dist) {
        buffer.func_181662_b(p1.x, p1.y, p1.z).func_187315_a(0.5, anim).func_181675_d();
        buffer.func_181662_b(p2.x, p2.y, p2.z).func_187315_a(0.5, dist + anim).func_181675_d();
        buffer.func_181662_b(p4.x, p4.y, p4.z).func_187315_a(1.0, dist + anim).func_181675_d();
        buffer.func_181662_b(p3.x, p3.y, p3.z).func_187315_a(1.0, anim).func_181675_d();
    }
    
    public IGLFXHandler getFXHandler() {
        return (IGLFXHandler)CrystalFXLink.HANDLER;
    }
    
    static {
        HANDLER = new FXHandler();
    }
    
    public static class FXHandler implements IGLFXHandler
    {
        public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
            GlStateTracker.pushState();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_187403_b(3553, 10242, 10497.0f);
            GlStateManager.func_187403_b(3553, 10243, 10497.0f);
            GlStateManager.func_179129_p();
            GlStateManager.func_179092_a(516, 0.0f);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            ResourceHelperDE.bindTexture("textures/particle/energy_beam_basic.png");
            GlStateManager.func_179131_c(1.0f, 0.0f, 0.0f, 1.0f);
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        }
        
        public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
            tessellator.func_78381_a();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateTracker.popState();
        }
    }
}
