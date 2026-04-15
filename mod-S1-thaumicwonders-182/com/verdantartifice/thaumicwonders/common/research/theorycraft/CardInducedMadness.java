// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.research.theorycraft;

import net.minecraft.util.text.TextComponentTranslation;
import thaumcraft.api.capabilities.IPlayerWarp;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.research.theorycraft.ResearchTableData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileMadnessEngine;
import com.verdantartifice.thaumicwonders.common.tiles.devices.IResearchEngine;

public class CardInducedMadness extends AbstractResearchEngineCard
{
    @Override
    protected Class<? extends IResearchEngine> getEngineTileClass() {
        return TileMadnessEngine.class;
    }
    
    public String getResearchCategory() {
        return "ELDRITCH";
    }
    
    @Override
    protected int getResearchAmount(final Random rng) {
        return MathHelper.func_76136_a(rng, 20, 25);
    }
    
    @Override
    public boolean activate(final EntityPlayer player, final ResearchTableData data) {
        if (super.activate(player, data)) {
            ThaumcraftApi.internalMethods.addWarpToPlayer(player, 1, IPlayerWarp.EnumWarpType.NORMAL);
            ThaumcraftApi.internalMethods.addWarpToPlayer(player, 5, IPlayerWarp.EnumWarpType.TEMPORARY);
            return true;
        }
        return false;
    }
    
    public String getLocalizedName() {
        return new TextComponentTranslation("card.induced_madness.name", new Object[0]).func_150260_c();
    }
    
    public String getLocalizedText() {
        return new TextComponentTranslation("card.induced_madness.text", new Object[0]).func_150260_c();
    }
}
