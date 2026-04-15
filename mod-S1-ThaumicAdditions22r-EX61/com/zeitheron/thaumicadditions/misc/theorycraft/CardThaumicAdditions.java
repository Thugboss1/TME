// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.misc.theorycraft;

import thaumcraft.api.research.theorycraft.ResearchTableData;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.TAReconstructed;
import net.minecraft.util.text.translation.I18n;
import java.util.Random;
import net.minecraft.util.text.TextComponentTranslation;
import thaumcraft.api.research.theorycraft.TheorycraftCard;

public class CardThaumicAdditions extends TheorycraftCard
{
    public int getInspirationCost() {
        return 2;
    }
    
    public String getLocalizedName() {
        return new TextComponentTranslation("card.thaumadditions:base.name", new Object[0]).func_150254_d();
    }
    
    public String getLocalizedText() {
        final int min = 21 + new Random(this.getSeed()).nextInt(10);
        final int max = min + new Random(this.getSeed()).nextInt(48) + 1;
        return I18n.func_74837_a("card.thaumadditions:base.text", new Object[] { min, max });
    }
    
    public String getResearchCategory() {
        return TAReconstructed.RES_CAT.key;
    }
    
    public boolean activate(final EntityPlayer player, final ResearchTableData data) {
        final int min = 21 + new Random(this.getSeed()).nextInt(10);
        final int max = min + new Random(this.getSeed()).nextInt(48) + 1;
        data.addTotal(TAReconstructed.RES_CAT.key, min + player.func_70681_au().nextInt(max - min));
        ++data.bonusDraws;
        if (player.func_70681_au().nextFloat() < 0.7f) {
            data.addInspiration(1);
        }
        return true;
    }
}
