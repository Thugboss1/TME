// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.conditionals;

import jeresources.api.drop.LootDrop;
import net.minecraft.world.storage.loot.properties.EntityProperty;

public interface ICustomEntityProperty extends EntityProperty
{
    void applyProperty(final LootDrop p0);
}
