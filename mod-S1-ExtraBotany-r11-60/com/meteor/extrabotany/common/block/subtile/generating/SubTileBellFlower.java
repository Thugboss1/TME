// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.api.subtile.SubTileGeneratingNature;

public class SubTileBellFlower extends SubTileGeneratingNature
{
    private static final int RANGE = 2;
    
    @Override
    public void onUpdate() {
        if (this.redstoneSignal > 0) {
            return;
        }
        super.onUpdate();
        final int baseGen = ConfigHandler.EFF_BELLFLOWER;
        final int baseY = ConfigHandler.BASEY;
        final int y = this.supertile.func_174877_v().func_177956_o();
        final int buff = ConfigHandler.LP_BELLFLOWER ? (this.isEnabled() ? 1 : 0) : 0;
        if (this.getWorld().func_175710_j(this.supertile.func_174877_v()) && y > baseY) {
            final int rain = ConfigHandler.LP_BELLFLOWER ? (this.getWorld().func_72896_J() ? 3 : 0) : 0;
            final int gen = (baseGen + rain + buff) * y / baseY;
            if (this.ticksExisted % 10 == 0) {
                this.mana += gen;
            }
        }
    }
    
    @Override
    public int getRate() {
        return 2;
    }
    
    @Override
    public boolean willConsume() {
        return true;
    }
    
    public int getMaxMana() {
        return 300;
    }
    
    public int getColor() {
        return 16777113;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 2);
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.bellflower;
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return 2;
    }
    
    public boolean isPassiveFlower() {
        return true;
    }
}
