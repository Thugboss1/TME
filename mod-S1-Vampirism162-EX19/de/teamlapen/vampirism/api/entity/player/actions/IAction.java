// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.actions;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import net.minecraftforge.registries.IForgeRegistryEntry;

public interface IAction extends IForgeRegistryEntry<IAction>
{
    PERM canUse(final IFactionPlayer p0);
    
    int getCooldown();
    
    @Nonnull
    IPlayableFaction getFaction();
    
    @SideOnly(Side.CLIENT)
    ResourceLocation getIconLoc();
    
    @SideOnly(Side.CLIENT)
    int getMinU();
    
    @SideOnly(Side.CLIENT)
    int getMinV();
    
    String getUnlocalizedName();
    
    boolean onActivated(final IFactionPlayer p0);
    
    public enum PERM
    {
        ALLOWED, 
        DISABLED, 
        NOT_UNLOCKED, 
        DISALLOWED, 
        COOLDOWN;
    }
}
