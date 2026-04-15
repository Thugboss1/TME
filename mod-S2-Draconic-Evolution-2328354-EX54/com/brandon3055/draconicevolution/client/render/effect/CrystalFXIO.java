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
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;

public class CrystalFXIO extends CrystalGLFXBase<TileCrystalBase>
{
    private long rSeed;
    private static final FXHandler BASIC_HANDLER;
    private static final FXHandler WYVERN_HANDLER;
    private static final FXHandler DRACONIC_HANDLER;
    
    public CrystalFXIO(final World worldIn, final TileCrystalBase tile) {
        super(worldIn, tile);
        this.rSeed = 0L;
        this.field_94054_b = 3 + tile.getTier();
        this.field_70546_d = worldIn.field_73012_v.nextInt(1024);
        this.rSeed = tile.func_174877_v().func_177986_g();
    }
    
    public int func_70537_b() {
        return 2;
    }
    
    @Override
    public void func_189213_a() {
        if (this.ticksTillDeath-- <= 0) {
            this.func_187112_i();
        }
        final float[] r = { 0.0f, 0.8f, 1.0f };
        final float[] g = { 0.8f, 0.1f, 0.7f };
        final float[] b = { 1.0f, 1.0f, 0.2f };
        this.field_70552_h = r[((TileCrystalBase)this.tile).getTier()];
        this.field_70553_i = g[((TileCrystalBase)this.tile).getTier()];
        this.field_70551_j = b[((TileCrystalBase)this.tile).getTier()];
    }
    
    @Override
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (!this.renderEnabled) {
            return;
        }
        final float renderX = (float)(this.field_187126_f - CrystalFXIO.field_70556_an);
        final float renderY = (float)(this.field_187127_g - CrystalFXIO.field_70554_ao);
        final float renderZ = (float)(this.field_187128_h - CrystalFXIO.field_70555_ap);
        this.field_70544_f = 0.2f;
        vertexbuffer.func_181662_b((double)(renderX - rotationX * this.field_70544_f - rotationXY * this.field_70544_f), (double)(renderY - rotationZ * this.field_70544_f), (double)(renderZ - rotationYZ * this.field_70544_f - rotationXZ * this.field_70544_f)).func_187315_a(0.5, 0.5).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX - rotationX * this.field_70544_f + rotationXY * this.field_70544_f), (double)(renderY + rotationZ * this.field_70544_f), (double)(renderZ - rotationYZ * this.field_70544_f + rotationXZ * this.field_70544_f)).func_187315_a(0.5, 0.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * this.field_70544_f + rotationXY * this.field_70544_f), (double)(renderY + rotationZ * this.field_70544_f), (double)(renderZ + rotationYZ * this.field_70544_f + rotationXZ * this.field_70544_f)).func_187315_a(0.0, 0.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * this.field_70544_f - rotationXY * this.field_70544_f), (double)(renderY - rotationZ * this.field_70544_f), (double)(renderZ + rotationYZ * this.field_70544_f - rotationXZ * this.field_70544_f)).func_187315_a(0.0, 0.5).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_181675_d();
    }
    
    public IGLFXHandler getFXHandler() {
        return (IGLFXHandler)((((TileCrystalBase)this.tile).getTier() == 0) ? CrystalFXIO.BASIC_HANDLER : ((((TileCrystalBase)this.tile).getTier() == 1) ? CrystalFXIO.WYVERN_HANDLER : CrystalFXIO.DRACONIC_HANDLER));
    }
    
    static {
        BASIC_HANDLER = new FXHandler("textures/particle/energy_beam_basic.png");
        WYVERN_HANDLER = new FXHandler("textures/particle/energy_beam_wyvern.png");
        DRACONIC_HANDLER = new FXHandler("textures/particle/energy_beam_draconic.png");
    }
    
    public static class FXHandler implements IGLFXHandler
    {
        private String texture;
        
        public FXHandler(final String texture) {
            this.texture = texture;
        }
        
        public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateTracker.pushState();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179129_p();
            GlStateManager.func_179092_a(516, 0.0f);
            ResourceHelperDE.bindTexture(this.texture);
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        }
        
        public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
            tessellator.func_78381_a();
            GlStateTracker.popState();
        }
    }
}
