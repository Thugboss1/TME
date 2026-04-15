// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import vazkii.botania.common.Botania;
import vazkii.botania.api.mana.IClientManaHandler;
import vazkii.botania.common.block.tile.TileMod;

public class TileManaVoid extends TileMod implements IClientManaHandler
{
    public int getCurrentMana() {
        return 0;
    }
    
    public boolean isFull() {
        return false;
    }
    
    public void recieveMana(final int mana) {
        if (mana > 0) {
            for (int i = 0; i < 10; ++i) {
                Botania.proxy.sparkleFX(this.field_174879_c.func_177958_n() + Math.random(), this.field_174879_c.func_177956_o() + Math.random(), this.field_174879_c.func_177952_p() + Math.random(), 0.2f, 0.2f, 0.2f, 0.7f + 0.5f * (float)Math.random(), 5);
            }
        }
    }
    
    public boolean canRecieveManaFromBursts() {
        return true;
    }
}
