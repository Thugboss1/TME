// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import vazkii.botania.common.Botania;
import net.minecraft.util.ITickable;

public class TileSpiritShrine extends TileMod implements ITickable
{
    int ticks;
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            if (this.ticks >= 40) {
                final float[][] colors = { { 0.0f, 0.25f, 1.0f }, { 1.0f, 0.0f, 0.2f }, { 0.0f, 1.0f, 0.25f }, { 1.0f, 1.0f, 0.25f }, { 1.0f, 0.25f, 1.0f }, { 0.25f, 1.0f, 1.0f } };
                final int totalSpiritCount = 6;
                final double tickIncrement = 360.0 / totalSpiritCount;
                final int liftTicks = 40 * (totalSpiritCount + 1);
                final int existTicks = liftTicks * 2;
                final int lowerTicks = existTicks + liftTicks;
                if (this.ticks < lowerTicks) {
                    final int speed = 5;
                    double wticks = this.ticks * speed - tickIncrement;
                    final double r = Math.sin(((this.ticks >= liftTicks) ? ((this.ticks - liftTicks) * speed - tickIncrement) : (-tickIncrement)) * 3.141592653589793 / 180.0 * 0.75) + 1.25 + 0.5;
                    final double g = Math.sin(wticks * 3.141592653589793 / 180.0 * 0.55);
                    for (int i = 0; i < totalSpiritCount; ++i) {
                        final double x = this.field_174879_c.func_177958_n() + Math.sin(wticks * 3.141592653589793 / 180.0) * r + 0.5;
                        final double y = this.field_174879_c.func_177956_o() + ((this.ticks > existTicks) ? (40.0 - (this.ticks - existTicks)) : (Math.min(80 + 40 * i, this.ticks) - 40 * (i + 1))) * 0.1;
                        final double z = this.field_174879_c.func_177952_p() + Math.cos(wticks * 3.141592653589793 / 180.0) * r + 0.5;
                        wticks += tickIncrement;
                        final float[] colorsfx = colors[(i >= colors.length) ? 0 : i];
                        Botania.proxy.wispFX(x, y, z, colorsfx[0], colorsfx[1], colorsfx[2], 0.85f, (float)g * 0.05f, 0.25f);
                        Botania.proxy.wispFX(x, y, z, colorsfx[0], colorsfx[1], colorsfx[2], (float)Math.random() * 0.1f + 0.1f, (float)(Math.random() - 0.5) * 0.05f, (float)(Math.random() - 0.5) * 0.05f, (float)(Math.random() - 0.5) * 0.05f, 0.9f);
                    }
                }
            }
            ++this.ticks;
        }
    }
}
