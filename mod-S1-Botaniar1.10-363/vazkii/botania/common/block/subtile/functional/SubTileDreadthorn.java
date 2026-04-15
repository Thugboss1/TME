// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.Entity;
import java.util.function.Predicate;

public class SubTileDreadthorn extends SubTileBellethorn
{
    @Override
    public int getColor() {
        return 2493253;
    }
    
    @Override
    public Predicate<Entity> getSelector() {
        return var1 -> var1 instanceof EntityAnimal && !((EntityAnimal)var1).func_70631_g_();
    }
    
    @Override
    public int getManaCost() {
        return 30;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.dreadthorne;
    }
}
