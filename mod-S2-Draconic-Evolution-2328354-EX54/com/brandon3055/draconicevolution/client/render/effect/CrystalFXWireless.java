// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.draconicevolution.client.DEParticles;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.particle.IGLFXHandler;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Iterator;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.Minecraft;
import codechicken.lib.math.MathHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import java.util.ArrayList;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalWirelessIO;

public class CrystalFXWireless extends CrystalGLFXBase<TileCrystalWirelessIO>
{
    private final BlockPos linkTarget;
    private final AxisAlignedBB targetBB;
    private float powerLevel;
    private List<PTracker> trackers;
    private static final FXHandler BASIC_HANDLER;
    private static final FXHandler WYVERN_HANDLER;
    private static final FXHandler DRACONIC_HANDLER;
    
    public CrystalFXWireless(final World worldIn, final TileCrystalWirelessIO tile, final BlockPos linkTarget) {
        super(worldIn, tile);
        this.powerLevel = 0.0f;
        this.trackers = new ArrayList<PTracker>();
        this.field_94054_b = 3 + tile.getTier();
        this.field_70546_d = worldIn.field_73012_v.nextInt(1024);
        this.setPosition(tile.getBeamLinkPos(linkTarget));
        this.linkTarget = linkTarget;
        this.field_94055_c = 1;
        this.texturesPerRow = 8.0f;
        final IBlockState state = worldIn.func_180495_p(linkTarget);
        (this.targetBB = state.func_185900_c((IBlockAccess)worldIn, linkTarget)).func_186664_h(0.05);
    }
    
    public int func_70537_b() {
        return 1;
    }
    
    @Override
    public void func_189213_a() {
        if (this.ticksTillDeath-- <= 0) {
            this.func_187112_i();
        }
        final float n = 1.0f;
        this.field_82339_as = n;
        this.field_70551_j = n;
        this.field_70553_i = n;
        this.field_70552_h = n;
        this.powerLevel = (float)MathHelper.approachExp((double)this.powerLevel, (double)this.fxState, 0.05);
        final Iterator<PTracker> i = this.trackers.iterator();
        while (i.hasNext()) {
            final PTracker next = i.next();
            if (next.ticksActive >= next.travelTime) {
                i.remove();
            }
            else {
                final PTracker pTracker = next;
                ++pTracker.ticksActive;
            }
        }
        final int ps = Minecraft.func_71410_x().field_71474_y.field_74362_aa;
        if (this.field_70546_d % 2 == 0 && this.powerLevel > this.field_187136_p.nextFloat() && (ps == 0 || (ps == 1 && this.field_187136_p.nextInt(3) == 0) || (ps == 2 && this.field_187136_p.nextInt(10) == 0))) {
            double travel = 50 + this.field_187136_p.nextInt(50);
            travel *= 1.4f - this.powerLevel;
            this.trackers.add(new PTracker((int)travel, new Vector3(this.targetBB.field_72340_a + this.field_187136_p.nextDouble() * (this.targetBB.field_72336_d - this.targetBB.field_72340_a), this.targetBB.field_72338_b + this.field_187136_p.nextDouble() * (this.targetBB.field_72337_e - this.targetBB.field_72338_b), this.targetBB.field_72339_c + this.field_187136_p.nextDouble() * (this.targetBB.field_72334_f - this.targetBB.field_72339_c))));
        }
        this.field_94054_b = ClientEventHandler.elapsedTicks % 5;
        ++this.field_70546_d;
    }
    
