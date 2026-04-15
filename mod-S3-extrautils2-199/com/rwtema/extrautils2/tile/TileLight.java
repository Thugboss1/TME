// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.asm.Lighting;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.world.World;
import com.rwtema.extrautils2.lighting.ILight;

public class TileLight extends XUTile implements ILight
{
    static final int r = 96;
    public boolean active;
    
    public TileLight() {
        this.active = false;
    }
    
    @Override
    public World getLightWorld() {
        return this.field_145850_b;
    }
    
    private void updateLight() {
        this.field_145850_b.func_147458_c(this.field_174879_c.func_177958_n() - 96, this.field_174879_c.func_177956_o() - 96, this.field_174879_c.func_177952_p() - 96, this.field_174879_c.func_177958_n() + 96, this.field_174879_c.func_177956_o() + 96, this.field_174879_c.func_177952_p() + 96);
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        packet.writeBoolean(this.active);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        final boolean b = packet.readBoolean();
        if (b != this.active) {
            this.active = b;
            this.updateLight();
        }
    }
    
    @Override
    public float getLightOffset(final BlockPos pos, final EnumSkyBlock type) {
        if (!this.active) {
            return 0.0f;
        }
        return (float)Math.max(15 - this.getRange(pos) * 15 / 96, 0);
    }
    
    public int getRange(final BlockPos pos) {
        return Math.abs(this.field_174879_c.func_177958_n() - pos.func_177958_n()) + Math.abs(this.field_174879_c.func_177956_o() - pos.func_177956_o()) + Math.abs(this.field_174879_c.func_177952_p() - pos.func_177952_p());
    }
    
    @Override
    public EnumSkyBlock[] getLightType() {
        return new EnumSkyBlock[] { EnumSkyBlock.BLOCK };
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        Lighting.unregister(this, Lighting.plusLights);
        if (this.field_145850_b.field_72995_K) {
            this.updateLight();
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        Lighting.unregister(this, Lighting.plusLights);
        if (this.field_145850_b.field_72995_K) {
            this.updateLight();
        }
    }
    
    public void onLoad() {
        Lighting.register(this, Lighting.plusLights);
    }
}
