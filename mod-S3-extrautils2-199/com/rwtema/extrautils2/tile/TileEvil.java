// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.asm.Lighting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;
import com.rwtema.extrautils2.lighting.ILight;

public class TileEvil extends XUTile implements ILight, ITESRHook
{
    NBTSerializable.Float range;
    
    public TileEvil() {
        this.range = this.registerNBT("Range", new NBTSerializable.Float(96.0f));
    }
    
    @Override
    public World getLightWorld() {
        return this.field_145850_b;
    }
    
    @Override
    public float getLightOffset(final BlockPos lightPos, final EnumSkyBlock type) {
        final int dx = lightPos.func_177958_n() - this.field_174879_c.func_177958_n();
        final int dz = lightPos.func_177952_p() - this.field_174879_c.func_177952_p();
        final int dy = lightPos.func_177956_o() - this.field_174879_c.func_177956_o();
        float ri = (float)(dx * dx + dy * dy + dz * dz);
        final float value = this.range.value;
        if (ri >= value * value) {
            return 0.0f;
        }
        ri = MathHelper.func_76129_c(ri);
        float r = value - ri;
        if (r > 16.0f) {
            r = 16.0f;
        }
        final float v = (float)Math.atan2(dx, dz);
        final float v2 = (1.0f + MathHelper.func_76134_b(ri / 8.0f + v * 10.0f)) / 2.0f;
        return -Math.min(r * v2, r) + Math.min(0.0f, -(value / 3.0f) + ri);
    }
    
    @Override
    public EnumSkyBlock[] getLightType() {
        return new EnumSkyBlock[] { EnumSkyBlock.BLOCK, EnumSkyBlock.SKY };
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        Lighting.unregister(this, Lighting.negLights);
        if (this.field_145850_b.field_72995_K) {
            this.updateLight();
        }
    }
    
    public void onLoad() {
        Lighting.register(this, Lighting.negLights);
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        Lighting.unregister(this, Lighting.negLights);
        if (this.field_145850_b.field_72995_K) {
            this.updateLight();
        }
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        packet.writeFloat(this.range.value);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.range.value = packet.readFloat();
        this.updateLight();
    }
    
    private void updateLight() {
        final int r = (int)Math.ceil(this.range.value);
        this.field_145850_b.func_147458_c(this.field_174879_c.func_177958_n() - r, this.field_174879_c.func_177956_o() - r, this.field_174879_c.func_177952_p() - r, this.field_174879_c.func_177958_n() + r, this.field_174879_c.func_177956_o() + r, this.field_174879_c.func_177952_p() + r);
    }
    
    @Override
    public void render(final IBlockAccess world, final BlockPos pos, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final IVertexBuffer renderer, final BlockRendererDispatcher blockRenderer) {
    }
    
    @Override
    public void preRender(final int destroyStage) {
    }
    
    @Override
    public void postRender(final int destroyStage) {
    }
}
