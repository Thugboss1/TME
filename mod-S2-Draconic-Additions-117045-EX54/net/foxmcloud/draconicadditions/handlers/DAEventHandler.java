// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.handlers;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.foxmcloud.draconicadditions.CommonMethods;
import net.minecraft.potion.Potion;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.foxmcloud.draconicadditions.capabilities.ChaosInBloodProvider;
import net.foxmcloud.draconicadditions.capabilities.IChaosInBlood;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.Entity;
import net.foxmcloud.draconicadditions.entity.EntityChaosHeart;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.inventory.Slot;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.foxmcloud.draconicadditions.items.tools.ChaosContainer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraftforge.event.entity.player.PlayerEvent;

public class DAEventHandler
{
    @SubscribeEvent(priority = EventPriority.LOW)
    public void getBreakSpeed(final PlayerEvent.BreakSpeed event) {
        if (event.getEntityPlayer() != null) {
            float newDigSpeed = event.getOriginalSpeed();
            final CustomArmorHandler.ArmorSummery summery = new CustomArmorHandler.ArmorSummery().getSummery(event.getEntityPlayer());
            if (summery == null) {
                return;
            }
            if (event.getEntityPlayer().func_70055_a(Material.field_151586_h) && ((ItemStack)summery.armorStacks.get(3)).func_77973_b() == DAFeatures.chaoticHelm) {
                newDigSpeed *= 5.0f;
            }
            if (!event.getEntityPlayer().field_70122_E && ((ItemStack)summery.armorStacks.get(2)).func_77973_b() == DAFeatures.chaoticChest) {
                newDigSpeed *= 5.0f;
            }
            if (newDigSpeed != event.getOriginalSpeed()) {
                event.setNewSpeed(newDigSpeed);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void guiMouse(final GuiScreenEvent.MouseInputEvent.Pre event) {
        if (event.getGui() instanceof GuiContainer) {
            final GuiContainer inventory = (GuiContainer)event.getGui();
            final Slot slot = inventory.getSlotUnderMouse();
            if (slot != null) {
                final ItemStack stack = slot.func_75211_c();
                if (stack != null) {
                    final EntityPlayerSP player = event.getGui().field_146297_k.field_71439_g;
                    if (stack.func_77973_b() instanceof ChaosContainer && !player.func_184812_l_()) {
                        event.setCanceled(((ChaosContainer)stack.func_77973_b()).getChaos(stack) > 0);
                    }
                    else if (stack.func_77973_b() == DAFeatures.chaoticChest) {
                        event.setCanceled(ItemNBTHelper.getBoolean(stack, "injecting", false) || ItemNBTHelper.getBoolean(stack, "bloodIsChaos", false));
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onDropEvent(final LivingDropsEvent event) {
        if (!event.getEntity().field_70170_p.field_72995_K && event.getEntity() instanceof EntityChaosGuardian && ModFeatureParser.isEnabled((Object)DAFeatures.chaosHeart)) {
            final EntityChaosHeart heart = new EntityChaosHeart(event.getEntity().field_70170_p, event.getEntity().field_70165_t, event.getEntity().field_70163_u, event.getEntity().field_70161_v);
            event.getEntity().field_70170_p.func_72838_d((Entity)heart);
        }
    }
    
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        final EntityPlayer player = event.player;
        final IChaosInBlood pCap = (IChaosInBlood)player.getCapability((Capability)ChaosInBloodProvider.PLAYER_CAP, (EnumFacing)null);
        if (pCap != null && player.func_70089_S()) {
            final Potion wither = Potion.func_180142_b("wither");
            final Potion regen = Potion.func_180142_b("regeneration");
            final Potion resistance = Potion.func_180142_b("resistance");
            final Potion strength = Potion.func_180142_b("strength");
            if (pCap.getChaos() > 0.0f) {
                final float chaos = pCap.getChaos();
                final float damageAbsorbed = CommonMethods.subtractShielding(player, chaos, 0.075f, 0.2f);
                if (event.side == Side.CLIENT) {
                    player.func_70690_d(new PotionEffect(wither, 2, 0, false, false));
                    player.func_70690_d(new PotionEffect(regen, 2, 0, false, false));
                }
                player.func_70690_d(new PotionEffect(resistance, 2, 3, false, false));
                player.func_70690_d(new PotionEffect(strength, 2, (int)chaos, false, false));
                if (damageAbsorbed < chaos - 0.1 && !player.func_184812_l_()) {
                    player.func_70097_a(CommonMethods.chaosBurst, 1000.0f);
                }
                if (player.func_110143_aJ() > 0.0f) {
                    player.func_70606_j(chaos);
                }
            }
            else if (!pCap.hasChaos() && pCap.hadChaosLastUpdate()) {
                if (event.side == Side.CLIENT) {
                    player.func_184589_d(regen);
                    player.func_184589_d(wither);
                    player.func_184589_d(resistance);
                    player.func_184589_d(strength);
                }
                else {
                    player.func_70674_bp();
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onPlayerRightClickEntity(final PlayerInteractEvent.EntityInteract event) {
        if (event.getItemStack().func_77973_b() instanceof ChaosContainer && ((ChaosContainer)event.getItemStack().func_77973_b()).onLeftClickEntity(event.getItemStack(), event.getEntityPlayer(), event.getTarget())) {
            return;
        }
        final float chaosDamageRatio = 10.0f;
        final EntityPlayer player = event.getEntityPlayer();
        final IChaosInBlood pCap = (IChaosInBlood)player.getCapability((Capability)ChaosInBloodProvider.PLAYER_CAP, (EnumFacing)null);
        if (pCap != null && player.func_70089_S() && pCap.getChaos() > 0.0f && event.getTarget() instanceof EntityLiving) {
            final EntityLiving target = (EntityLiving)event.getTarget();
            final float damageToDeal = Math.min(target.func_110143_aJ(), pCap.getChaos() * chaosDamageRatio);
            final boolean wasDamaged = target.func_70097_a(CommonMethods.chaosBurst, damageToDeal);
            if (wasDamaged) {
                pCap.removeChaos(damageToDeal / chaosDamageRatio);
                CommonMethods.explodeEntity(target.func_180425_c(), target.field_70170_p);
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerClone(final PlayerEvent.Clone event) {
        if (!event.isWasDeath()) {
            final EntityPlayer player = event.getEntityPlayer();
            final IChaosInBlood newCap = (IChaosInBlood)player.getCapability((Capability)ChaosInBloodProvider.PLAYER_CAP, (EnumFacing)null);
            final IChaosInBlood oldCap = (IChaosInBlood)event.getOriginal().getCapability((Capability)ChaosInBloodProvider.PLAYER_CAP, (EnumFacing)null);
            newCap.setChaos(oldCap.getChaos());
        }
    }
    
    @SubscribeEvent
    public void onEntityConstructing(final AttachCapabilitiesEvent<Entity> e) {
        final Entity obj = (Entity)e.getObject();
        if (obj instanceof EntityPlayer && !(obj instanceof FakePlayer)) {
            final EntityPlayer player = (EntityPlayer)obj;
            e.addCapability(ResourceHelperDE.getResourceRAW("draconicadditions:chaos_in_blood"), (ICapabilityProvider)new ChaosInBloodProvider());
        }
    }
}
