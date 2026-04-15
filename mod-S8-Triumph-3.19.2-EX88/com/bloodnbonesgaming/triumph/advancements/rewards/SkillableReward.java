// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.rewards;

import vazkii.skillable.base.PlayerSkillInfo;
import vazkii.skillable.base.PlayerData;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.skillable.base.PlayerDataHandler;
import vazkii.skillable.skill.Skills;
import vazkii.skillable.skill.Skill;
import net.minecraft.entity.player.EntityPlayerMP;

public class SkillableReward
{
    private final String skill;
    private final int levels;
    
    public SkillableReward(final String skill, final int levels) {
        this.skill = skill;
        this.levels = levels;
    }
    
    public void apply(final EntityPlayerMP player) {
        final Skill skill = Skills.ALL_SKILLS.get(this.skill);
        final PlayerData data = PlayerDataHandler.get((EntityPlayer)player);
        final PlayerSkillInfo info = data.getSkillInfo(skill);
        if (!info.isCapped()) {
            for (int i = 0; i < this.levels && !info.isCapped(); ++i) {
                info.levelUp();
            }
            data.saveAndSync();
        }
    }
}
