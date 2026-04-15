// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import net.minecraft.world.storage.loot.properties.EntityProperty;
import net.minecraft.world.storage.loot.properties.EntityOnFire;
import jeresources.api.conditionals.ICustomEntityProperty;
import net.minecraft.world.storage.loot.conditions.EntityHasProperty;
import net.minecraft.world.storage.loot.conditions.RandomChanceWithLooting;
import net.minecraft.world.storage.loot.conditions.RandomChance;
import jeresources.api.conditionals.Conditional;
import net.minecraft.world.storage.loot.conditions.KilledByPlayer;
import jeresources.api.drop.LootDrop;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class LootConditionHelper
{
    public static void applyCondition(final LootCondition condition, final LootDrop lootDrop) {
        if (condition instanceof KilledByPlayer) {
            lootDrop.addConditional(Conditional.playerKill);
        }
        else if (condition instanceof RandomChance) {
            lootDrop.chance = ((RandomChance)condition).field_186630_a;
        }
        else if (condition instanceof RandomChanceWithLooting) {
            lootDrop.chance = ((RandomChanceWithLooting)condition).field_186627_a;
            lootDrop.addConditional(Conditional.affectedByLooting);
        }
        else if (condition instanceof EntityHasProperty) {
            for (final EntityProperty property : ((EntityHasProperty)condition).field_186623_a) {
                if (property instanceof ICustomEntityProperty) {
                    ((ICustomEntityProperty)property).applyProperty(lootDrop);
                }
                else if (property instanceof EntityOnFire) {
                    lootDrop.addConditional(Conditional.burning);
                }
            }
        }
    }
}
