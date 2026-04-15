// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import vazkii.botania.common.Botania;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.util.ITickable;

public class TileStarfield extends TileMod implements ITickable
{
    public void func_73660_a() {
        boolean state = (boolean)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.POWERED);
        if (!this.field_145850_b.field_72995_K) {
            final boolean newState = !this.field_145850_b.func_72935_r();
            if (newState != state) {
                this.field_145850_b.func_180501_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)newState), 3);
                state = newState;
            }
        }
        if (state) {
            final double radius = 512.0;
            for (int iter = 2, i = 0; i < iter; ++i) {
                final double x = this.field_174879_c.func_177958_n() + 0.5 + (Math.random() - 0.5) * radius;
                final double y = Math.min(256, this.field_174879_c.func_177956_o() + Botania.proxy.getClientRenderDistance() * 16);
                final double z = this.field_174879_c.func_177952_p() + 0.5 + (Math.random() - 0.5) * radius;
                final float w = 0.6f;
                final float c = 1.0f - w;
                final float r = w + (float)Math.random() * c;
                final float g = w + (float)Math.random() * c;
                final float b = w + (float)Math.random() * c;
                final float s = 20.0f + (float)Math.random() * 20.0f;
                final int m = 50;
                Botania.proxy.sparkleFX(x, y, z, r, g, b, s, m);
            }
        }
    }
}
