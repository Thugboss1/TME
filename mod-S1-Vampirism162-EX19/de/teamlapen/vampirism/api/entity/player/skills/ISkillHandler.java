// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.skills;

public interface ISkillHandler<T extends ISkillPlayer>
{
    Result canSkillBeEnabled(final ISkill p0);
    
    void disableSkill(final ISkill p0);
    
    void enableSkill(final ISkill p0);
    
    int getLeftSkillPoints();
    
    boolean isNodeEnabled(final SkillNode p0);
    
    boolean isSkillEnabled(final ISkill p0);
    
    void resetSkills();
    
    public enum Result
    {
        OK, 
        ALREADY_ENABLED, 
        PARENT_NOT_ENABLED, 
        NOT_FOUND, 
        NO_POINTS, 
        OTHER_NODE_SKILL;
    }
}
