// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import net.minecraft.init.Blocks;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Predicate;
import vazkii.botania.api.BotaniaAPI;
import java.util.Map;

public class SubTileOrechidIgnem extends SubTileOrechid
{
    private static final int COST = 20000;
    
    @Override
    public boolean canOperate() {
        return this.supertile.func_145831_w().field_73011_w.func_177495_o();
    }
    
    @Override
    public Map<String, Integer> getOreMap() {
        return BotaniaAPI.oreWeightsNether;
    }
    
    @Override
    public Predicate<IBlockState> getReplaceMatcher() {
        return (Predicate<IBlockState>)(state -> state.func_177230_c() == Blocks.field_150424_aL);
    }
    
    @Override
    public int getCost() {
        return 20000;
    }
    
    @Override
    public int getColor() {
        return 11415600;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.orechidIgnem;
    }
}
