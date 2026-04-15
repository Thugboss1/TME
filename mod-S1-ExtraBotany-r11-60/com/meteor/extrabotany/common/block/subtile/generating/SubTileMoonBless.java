// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;

public class SubTileMoonBless extends SubTileSunBless
{
    @Override
    public int getColor() {
        return 16776960;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.moonbless;
    }
    
    @Override
    public int getValueForPassiveGeneration() {
        return ConfigHandler.EFF_MOONBLESS;
    }
    
    @Override
    public boolean canGeneratePassively() {
        return !this.supertile.func_145831_w().func_72935_r() && this.ticksExisted % 4 == 0;
    }
}
