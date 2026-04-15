// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.factions;

import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.capabilities.Capability;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public class PlayableFaction<T extends IFactionPlayer> extends Faction<T> implements IPlayableFaction<T>
{
    private final int highestLevel;
    private final Capability<T> playerCapability;
    private final ResourceLocation key;
    private boolean renderLevel;
    
    PlayableFaction(final String name, final Class<T> entityInterface, final int color, final ResourceLocation key, final Capability<T> playerCapability, final int highestLevel) {
        super(name, entityInterface, color);
        this.renderLevel = true;
        this.highestLevel = highestLevel;
        this.playerCapability = playerCapability;
        this.key = key;
    }
    
    @Override
    public Class<T> getFactionPlayerInterface() {
        return this.entityInterface;
    }
    
    @Override
    public int getHighestReachableLevel() {
        return this.highestLevel;
    }
    
    @Override
    public ResourceLocation getKey() {
        return this.key;
    }
    
    @Override
    public T getPlayerCapability(final EntityPlayer player) {
        return (T)player.getCapability((Capability)this.playerCapability, (EnumFacing)null);
    }
    
    @Override
    public boolean renderLevel() {
        return this.renderLevel;
    }
    
    @Override
    public PlayableFaction<T> setRenderLevel(final boolean render) {
        this.renderLevel = render;
        return this;
    }
    
    @Override
    public String toString() {
        return "PlayableFaction{playerCapability='" + this.playerCapability + '\'' + "name='" + this.name + '\'' + '}';
    }
}
