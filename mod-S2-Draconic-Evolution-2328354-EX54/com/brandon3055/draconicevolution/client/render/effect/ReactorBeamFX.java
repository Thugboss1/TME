// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.colour.ColourARGB;
import net.minecraft.client.renderer.Tessellator;
import codechicken.lib.math.MathHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.client.particle.IGLFXHandler;
import codechicken.lib.render.shader.ShaderProgram;
import codechicken.lib.colour.Colour;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ReactorBeamFX extends BCParticle
{
    protected int ticksTillDeath;
    protected float fxState;
    private float powerState;
    private TileReactorCore tile;
    private boolean isInjectorEffect;
    private final EnumFacing facing;
    private double dist;
    private static Colour fieldBeamColour;
    private static Colour extractBeamColour;
    private static Colour energyBeamColour;
    private int boltSeed;
    public static ShaderProgram beam_E;
    public static ShaderProgram beam_O;
    public static ShaderProgram beam_I;
    public static final IGLFXHandler FX_HANDLER;
    
    public ReactorBeamFX(final World worldIn, final Vec3D pos, final EnumFacing facing, final TileReactorCore tile, final boolean isInjectorEffect) {
        super(worldIn, pos);
        this.ticksTillDeath = 0;
        this.boltSeed = -1;
        this.facing = facing;
        this.tile = tile;
        this.isInjectorEffect = isInjectorEffect;
        this.dist = Utils.getDistanceAtoB(pos, Vec3D.getCenter(tile.func_174877_v()));
        this.field_187136_p.setSeed(worldIn.field_73012_v.nextLong());
    }
    
    public boolean isRawGLParticle() {
        return true;
    }
    
    public void updateFX(final float fxState, final float powerState) {
        this.fxState = fxState;
        if (powerState != this.powerState) {
            ReactorBeamFX.fieldBeamColour.r = (byte)(this.powerState * 255.0f);
            ReactorBeamFX.fieldBeamColour.g = (byte)((1.0f - this.powerState) * 176.0f);
            ReactorBeamFX.fieldBeamColour.b = (byte)((1.0f - this.powerState) * 255.0f);
        }
        this.powerState = powerState;
        this.ticksTillDeath = 4;
    }
    
    public void func_189213_a() {
        if (this.ticksTillDeath-- <= 0) {
            this.func_187112_i();
        }
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (this.tile.roller != null) {
            return;
        }
        final Vec3D pos1 = new Vec3D(this.field_187126_f - ReactorBeamFX.field_70556_an, this.field_187127_g - ReactorBeamFX.field_70554_ao, this.field_187128_h - ReactorBeamFX.field_70555_ap).offset(this.facing, -0.35);
        double texOffset = (ClientEventHandler.elapsedTicks + partialTicks) / -150.0;
        final double coreSize = this.tile.getCoreDiameter() / 2.3;
        if (!DEShaders.useShaders() || !DEConfig.useReactorBeamShaders) {
            this.renderWithoutShaders(buffer, pos1, coreSize, texOffset);
            return;
        }
        final float animation = (ClientEventHandler.elapsedTicks + partialTicks) * 0.02f;
        texOffset = 0.0;
        if (this.isInjectorEffect) {
            if (ReactorBeamFX.beam_E == null) {
                (ReactorBeamFX.beam_E = new ShaderProgram()).attachShader(DEShaders.reactorBeamE);
            }
            ReactorBeamFX.beam_E.useShader(cache -> {
                cache.glUniform1F("time", animation);
                cache.glUniform1F("fade", 1.0f);
                cache.glUniform1F("power", this.fxState);
                cache.glUniform1F("startup", this.fxState);
            });
            final Vec3D pos2 = pos1.copy().offset(this.facing, 0.6);
            this.renderShaderBeam(buffer, pos1, 0.10000000149011612, 0.10000000149011612, 0.6, 0.0, 0.0, true, ReactorBeamFX.energyBeamColour);
            ReactorBeamFX.beam_E.useShader(cache -> cache.glUniform1F("fade", 0.0f));
            this.renderShaderBeam(buffer, pos2, 0.10000000149011612, coreSize / 1.5, this.dist - coreSize * 1.3, 0.0, 0.0, false, ReactorBeamFX.energyBeamColour);
            ReactorBeamFX.beam_E.releaseShader();
        }
        else {
            final Vec3D pos2 = pos1.copy().offset(this.facing, 0.8);
            if (ReactorBeamFX.beam_O == null) {
                (ReactorBeamFX.beam_O = new ShaderProgram()).attachShader(DEShaders.reactorBeamO);
            }
            ReactorBeamFX.beam_O.useShader(cache -> {
                cache.glUniform1F("time", animation);
                cache.glUniform1F("fade", 1.0f);
                cache.glUniform1F("power", (float)this.tile.animExtractState.value);
                cache.glUniform1F("startup", (float)this.tile.animExtractState.value);
            });
            this.renderShaderBeam(buffer, pos1, 0.2630000114440918, 0.2630000114440918, 0.8, texOffset, 0.0, true, ReactorBeamFX.extractBeamColour);
            ReactorBeamFX.beam_O.useShader(cache -> cache.glUniform1F("fade", 0.0f));
            this.renderShaderBeam(buffer, pos2, 0.2630000114440918, coreSize / 2.0, this.dist - coreSize * 1.3, texOffset, 0.0, false, ReactorBeamFX.extractBeamColour);
            if (ReactorBeamFX.beam_I == null) {
                (ReactorBeamFX.beam_I = new ShaderProgram()).attachShader(DEShaders.reactorBeamI);
            }
            ReactorBeamFX.beam_I.useShader(cache -> {
                cache.glUniform1F("time", animation);
                cache.glUniform1F("fade", 1.0f);
                cache.glUniform1F("power", this.fxState);
                cache.glUniform1F("startup", this.fxState);
            });
            this.renderShaderBeam(buffer, pos1, 0.355, 0.355, 0.8, texOffset, 0.0, true, ReactorBeamFX.fieldBeamColour);
            ReactorBeamFX.beam_I.useShader(cache -> cache.glUniform1F("fade", 0.0f));
            this.renderShaderBeam(buffer, pos2, 0.355, coreSize, this.dist - coreSize, texOffset, 0.0, false, ReactorBeamFX.fieldBeamColour);
            ReactorBeamFX.beam_I.releaseShader();
        }
    }
    
    public void renderWithoutShaders(final BufferBuilder buffer, final Vec3D pos1, final double coreSize, final double texOffset) {
        if (this.isInjectorEffect) {
            ResourceHelperDE.bindTexture("textures/particle/reactor_energy_beam.png");
            final Vec3D pos2 = pos1.copy().offset(this.facing, 0.6);
            this.renderBeam(buffer, pos1, 0.1, 0.1, 0.6, texOffset, texOffset * 15.0, true, ReactorBeamFX.energyBeamColour);
            this.renderBeam(buffer, pos2, 0.1, coreSize / 1.5, this.dist - coreSize * 1.3, texOffset + 0.1, texOffset * 15.0, false, ReactorBeamFX.energyBeamColour);
        }
        else {
            final Vec3D pos2 = pos1.copy().offset(this.facing, 0.8);
            this.renderBeam(buffer, pos1, 0.355, 0.355, 0.8, texOffset, 0.0, true, ReactorBeamFX.fieldBeamColour);
            this.renderBeam(buffer, pos2, 0.355, coreSize, this.dist - coreSize, texOffset + 0.1, 0.0, false, ReactorBeamFX.fieldBeamColour);
            this.renderBeam(buffer, pos1, 0.2630000114440918, 0.2630000114440918, 0.8, -texOffset, 0.0, true, ReactorBeamFX.extractBeamColour);
            this.renderBeam(buffer, pos2, 0.2630000114440918, coreSize / 2.0, this.dist - coreSize * 1.3, -texOffset + 0.1, 0.0, false, ReactorBeamFX.extractBeamColour);
        }
    }
    
    public void renderBeam(final BufferBuilder buffer, final Vec3D pos, final double widthStart, final double widthEnd, final double length, final double beamAnimation, final double beamRotation, final boolean fadeReverse, final Colour colour) {
        buffer.func_181668_a(5, DefaultVertexFormats.field_181709_i);
        final double sides = 16.0;
        final float r = (colour.r & 0xFF) / 255.0f;
        final float g = (colour.g & 0xFF) / 255.0f;
        final float b = (colour.b & 0xFF) / 255.0f;
        for (int i = 0; i < sides; ++i) {
            final double sin = MathHelper.sin(i % sides * 3.141592653589793 * 2.13325 / sides + beamRotation);
            final double cos = MathHelper.cos(i % sides * 3.141592653589793 * 2.13325 / sides + beamRotation);
            final double texX = i % sides * 1.0 / sides;
            final Vec3D point = pos.copy().radialOffset(this.facing.func_176740_k(), sin, cos, widthStart);
            buffer.func_181662_b(point.x, point.y, point.z).func_187315_a(texX, beamAnimation).func_181666_a(r, g, b, fadeReverse ? 0.0f : this.fxState).func_181675_d();
            point.offset(this.facing, length);
            point.radialOffset(this.facing.func_176740_k(), sin, cos, widthEnd - widthStart);
            buffer.func_181662_b(point.x, point.y, point.z).func_187315_a(texX, 0.1 + beamAnimation).func_181666_a(r, g, b, fadeReverse ? this.fxState : 0.0f).func_181675_d();
        }
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public void renderShaderBeam(final BufferBuilder buffer, final Vec3D pos, final double widthStart, final double widthEnd, final double length, final double beamAnimation, final double beamRotation, final boolean fadeReverse, final Colour colour) {
        buffer.func_181668_a(5, DefaultVertexFormats.field_181709_i);
        final double sides = 16.0;
        for (int i = 0; i < sides; ++i) {
            final double sin = MathHelper.sin(i % sides * 3.141592653589793 * 2.13325 / sides + beamRotation);
            final double cos = MathHelper.cos(i % sides * 3.141592653589793 * 2.13325 / sides + beamRotation);
            final double s = sides - 0.99999999;
            final double texX = i % s * (1.0 / s);
            final Vec3D point = pos.copy().radialOffset(this.facing.func_176740_k(), sin, cos, widthStart);
            buffer.func_181662_b(point.x, point.y, point.z).func_187315_a(texX, (fadeReverse ? 0.1 : 1.0) + beamAnimation).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
            point.offset(this.facing, length);
            point.radialOffset(this.facing.func_176740_k(), sin, cos, widthEnd - widthStart);
            buffer.func_181662_b(point.x, point.y, point.z).func_187315_a(texX, beamAnimation).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        }
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public IGLFXHandler getFXHandler() {
        return ReactorBeamFX.FX_HANDLER;
    }
    
    static {
        ReactorBeamFX.fieldBeamColour = (Colour)new ColourARGB(45311);
        ReactorBeamFX.extractBeamColour = (Colour)new ColourARGB(16737792);
        ReactorBeamFX.energyBeamColour = (Colour)new ColourARGB(16711680);
        FX_HANDLER = (IGLFXHandler)new IGLFXHandler() {
            public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
                ResourceHelperDE.bindTexture("textures/particle/reactor_beam.png");
                GlStateManager.func_179129_p();
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179092_a(516, 0.0f);
                if (!DEShaders.useShaders() || !DEConfig.useReactorBeamShaders) {
                    GlStateManager.func_187403_b(3553, 10242, 10497.0f);
                    GlStateManager.func_187403_b(3553, 10243, 10497.0f);
                    GlStateManager.func_179147_l();
                    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
                }
            }
            
            public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
                GlStateManager.func_179092_a(516, 0.1f);
                GlStateManager.func_179089_o();
                if (!DEShaders.useShaders() || !DEConfig.useReactorBeamShaders) {
                    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                }
            }
        };
    }
}
