// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import vazkii.botania.common.Botania;
import com.google.common.base.Predicates;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.util.ITickable;
import vazkii.botania.common.block.tile.TileMod;

public class TileManaDetector extends TileMod implements ITickable
{
    public void func_73660_a() {
        final boolean state = (boolean)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.POWERED);
        final boolean expectedState = this.field_145850_b.func_175647_a((Class)EntityThrowable.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)IManaBurst.class)).size() != 0;
        if (state != expectedState && !this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_180501_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)expectedState), 3);
        }
        if (expectedState) {
            for (int i = 0; i < 4; ++i) {
                Botania.proxy.sparkleFX(this.field_174879_c.func_177958_n() + Math.random(), this.field_174879_c.func_177956_o() + Math.random(), this.field_174879_c.func_177952_p() + Math.random(), 1.0f, 0.2f, 0.2f, 0.7f + 0.5f * (float)Math.random(), 5);
            }
        }
    }
}
