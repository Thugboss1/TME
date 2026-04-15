// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.minions.commands;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.util.MinionHelper;
import de.teamlapen.vampirism.api.entity.minions.IMinion;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.minions.IMinionCommand;

public abstract class DefaultMinionCommand implements IMinionCommand
{
    protected final EntityCreature minionEntity;
    protected final IMinion minion;
    private final int id;
    
    public DefaultMinionCommand(final int id, final IMinion minion) {
        this.id = id;
        this.minion = minion;
        this.minionEntity = MinionHelper.entity(minion);
    }
    
    @Override
    public boolean canBeActivated() {
        return true;
    }
    
    @Override
    public ResourceLocation getIconLoc() {
        return null;
    }
    
    @Override
    public int getId() {
        return this.id;
    }
    
    @Override
    public boolean shouldPickupItem(@Nonnull final ItemStack item) {
        return false;
    }
    
    @Override
    public String toString() {
        return this.getUnlocalizedName() + ":" + this.id;
    }
}
