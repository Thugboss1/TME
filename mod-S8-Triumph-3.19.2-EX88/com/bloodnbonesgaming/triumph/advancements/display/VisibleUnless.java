// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.display;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.entity.player.EntityPlayer;
import net.darkhax.gamestages.GameStageHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.advancements.PlayerAdvancements;

public class VisibleUnless extends VisibilityOption
{
    final String string;
    
    public VisibleUnless(final String string) {
        this.string = string.toLowerCase();
    }
    
    @Override
    public Boolean visible(final PlayerAdvancements advancements) {
        if (this.string.contains(":")) {
            final AdvancementManager manager = FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_191949_aK();
            final Advancement advancement = manager.func_192778_a(new ResourceLocation(this.string));
            if (advancement != null && !advancements.func_192747_a(advancement).func_192105_a()) {
                return true;
            }
        }
        else if (!GameStageHelper.hasStage((EntityPlayer)advancements.field_192762_j, this.string)) {
            return false;
        }
        return null;
    }
}
