// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.botania;

import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import vazkii.botania.api.mana.IManaReceiver;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenPart;

public class TileTaskScreenPartBotania extends TileTaskScreenPart implements IManaReceiver
{
    public boolean isFull() {
        final TileTaskScreenCore screen = this.getScreen();
        return !(screen instanceof TileTaskScreenCoreBotania) || ((TileTaskScreenCoreBotania)screen).isFull();
    }
    
    public void recieveMana(final int mana) {
        final TileTaskScreenCore screen = this.getScreen();
        if (screen instanceof TileTaskScreenCoreBotania) {
            ((TileTaskScreenCoreBotania)screen).recieveMana(mana);
        }
    }
    
    public boolean canRecieveManaFromBursts() {
        return !this.isFull();
    }
    
    public int getCurrentMana() {
        return 0;
    }
}
