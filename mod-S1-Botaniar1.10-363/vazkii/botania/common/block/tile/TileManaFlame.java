// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.Botania;
import net.minecraft.util.ITickable;

public class TileManaFlame extends TileMod implements ITickable
{
    private static final String TAG_COLOR = "color";
    private int color;
    private int lightColor;
    
    public TileManaFlame() {
        this.color = 2162464;
        this.lightColor = -1;
    }
    
    public void setColor(final int color) {
        this.color = color;
    }
    
    public int getColor() {
        return this.color;
    }
    
    public void func_73660_a() {
        final float c = 0.3f;
        if (this.field_145850_b.field_72995_K && Math.random() < c) {
            final float v = 0.1f;
            float r = (this.color >> 16 & 0xFF) / 255.0f;
            float g = (this.color >> 8 & 0xFF) / 255.0f;
            float b = (this.color & 0xFF) / 255.0f;
            final double luminance = 0.2126 * r + 0.7152 * g + 0.0722 * b;
            if (luminance < v) {
                r += (float)Math.random() * 0.125f;
                g += (float)Math.random() * 0.125f;
                b += (float)Math.random() * 0.125f;
            }
            final float w = 0.15f;
            final float h = 0.05f;
            final double x = this.field_174879_c.func_177958_n() + 0.5 + (Math.random() - 0.5) * w;
            final double y = this.field_174879_c.func_177956_o() + 0.25 + (Math.random() - 0.5) * h;
            final double z = this.field_174879_c.func_177952_p() + 0.5 + (Math.random() - 0.5) * w;
            final float s = 0.2f + (float)Math.random() * 0.1f;
            final float m = 0.03f + (float)Math.random() * 0.015f;
            Botania.proxy.wispFX(x, y, z, r, g, b, s, -m);
        }
    }
    
    public int getLightColor() {
        if (this.lightColor == -1) {
            this.lightColor = 16777215;
        }
        return this.lightColor;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("color", this.color);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.color = cmp.func_74762_e("color");
    }
}
