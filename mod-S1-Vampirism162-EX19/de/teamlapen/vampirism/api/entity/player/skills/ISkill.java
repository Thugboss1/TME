// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.skills;

import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraftforge.registries.IForgeRegistryEntry;

public interface ISkill extends IForgeRegistryEntry<ISkill>
{
    @Nonnull
    IPlayableFaction getFaction();
    
    @SideOnly(Side.CLIENT)
    @Nullable
    ResourceLocation getIconLoc();
    
    @SideOnly(Side.CLIENT)
    String getLocalizedDescription();
    
    @SideOnly(Side.CLIENT)
    int getMinU();
    
    @SideOnly(Side.CLIENT)
    int getMinV();
    
    @Nonnull
    ResourceLocation getRegistryName();
    
    @SideOnly(Side.CLIENT)
    int getRenderColumn();
    
    @SideOnly(Side.CLIENT)
    int getRenderRow();
    
    String getUnlocalizedName();
    
    void onDisable(final IFactionPlayer p0);
    
    void onEnable(final IFactionPlayer p0);
    
    void setRenderPos(final int p0, final int p1);
}
