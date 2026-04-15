// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.thaumcraft.research;

import java.util.Random;
import thaumicenergistics.init.ModGlobals;
import thaumcraft.api.research.theorycraft.ResearchTableData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.resources.I18n;
import thaumcraft.api.research.theorycraft.TheorycraftCard;

public class CardTinkerAE extends TheorycraftCard
{
    public int getInspirationCost() {
        return 1;
    }
    
    public String getLocalizedName() {
        return I18n.func_135052_a("card.tinkerae.name", new Object[0]);
    }
    
    public String getLocalizedText() {
        return I18n.func_135052_a("card.tinkerae.text", new Object[0]);
    }
    
    public boolean activate(final EntityPlayer player, final ResearchTableData data) {
        data.addTotal(ModGlobals.RESEARCH_CATEGORY, new Random().nextInt(15) + 10);
        return true;
    }
}
