// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.research.theorycraft;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.Iterator;
import thaumcraft.api.research.theorycraft.ResearchTableData;
import net.minecraft.entity.player.EntityPlayer;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileInspirationEngine;
import com.verdantartifice.thaumicwonders.common.tiles.devices.IResearchEngine;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;

public class CardInducedInspiration extends AbstractResearchEngineCard
{
    private String category;
    private int amount;
    
    public CardInducedInspiration() {
        this.category = null;
    }
    
    public NBTTagCompound serialize() {
        final NBTTagCompound nbt = super.serialize();
        nbt.func_74778_a("cat", this.category);
        nbt.func_74768_a("amt", this.amount);
        return nbt;
    }
    
    public void deserialize(final NBTTagCompound nbt) {
        super.deserialize(nbt);
        this.category = nbt.func_74779_i("cat");
        this.amount = nbt.func_74762_e("amt");
    }
    
    public String getResearchCategory() {
        return this.category;
    }
    
    @Override
    protected int getResearchAmount(final Random rng) {
        return this.amount;
    }
    
    @Override
    protected Class<? extends IResearchEngine> getEngineTileClass() {
        return TileInspirationEngine.class;
    }
    
    @Override
    public boolean initialize(final EntityPlayer player, final ResearchTableData data) {
        if (!super.initialize(player, data)) {
            return false;
        }
        if (data.categoryTotals.size() < 1) {
            return false;
        }
        int highestValue = 0;
        String highestKey = "";
        for (final String category : data.categoryTotals.keySet()) {
            final int value = data.getTotal(category);
            if (value > highestValue) {
                highestValue = value;
                highestKey = category;
            }
        }
        this.category = highestKey;
        this.amount = 5 + highestValue / 3;
        return true;
    }
    
    public String getLocalizedName() {
        return new TextComponentTranslation("card.induced_inspiration.name", new Object[0]).func_150260_c();
    }
    
    public String getLocalizedText() {
        return new TextComponentTranslation("card.induced_inspiration.text", new Object[] { this.amount, TextFormatting.BOLD + new TextComponentTranslation("tc.research_category." + this.category, new Object[0]).func_150254_d() + TextFormatting.RESET }).func_150260_c();
    }
}
