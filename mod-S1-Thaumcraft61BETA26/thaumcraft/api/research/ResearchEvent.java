// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.research;

import thaumcraft.api.capabilities.IPlayerKnowledge;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ResearchEvent extends Event
{
    private final EntityPlayer player;
    
    public ResearchEvent(final EntityPlayer player) {
        this.player = player;
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    public boolean isCancelable() {
        return true;
    }
    
    public static class Knowledge extends ResearchEvent
    {
        private final IPlayerKnowledge.EnumKnowledgeType type;
        private final ResearchCategory category;
        private final int amount;
        
        public Knowledge(final EntityPlayer player, final IPlayerKnowledge.EnumKnowledgeType type, final ResearchCategory category, final int amount) {
            super(player);
            this.type = type;
            this.category = category;
            this.amount = amount;
        }
        
        public IPlayerKnowledge.EnumKnowledgeType getType() {
            return this.type;
        }
        
        public ResearchCategory getCategory() {
            return this.category;
        }
        
        public int getAmount() {
            return this.amount;
        }
    }
    
    public static class Research extends ResearchEvent
    {
        private final String researchKey;
        
        public Research(final EntityPlayer player, final String researchKey) {
            super(player);
            this.researchKey = researchKey;
        }
        
        public String getResearchKey() {
            return this.researchKey;
        }
    }
}
