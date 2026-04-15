// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;

public class SubTileJiyuulia extends SubTileTangleberrie
{
    @Override
    double getMaxDistance() {
        return 0.0;
    }
    
    @Override
    double getRange() {
        return 8.0;
    }
    
    @Override
    float getMotionVelocity() {
        return -super.getMotionVelocity() * 2.0f;
    }
    
    @Override
    public int getColor() {
        return 12425930;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.jiyuulia;
    }
}
