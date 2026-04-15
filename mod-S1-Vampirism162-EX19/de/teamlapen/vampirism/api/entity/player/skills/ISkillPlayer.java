// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.skills;

import de.teamlapen.vampirism.api.entity.player.actions.IActionPlayer;

public interface ISkillPlayer<T extends ISkillPlayer> extends IActionPlayer<T>
{
    ISkillHandler<T> getSkillHandler();
}
