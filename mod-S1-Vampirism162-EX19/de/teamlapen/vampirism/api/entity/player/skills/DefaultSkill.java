// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.skills;

import java.util.ArrayList;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import java.util.UUID;
import java.util.Collection;
import javax.annotation.Nonnull;
import java.util.HashMap;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import java.util.Map;
import net.minecraftforge.registries.IForgeRegistryEntry;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public abstract class DefaultSkill<T extends IFactionPlayer> extends IForgeRegistryEntry.Impl<ISkill> implements ISkill
{
    private final Map<IAttribute, AttributeModifier> attributeModifierMap;
    private final IPlayableFaction<T> faction;
    private int renderRow;
    private int renderColumn;
    
    protected DefaultSkill(final IPlayableFaction<T> faction) {
        this.attributeModifierMap = new HashMap<IAttribute, AttributeModifier>();
        this.faction = faction;
    }
    
    @Nonnull
    public IPlayableFaction getFaction() {
        return this.faction;
    }
    
    public int getRenderColumn() {
        return this.renderColumn;
    }
    
    public int getRenderRow() {
        return this.renderRow;
    }
    
    public final void onDisable(final IFactionPlayer player) {
        this.removeAttributesModifiersFromEntity(player.getRepresentingPlayer());
        player.getActionHandler().relockActions(this.getActions());
        if (this.faction.getFactionPlayerInterface().isInstance(player)) {
            this.onDisabled((T)player);
            return;
        }
        throw new IllegalArgumentException("Faction player instance is of wrong class " + player.getClass() + " instead of " + this.faction.getFactionPlayerInterface());
    }
    
    public final void onEnable(final IFactionPlayer player) {
        this.applyAttributesModifiersToEntity(player.getRepresentingPlayer());
        player.getActionHandler().unlockActions(this.getActions());
        if (this.faction.getFactionPlayerInterface().isInstance(player)) {
            this.onEnabled((T)player);
            return;
        }
        throw new IllegalArgumentException("Faction player instance is of wrong class " + player.getClass() + " instead of " + this.faction.getFactionPlayerInterface());
    }
    
    public DefaultSkill<T> registerAttributeModifier(final IAttribute attribute, final String uuid, final double amount, final int operation) {
        final AttributeModifier attributemodifier = new AttributeModifier(UUID.fromString(uuid), this.getRegistryName().toString(), amount, operation);
        this.attributeModifierMap.put(attribute, attributemodifier);
        return this;
    }
    
    public void setRenderPos(final int row, final int column) {
        this.renderRow = row;
        this.renderColumn = column;
    }
    
    public String toString() {
        return this.getRegistryName() + "(" + this.getClass().getSimpleName() + ")";
    }
    
    protected void getActions(final Collection<IAction> list) {
    }
    
    protected void onDisabled(final T player) {
    }
    
    protected void onEnabled(final T player) {
    }
    
    private void applyAttributesModifiersToEntity(final EntityPlayer player) {
        for (final Map.Entry<IAttribute, AttributeModifier> entry : this.attributeModifierMap.entrySet()) {
            final IAttributeInstance iattributeinstance = player.func_110140_aT().func_111151_a((IAttribute)entry.getKey());
            if (iattributeinstance != null) {
                final AttributeModifier attributemodifier = entry.getValue();
                iattributeinstance.func_111124_b(attributemodifier);
                iattributeinstance.func_111121_a(new AttributeModifier(attributemodifier.func_111167_a(), this.getRegistryName().toString(), attributemodifier.func_111164_d(), attributemodifier.func_111169_c()));
            }
        }
    }
    
    private Collection<IAction> getActions() {
        final Collection<IAction> collection = new ArrayList<IAction>();
        this.getActions(collection);
        collection.forEach(iAction -> {
            if (!iAction.getFaction().equals(this.getFaction())) {
                new IllegalArgumentException("Can't register action of faction " + iAction.getFaction() + " for skill of faction" + this.getFaction());
                throw;
            }
            else {
                return;
            }
        });
        return collection;
    }
    
    private void removeAttributesModifiersFromEntity(final EntityPlayer player) {
        for (final Map.Entry<IAttribute, AttributeModifier> entry : this.attributeModifierMap.entrySet()) {
            final IAttributeInstance iattributeinstance = player.func_110140_aT().func_111151_a((IAttribute)entry.getKey());
            if (iattributeinstance != null) {
                iattributeinstance.func_111124_b((AttributeModifier)entry.getValue());
            }
        }
    }
}
