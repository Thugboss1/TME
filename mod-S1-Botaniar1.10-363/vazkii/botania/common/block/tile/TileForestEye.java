// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.util.ITickable;

public class TileForestEye extends TileMod implements ITickable
{
    public int entities;
    
    public TileForestEye() {
        this.entities = 0;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final int range = 6;
        final int entityCount = this.field_145850_b.func_72872_a((Class)EntityAnimal.class, new AxisAlignedBB(this.field_174879_c.func_177982_a(-range, -range, -range), this.field_174879_c.func_177982_a(range + 1, range + 1, range + 1))).size();
        if (entityCount != this.entities) {
            this.entities = entityCount;
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
        }
    }
}
