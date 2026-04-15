// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.actions;

import net.minecraft.entity.player.EntityPlayer;

public interface IActionPlayer<T extends IActionPlayer>
{
    IActionHandler<T> getActionHandler();
    
    EntityPlayer getRepresentingPlayer();
}
