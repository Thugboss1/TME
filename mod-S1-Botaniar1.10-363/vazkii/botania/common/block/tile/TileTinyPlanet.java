// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import vazkii.botania.common.item.equipment.bauble.ItemTinyPlanet;
import net.minecraft.util.ITickable;

public class TileTinyPlanet extends TileMod implements ITickable
{
    public void func_73660_a() {
        ItemTinyPlanet.applyEffect(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
    }
}
