// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.tinkerconstruct;

import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class Mind extends AbstractTrait
{
    public static final Mind mind;
    
    public Mind() {
        super("mind", 16768045);
    }
    
    public void miningSpeed(final ItemStack tool, final PlayerEvent.BreakSpeed event) {
        event.setNewSpeed(event.getNewSpeed() * 1.5f);
    }
    
    static {
        mind = new Mind();
    }
}
