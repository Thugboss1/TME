// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.skills;

import de.teamlapen.vampirism.api.VampirismAPI;
import java.util.List;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraftforge.fml.common.eventhandler.Event;

public class SkillEvent extends Event
{
    public final IPlayableFaction faction;
    
    private SkillEvent(final IPlayableFaction faction) {
        this.faction = faction;
    }
    
    public static class AddSkills extends SkillEvent
    {
        private final List<ISkill> skills;
        
        public AddSkills(final IPlayableFaction faction, final List<ISkill> skills) {
            super(faction, null);
            this.skills = skills;
        }
        
        public List<ISkill> getSkills() {
            return this.skills;
        }
    }
    
    public static class CreatedNode extends SkillEvent
    {
        private final SkillNode node;
        
        public CreatedNode(final IPlayableFaction faction, final SkillNode node) {
            super(faction, null);
            this.node = node;
        }
        
        public void createChild(final ISkill... skills) {
            VampirismAPI.skillManager().createSkillNode(this.node, skills);
        }
        
        public SkillNode getNode() {
            return this.node;
        }
    }
}
