// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import java.util.Set;
import java.util.HashMap;
import java.util.WeakHashMap;
import com.rwtema.extrautils2.asm.Lighting;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.world.chunk.Chunk;
import com.rwtema.extrautils2.utils.helpers.LightMathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.lighting.ILight;

public class TileSun extends TilePower implements ILight
{
    private static final int range = 120;
    
    @Override
    public World getLightWorld() {
        return this.field_145850_b;
    }
    
    @Override
    public float getLightOffset(final BlockPos lightPos, final EnumSkyBlock type) {
        final float dx = (float)(lightPos.func_177958_n() - this.field_174879_c.func_177958_n());
        final float dy = (float)(lightPos.func_177956_o() - this.field_174879_c.func_177956_o());
        final float dz = (float)(lightPos.func_177952_p() - this.field_174879_c.func_177952_p());
        final float mH = 1.0f - LightMathHelper.approxSqrt(dx * dx + dy * dy + dz * dz, 14400.0f);
        if (mH < 0.06666665f) {
            return 0.0f;
        }
        final Chunk chunk = this.field_145850_b.func_175726_f(lightPos);
        final int lightFor = chunk.func_177413_a(EnumSkyBlock.SKY, lightPos);
        return 0.0f;
    }
    
    public float sqr(final float a) {
        return a * a;
    }
    
    @Override
    public EnumSkyBlock[] getLightType() {
        return new EnumSkyBlock[] { EnumSkyBlock.BLOCK };
    }
    
    @Override
    public void onPowerChanged() {
        this.markForUpdate();
    }
    
    @Override
    public float getPower() {
        return 16.0f;
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        final boolean b = packet.readBoolean();
        if (b != this.active) {
            this.active = b;
            this.updateLight();
        }
    }
    
    private void updateLight() {
        this.field_145850_b.func_147458_c(this.field_174879_c.func_177958_n() - 120, this.field_174879_c.func_177956_o() - 120, this.field_174879_c.func_177952_p() - 120, this.field_174879_c.func_177958_n() + 120, this.field_174879_c.func_177956_o() + 120, this.field_174879_c.func_177952_p() + 120);
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        Lighting.unregister(this, this.getLightMap());
        if (this.field_145850_b.field_72995_K) {
            this.updateLight();
        }
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        Lighting.unregister(this, this.getLightMap());
        if (this.field_145850_b.field_72995_K) {
            this.updateLight();
        }
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        Lighting.register(this, this.getLightMap());
    }
    
    protected WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>> getLightMap() {
        return Lighting.plusLights;
    }
}
