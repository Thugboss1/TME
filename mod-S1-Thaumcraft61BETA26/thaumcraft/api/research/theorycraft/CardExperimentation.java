// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.research.theorycraft;

import net.minecraft.util.math.MathHelper;
import thaumcraft.api.research.ResearchCategories;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;

public class CardExperimentation extends TheorycraftCard
{
    @Override
    public int getInspirationCost() {
        return 2;
    }
    
    @Override
    public String getLocalizedName() {
        return new TextComponentTranslation("card.experimentation.name", new Object[0]).func_150260_c();
    }
    
    @Override
    public String getLocalizedText() {
        return new TextComponentTranslation("card.experimentation.text", new Object[0]).func_150260_c();
    }
    
    @Override
    public boolean activate(final EntityPlayer player, final ResearchTableData data) {
        try {
            final String[] s = ResearchCategories.researchCategories.keySet().toArray(new String[0]);
            final String cat = s[player.func_70681_au().nextInt(s.length)];
            data.addTotal(cat, MathHelper.func_76136_a(player.func_70681_au(), 15, 30));
            data.addTotal("BASICS", MathHelper.func_76136_a(player.func_70681_au(), 1, 10));
        }
        catch (final Exception e) {
            return false;
        }
        return true;
    }
}
