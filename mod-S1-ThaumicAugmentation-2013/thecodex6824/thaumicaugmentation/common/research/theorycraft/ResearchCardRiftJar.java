// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.research.theorycraft;

import java.util.ArrayList;
import java.util.List;
import thecodex6824.thaumicaugmentation.common.util.WeightedRandom;
import java.util.Collections;
import java.util.Collection;
import thaumcraft.api.research.theorycraft.ResearchTableData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import thaumcraft.api.research.theorycraft.TheorycraftCard;

public class ResearchCardRiftJar extends TheorycraftCard
{
    public int getInspirationCost() {
        return 1;
    }
    
    public boolean isAidOnly() {
        return true;
    }
    
    public String getLocalizedName() {
        return new TextComponentTranslation("thaumicaugmentation.research.card.rift_jar.title", new Object[0]).func_150254_d();
    }
    
    public String getLocalizedText() {
        return new TextComponentTranslation("thaumicaugmentation.research.card.rift_jar.text", new Object[0]).func_150254_d();
    }
    
    public boolean activate(final EntityPlayer player, final ResearchTableData data) {
        final ArrayList<String> choices = data.getAvailableCategories(player);
        CardHelper.removeBlockedCategories(choices);
        choices.removeAll(data.categoriesBlocked);
        final WeightedRandom<String> picker = new WeightedRandom<String>(choices, Collections.nCopies(choices.size(), 1));
        for (int i = 0; i < Math.min(choices.size(), 3); ++i) {
            final String key = picker.get(player.func_70681_au());
            data.categoryTotals.put(key, (int)data.categoryTotals.getOrDefault(key, 0) + player.func_70681_au().nextInt(21) + 10);
        }
        data.penaltyStart += 2;
        return true;
    }
}
