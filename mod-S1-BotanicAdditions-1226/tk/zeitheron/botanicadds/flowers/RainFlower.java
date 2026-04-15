// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.flowers;

import tk.zeitheron.botanicadds.init.LexiconBA;
import vazkii.botania.api.lexicon.LexiconEntry;
import tk.zeitheron.botanicadds.flowers.base.Flower;
import tk.zeitheron.botanicadds.flowers.base.SubTilePassiveGen;

@Flower("rain_flower")
public class RainFlower extends SubTilePassiveGen
{
    @Override
    public void generateMana() {
        if (this.getWorld().func_175727_C(this.getPos())) {
            final int delay = this.getDelayBetweenPassiveGeneration();
            if (delay > 0 && this.ticksExisted % delay == 0 && !this.supertile.func_145831_w().field_72995_K) {
                if (this.shouldSyncPassiveGeneration()) {
                    this.sync();
                }
                this.addMana(this.getValueForPassiveGeneration());
            }
        }
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return this.isOnSpecialSoil() ? 1 : 2;
    }
    
    public int getValueForPassiveGeneration() {
        return this.isOnSpecialSoil() ? 2 : 1;
    }
    
    public int getMaxMana() {
        return this.isOnSpecialSoil() ? 400 : 200;
    }
    
    public int getColor() {
        return 367871;
    }
    
    public LexiconEntry getEntry() {
        return LexiconBA.rain_flower;
    }
}