    @Override
    public void func_180434_a(final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final double scale = 0.08;
        final boolean output = !((TileCrystalWirelessIO)this.tile).inputMode.value;
        final float minU = this.field_94054_b / this.texturesPerRow;
        final float maxU = minU + 1.0f / this.texturesPerRow;
        final float minV = this.field_94055_c / this.texturesPerRow;
        final float maxV = minV + 1.0f / this.texturesPerRow;
        final Vector3 source = new Vector3(this.field_187126_f - CrystalFXWireless.field_70556_an, this.field_187127_g - CrystalFXWireless.field_70554_ao, this.field_187128_h - CrystalFXWireless.field_70555_ap);
        final Vector3 target = Vector3.fromBlockPos(this.linkTarget).subtract(CrystalFXWireless.field_70556_an, CrystalFXWireless.field_70554_ao, CrystalFXWireless.field_70555_ap);
        for (final PTracker tracker : this.trackers) {
            double progress = (tracker.ticksActive + (double)partialTicks) / tracker.travelTime;
            if (!output) {
                progress = 1.0 - progress;
            }
            if (progress < 1.0) {
                if (progress <= 0.0) {
                    continue;
                }
                final Vector3 pathVec = target.copy().subtract(source);
                pathVec.add(tracker.tOffset);
                pathVec.multiply(progress);
                pathVec.add(source);
                buffer.func_181662_b(pathVec.x - rotationX * scale - rotationXY * scale, pathVec.y - rotationZ * scale, pathVec.z - rotationYZ * scale - rotationXZ * scale).func_187315_a((double)maxU, (double)maxV).func_181675_d();
                buffer.func_181662_b(pathVec.x - rotationX * scale + rotationXY * scale, pathVec.y + rotationZ * scale, pathVec.z - rotationYZ * scale + rotationXZ * scale).func_187315_a((double)maxU, (double)minV).func_181675_d();
                buffer.func_181662_b(pathVec.x + rotationX * scale + rotationXY * scale, pathVec.y + rotationZ * scale, pathVec.z + rotationYZ * scale + rotationXZ * scale).func_187315_a((double)minU, (double)minV).func_181675_d();
                buffer.func_181662_b(pathVec.x + rotationX * scale - rotationXY * scale, pathVec.y - rotationZ * scale, pathVec.z + rotationYZ * scale - rotationXZ * scale).func_187315_a((double)minU, (double)maxV).func_181675_d();
            }
        }
    }
    
    private void bufferQuad(final BufferBuilder buffer, final Vector3 p1, final Vector3 p2, final Vector3 p3, final Vector3 p4, final double anim, final double dist) {
        buffer.func_181662_b(p1.x, p1.y, p1.z).func_187315_a(0.5, anim).func_181675_d();
        buffer.func_181662_b(p2.x, p2.y, p2.z).func_187315_a(0.5, dist + anim).func_181675_d();
        buffer.func_181662_b(p4.x, p4.y, p4.z).func_187315_a(1.0, dist + anim).func_181675_d();
        buffer.func_181662_b(p3.x, p3.y, p3.z).func_187315_a(1.0, anim).func_181675_d();
    }
    
    public IGLFXHandler getFXHandler() {
        return (IGLFXHandler)((((TileCrystalWirelessIO)this.tile).getTier() == 0) ? CrystalFXWireless.BASIC_HANDLER : ((((TileCrystalWirelessIO)this.tile).getTier() == 1) ? CrystalFXWireless.WYVERN_HANDLER : CrystalFXWireless.DRACONIC_HANDLER));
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
        }
        
        public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
            GlStateManager.func_179131_c(0.0f, 1.0f, 1.0f, 1.0f);
            GlStateTracker.pushState();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_187403_b(3553, 10242, 10497.0f);
            GlStateManager.func_187403_b(3553, 10243, 10497.0f);
            GlStateManager.func_179129_p();
            GlStateManager.func_179092_a(516, 0.0f);
            ResourceHelperDE.bindTexture(DEParticles.DE_SHEET);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        }
        
        public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
            tessellator.func_78381_a();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateTracker.popState();
        }
    }
    
    public static class PTracker
    {
        public int ticksActive;
        public final int travelTime;
        public final Vector3 tOffset;
        
        public PTracker(final int travelTime, final Vector3 tOffset) {
            this.ticksActive = 0;
            this.travelTime = travelTime;
            this.tOffset = tOffset;
        }
    }
}
