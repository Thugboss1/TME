// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.research.theorycraft;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;

public class CardRethink extends TheorycraftCard
{
    @Override
    public boolean initialize(final EntityPlayer player, final ResearchTableData data) {
        int a = 0;
        for (final String category : data.categoryTotals.keySet()) {
            a += data.getTotal(category);
        }
        return a >= 10;
    }
    
    @Override
    public int getInspirationCost() {
        return -1;
    }
    
    @Override
    public String getLocalizedName() {
        return new TextComponentTranslation("card.rethink.name", new Object[0]).func_150260_c();
    }
    
    @Override
    public String getLocalizedText() {
        return new TextComponentTranslation("card.rethink.text", new Object[0]).func_150260_c();
    }
    
    @Override
    public boolean activate(final EntityPlayer player, final ResearchTableData data) {
        if (!this.initialize(player, data)) {
            return false;
        }
        int a = 0;
        for (final String category : data.categoryTotals.keySet()) {
            a += data.getTotal(category);
        }
        a = Math.min(a, 10);
        int tries = 0;
        while (a > 0 && tries < 1000) {
            ++tries;
            for (final String category2 : data.categoryTotals.keySet()) {
                data.addTotal(category2, -1);
                if (--a <= 0) {
                    break;
                }
                if (!data.hasTotal(category2)) {
                    break;
                }
            }
        }
        ++data.bonusDraws;
        data.addTotal("BASICS", MathHelper.func_76136_a(player.func_70681_au(), 1, 10));
        return true;
    }
}
