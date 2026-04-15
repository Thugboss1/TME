// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.event;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.entity.player.EntityPlayerMP;
import thecodex6824.thaumicaugmentation.common.network.PacketAugmentableItemSync;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumHand;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;

public final class AugmentEventHelper
{
    private AugmentEventHelper() {
    }
    
    public static void fireEquipEvent(final IAugmentableItem cap, final Entity entity) {
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                aug.onEquip(entity);
            }
        }
    }
    
    public static void fireUnequipEvent(final IAugmentableItem cap, final Entity entity) {
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                aug.onUnequip(entity);
            }
        }
    }
    
    public static boolean fireCastPreEvent(final IAugmentableItem cap, final ItemStack caster, final FocusWrapper focusPackage, final Entity entity) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onCastPre(caster, focusPackage, entity);
            }
        }
        return res;
    }
    
    public static void fireCastPostEvent(final IAugmentableItem cap, final ItemStack caster, final FocusWrapper focusPackage, final Entity entity) {
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                aug.onCastPost(caster, focusPackage, entity);
            }
        }
    }
    
    public static boolean fireHurtEntityEvent(final IAugmentableItem cap, final Entity attacker, final Entity attacked) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onHurtEntity(attacker, attacked);
            }
        }
        return res;
    }
    
    public static boolean fireHurtByEntityEvent(final IAugmentableItem cap, final Entity attacked, final Entity attacker) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onHurt(attacked, attacker);
            }
        }
        return res;
    }
    
    public static boolean fireDamageEntityEvent(final IAugmentableItem cap, final Entity attacker, final Entity attacked) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onDamagedEntity(attacker, attacked);
            }
        }
        return res;
    }
    
    public static boolean fireDamagedByEntityEvent(final IAugmentableItem cap, final Entity attacked, final Entity attacker) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onDamaged(attacked, attacker);
            }
        }
        return res;
    }
    
    public static boolean fireInteractEntityEvent(final IAugmentableItem cap, final Entity user, final ItemStack used, final Entity target, final EnumHand hand) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onInteractEntity(user, used, target, hand);
            }
        }
        return res;
    }
    
    public static boolean fireInteractBlockEvent(final IAugmentableItem cap, final Entity user, final ItemStack used, final BlockPos target, final EnumFacing face, final EnumHand hand) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onInteractBlock(user, used, target, face, hand);
            }
        }
        return res;
    }
    
    public static boolean fireInteractAirEvent(final IAugmentableItem cap, final Entity user, final ItemStack used, final EnumHand hand) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onInteractAir(user, used, hand);
            }
        }
        return res;
    }
    
    public static boolean fireUseItemEvent(final IAugmentableItem cap, final Entity user, final ItemStack used) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onUseItem(user, used);
            }
        }
        return res;
    }
    
    public static boolean fireTickEvent(final IAugmentableItem cap, final Entity entity) {
        boolean res = false;
        for (final ItemStack a : cap.getAllAugments()) {
            final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug != null) {
                res |= aug.onTick(entity);
            }
        }
        return res;
    }
    
    public static void handleSync(final IAugmentableItem cap, final Entity entity, final int index) {
        if (!entity.func_130014_f_().field_72995_K) {
            boolean sync = false;
            for (final ItemStack a : cap.getAllAugments()) {
                final IAugment aug = (IAugment)a.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                if (aug != null && aug.shouldSync()) {
                    sync = true;
                    break;
                }
            }
            if (sync) {
                final PacketAugmentableItemSync syncPacket = new PacketAugmentableItemSync(entity.func_145782_y(), index, cap.getSyncNBT());
                if (entity instanceof EntityPlayerMP) {
                    TANetwork.INSTANCE.sendTo((IMessage)syncPacket, (EntityPlayerMP)entity);
                }
                TANetwork.INSTANCE.sendToAllTracking((IMessage)syncPacket, entity);
            }
        }
    }
}
