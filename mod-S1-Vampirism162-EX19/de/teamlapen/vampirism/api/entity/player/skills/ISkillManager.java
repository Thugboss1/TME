// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.skills;

import java.util.List;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import javax.annotation.Nonnull;

public interface ISkillManager
{
    SkillNode createSkillNode(@Nonnull final SkillNode p0, final ISkill... p1);
    
    SkillNode getRootSkillNode(final IPlayableFaction p0);
    
    List<ISkill> getSkillsForFaction(final IPlayableFaction p0);
}
