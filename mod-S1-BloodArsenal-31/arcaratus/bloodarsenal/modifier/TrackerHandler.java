// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier;

import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import arcaratus.bloodarsenal.registry.BloodArsenalSounds;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import arcaratus.bloodarsenal.registry.ModModifiers;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.iface.IActivatable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import java.util.Random;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodarsenal")
public class TrackerHandler
{
    private static Random rand;
    
    @SubscribeEvent
    public static void onEntityHurt(final LivingHurtEvent event) {
        final DamageSource source = event.getSource();
        final Entity sourceEntity = source.func_76364_f();
        final EntityLivingBase attackedEntity = event.getEntityLiving();
        if (sourceEntity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)sourceEntity;
            final ItemStack modifiableStack = player.func_184614_ca();
            if (modifiableStack.func_77973_b() instanceof IActivatable && ((IActivatable)modifiableStack.func_77973_b()).getActivated(modifiableStack) && !modifiableStack.func_190926_b() && modifiableStack.func_77973_b() instanceof IModifiableItem) {
                final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(modifiableStack);
                final float amount = Math.min(Utils.getModifiedDamage(attackedEntity, event.getSource(), event.getAmount()), attackedEntity.func_110143_aJ());
                modifiable.checkAndIncrementTracker(modifiableStack, ModModifiers.MODIFIER_FLAME);
                if (modifiable.hasModifier(ModModifiers.MODIFIER_CRIT_STRIKER)) {
                    final int level = modifiable.getTrackerForModifier(ModModifiers.MODIFIER_CRIT_STRIKER).getLevel() + 1;
                    if (TrackerHandler.rand.nextInt(10) < level) {
                        modifiable.incrementModifierTracker(modifiableStack, ModModifiers.MODIFIER_CRIT_STRIKER);
                        event.setAmount(amount * (1.0f + level / 2.0f));
                        BloodArsenalUtils.sendPlayerMessage(player, "chat.bloodarsenal.crit", true);
                        player.func_184185_a(BloodArsenalSounds.SOUND_CRIT, 0.2f, 1.0f);
                    }
                }
                if (modifiable.hasModifier(ModModifiers.MODIFIER_VAMPIRIC)) {
                    final float reducedAmount = 1.0f + amount * (modifiable.getTrackerForModifier(ModModifiers.MODIFIER_VAMPIRIC).getLevel() + 1.0f) / 10.0f;
                    if (modifiable.checkAndIncrementTracker(modifiableStack, ModModifiers.MODIFIER_VAMPIRIC, reducedAmount)) {
                        player.func_70691_i(reducedAmount);
                    }
                }
                final float reducedAmount = amount / 4.0f;
                modifiable.checkAndIncrementTracker(modifiableStack, ModModifiers.MODIFIER_BLOODLUST, reducedAmount);
                modifiable.checkAndIncrementTracker(modifiableStack, ModModifiers.MODIFIER_SHARPNESS, reducedAmount);
            }
        }
    }
    
    @SubscribeEvent
    public static void onLivingDrops(final LivingDropsEvent event) {
        final EntityLivingBase attackedEntity = event.getEntityLiving();
        if (event.getLootingLevel() >= 1 && attackedEntity.func_94060_bK() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)attackedEntity.func_94060_bK();
            final ItemStack modifiableStack = player.func_184614_ca();
            if (!modifiableStack.func_190926_b() && modifiableStack.func_77973_b() instanceof IActivatable && ((IActivatable)modifiableStack.func_77973_b()).getActivated(modifiableStack) && modifiableStack.func_77973_b() instanceof IModifiableItem) {
                final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(modifiableStack);
                modifiable.checkAndIncrementTracker(modifiableStack, ModModifiers.MODIFIER_LOOTING);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onLivingXPDrop(final LivingExperienceDropEvent event) {
        if (event.getAttackingPlayer() != null) {
            final EntityPlayer player = event.getAttackingPlayer();
            final ItemStack itemStack = player.func_184614_ca();
            if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IActivatable && ((IActivatable)itemStack.func_77973_b()).getActivated(itemStack) && itemStack.func_77973_b() instanceof IModifiableItem) {
                final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
                if (modifiable.hasModifier(ModModifiers.MODIFIER_XPERIENCED)) {
                    final ModifierTracker xpTracker = modifiable.getTrackerForModifier(ModModifiers.MODIFIER_XPERIENCED);
                    event.setDroppedExperience(event.getOriginalExperience() * (TrackerHandler.rand.nextInt(xpTracker.getLevel() + 2) + 1));
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onXPPickup(final PlayerPickupXpEvent event) {
        if (event.getEntityPlayer() != null) {
            final EntityPlayer player = event.getEntityPlayer();
            final ItemStack itemStack = player.func_184614_ca();
            if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IActivatable && ((IActivatable)itemStack.func_77973_b()).getActivated(itemStack) && itemStack.func_77973_b() instanceof IModifiableItem) {
                final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
                modifiable.checkAndIncrementTracker(itemStack, ModModifiers.MODIFIER_XPERIENCED, event.getOrb().func_70526_d() / 4.0);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onBlockBreak(final BlockEvent.BreakEvent event) {
        if (event.getPlayer() != null) {
            final EntityPlayer player = event.getPlayer();
            final ItemStack itemStack = player.func_184614_ca();
            if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IActivatable && ((IActivatable)itemStack.func_77973_b()).getActivated(itemStack) && itemStack.func_77973_b() instanceof IModifiableItem) {
                final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
                if (modifiable.hasModifier(ModModifiers.MODIFIER_XPERIENCED) && event.getExpToDrop() > 0) {
                    final ModifierTracker xpTracker = modifiable.getTrackerForModifier(ModModifiers.MODIFIER_XPERIENCED);
                    event.setExpToDrop(event.getExpToDrop() * (TrackerHandler.rand.nextInt(xpTracker.getLevel() + 2) + 1));
                }
            }
        }
    }
    
    static {
        TrackerHandler.rand = new Random();
    }
}
