// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitAmbitious extends AbstractArmorTrait
{
    public TraitAmbitious() {
        super("ambitious", 16777215);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onLivingXPDrop(final LivingExperienceDropEvent evt) {
        final int xpToDrop = evt.getDroppedExperience();
        if (xpToDrop > 0) {
            final int addXP = getXpToAdd(evt.getAttackingPlayer());
            if (addXP > 0) {
                evt.setDroppedExperience(addXP + xpToDrop);
            }
        }
    }
    
    @SubscribeEvent
    public void onBlockBreak(final BlockEvent.BreakEvent evt) {
        final int xpToDrop = evt.getExpToDrop();
        if (xpToDrop > 0) {
            final int addXP = getXpToAdd(evt.getPlayer());
            if (addXP > 0) {
                evt.setExpToDrop(xpToDrop + addXP);
            }
        }
    }
    
    private static int getXpToAdd(final EntityPlayer player) {
        final int level = (int)ArmorHelper.getArmorAbilityLevel(player, ArmorTraits.ambitious.identifier);
        return (level > 0) ? (TraitAmbitious.random.nextInt(level * 2 + 1) + 2) : 0;
    }
}
