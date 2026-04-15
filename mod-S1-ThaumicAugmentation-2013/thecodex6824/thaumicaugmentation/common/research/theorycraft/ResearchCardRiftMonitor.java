// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.research.theorycraft;

import thaumcraft.api.research.theorycraft.ResearchTableData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import thaumcraft.api.research.theorycraft.TheorycraftCard;

public class ResearchCardRiftMonitor extends TheorycraftCard
{
    public int getInspirationCost() {
        return 1;
    }
    
    public boolean isAidOnly() {
        return true;
    }
    
    public String getResearchCategory() {
        return "ELDRITCH";
    }
    
    public String getLocalizedName() {
        return new TextComponentTranslation("thaumicaugmentation.research.card.rift_monitor.title", new Object[0]).func_150254_d();
    }
    
    public String getLocalizedText() {
        return new TextComponentTranslation("thaumicaugmentation.research.card.rift_monitor.text", new Object[0]).func_150254_d();
    }
    
    public boolean activate(final EntityPlayer player, final ResearchTableData data) {
        data.addTotal("ELDRITCH", player.func_70681_au().nextInt(21) + 20);
        ++data.bonusDraws;
        return true;
    }
}
