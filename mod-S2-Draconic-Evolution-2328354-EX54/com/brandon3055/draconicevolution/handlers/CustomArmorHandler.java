// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.handlers;

import baubles.api.cap.IBaublesItemHandler;
import baubles.api.BaublesApi;
import com.brandon3055.draconicevolution.items.armor.DraconicArmor;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import java.util.ArrayList;
import java.util.WeakHashMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import com.brandon3055.brandonscore.BrandonsCore;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import com.brandon3055.draconicevolution.items.tools.ToolStats;
import com.brandon3055.draconicevolution.items.armor.ICustomArmor;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.brandon3055.draconicevolution.network.PacketShieldHit;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.brandon3055.draconicevolution.capabilities.ShieldStateProvider;
import com.brandon3055.draconicevolution.capabilities.IShieldState;
import com.brandon3055.draconicevolution.integration.ModHelper;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import net.minecraft.util.DamageSource;
import java.util.UUID;

public class CustomArmorHandler
{
    public static final UUID WALK_SPEED_UUID;
    private static final DamageSource ADMIN_KILL;
    public static Map<EntityPlayer, Boolean> playersWithFlight;
    public static List<String> playersWithUphillStep;
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onPlayerAttacked(final LivingAttackEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer) || event.isCanceled() || event.getAmount() <= 0.0f || event.getSource() == CustomArmorHandler.ADMIN_KILL) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
        if (player.field_70170_p.field_72995_K) {
            return;
        }
        final ArmorSummery summery = new ArmorSummery().getSummery(player);
        final float hitAmount = ModHelper.applyModDamageAdjustments(summery, event);
        if (applyArmorDamageBlocking(event, summery)) {
            return;
        }
        if (summery == null || summery.protectionPoints <= 0.0f || !((IShieldState)player.getCapability((Capability)ShieldStateProvider.PLAYER_CAP, (EnumFacing)null)).getShieldState()) {
            return;
        }
        event.setCanceled(true);
        if (hitAmount == Float.MAX_VALUE && !event.getSource().field_76373_n.equals(CustomArmorHandler.ADMIN_KILL.field_76373_n)) {
            player.func_70097_a(CustomArmorHandler.ADMIN_KILL, Float.MAX_VALUE);
            return;
        }
        if (player.field_70172_ad > player.field_70771_an - 4.0f) {
            return;
        }
        final float newEntropy = Math.min(summery.entropy + 1.0f + hitAmount / 20.0f, 100.0f);
        float totalAbsorbed = 0.0f;
        int remainingPoints = 0;
        for (int i = 0; i < summery.allocation.length; ++i) {
            if (summery.allocation[i] != 0.0f) {
                final ItemStack armorPiece = (ItemStack)summery.armorStacks.get(i);
                final float dmgShear = summery.allocation[i] / summery.protectionPoints;
                final float dmg = dmgShear * hitAmount;
                final float absorbed = Math.min(dmg, summery.allocation[i]);
                totalAbsorbed += absorbed;
                final float[] allocation = summery.allocation;
                final int n = i;
                allocation[n] -= absorbed;
                remainingPoints += (int)summery.allocation[i];
                ItemNBTHelper.setFloat(armorPiece, "ProtectionPoints", summery.allocation[i]);
                ItemNBTHelper.setFloat(armorPiece, "ShieldEntropy", newEntropy);
            }
        }
        summery.saveStacks(player);
        DraconicEvolution.network.sendToAllAround((IMessage)new PacketShieldHit(player, remainingPoints / summery.maxProtectionPoints), new NetworkRegistry.TargetPoint(player.field_71093_bK, player.field_70165_t, player.field_70163_u, player.field_70161_v, 64.0));
        if (remainingPoints > 0) {
            player.field_70172_ad = 20;
        }
        else if (hitAmount - totalAbsorbed > 0.0f) {
            player.func_70097_a(event.getSource(), hitAmount - totalAbsorbed);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onPlayerDeath(final LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer) || event.isCanceled()) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
        if (!player.func_70613_aW()) {
            return;
        }
        final ArmorSummery summery = new ArmorSummery().getSummery(player);
        if (summery == null || event.getSource() == CustomArmorHandler.ADMIN_KILL) {
            return;
        }
        if (summery.protectionPoints > 500.0f && ((IShieldState)player.getCapability((Capability)ShieldStateProvider.PLAYER_CAP, (EnumFacing)null)).getShieldState()) {
            event.setCanceled(true);
            event.getEntityLiving().func_70606_j(10.0f);
            return;
        }
        if (!summery.hasDraconic) {
            return;
        }
        final int[] charge = new int[summery.armorStacks.size()];
        long totalCharge = 0L;
        for (int i = 0; i < summery.armorStacks.size(); ++i) {
            if (!((ItemStack)summery.armorStacks.get(i)).func_190926_b()) {
                charge[i] = ((ICustomArmor)((ItemStack)summery.armorStacks.get(i)).func_77973_b()).getEnergyStored((ItemStack)summery.armorStacks.get(i));
                totalCharge += charge[i];
            }
        }
        if (totalCharge < ToolStats.LAST_STAND_ENERGY) {
            return;
        }
        for (int i = 0; i < summery.armorStacks.size(); ++i) {
            if (!((ItemStack)summery.armorStacks.get(i)).func_190926_b()) {
                ((ICustomArmor)((ItemStack)summery.armorStacks.get(i)).func_77973_b()).modifyEnergy((ItemStack)summery.armorStacks.get(i), -(int)(charge[i] / (double)totalCharge * 1.0E7));
            }
        }
        summery.saveStacks(player);
        player.func_145747_a(new TextComponentTranslation("msg.de.shieldDepleted.txt", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_RED)));
        event.setCanceled(true);
        player.func_70606_j(1.0f);
    }
    
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        final EntityPlayer player = event.player;
        final ArmorSummery summery = new ArmorSummery().getSummery(player);
        tickShield(summery, player);
        tickArmorEffects(summery, player);
    }
    
    @SubscribeEvent
    public void onLivingJumpEvent(final LivingEvent.LivingJumpEvent event) {
        if (!(event.getEntity() instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntity();
        final ArmorSummery summery = new ArmorSummery().getSummery(player);
        if (summery != null && summery.jumpModifier > 0.0f) {
            final EntityPlayer entityPlayer = player;
            entityPlayer.field_70181_x += summery.jumpModifier * 0.135f;
        }
    }
    
    public static void tickShield(final ArmorSummery summery, final EntityPlayer player) {
        if (summery == null || (summery.maxProtectionPoints - summery.protectionPoints < 0.01 && summery.entropy == 0.0f) || player.field_70170_p.field_72995_K) {
            return;
        }
        float totalPointsToAdd = Math.min(summery.maxProtectionPoints - summery.protectionPoints, summery.maxProtectionPoints / 60.0f);
        totalPointsToAdd *= 1.0f - summery.entropy / 100.0f;
        totalPointsToAdd = Math.min(totalPointsToAdd, (float)(summery.totalEnergyStored / 1000L));
        if (totalPointsToAdd < 0.0f) {
            totalPointsToAdd = 0.0f;
        }
        summery.entropy -= summery.meanRecoveryPoints / 100.0f;
        if (summery.entropy < 0.0f) {
            summery.entropy = 0.0f;
        }
        for (int i = 0; i < summery.armorStacks.size(); ++i) {
            final ItemStack stack = (ItemStack)summery.armorStacks.get(i);
            if (!stack.func_190926_b()) {
                if (summery.totalEnergyStored > 0L) {
                    final float maxForPiece = ((ICustomArmor)stack.func_77973_b()).getProtectionPoints(stack);
                    final int energyAmount = ((ICustomArmor)((ItemStack)summery.armorStacks.get(i)).func_77973_b()).getEnergyPerProtectionPoint();
                    ((ICustomArmor)stack.func_77973_b()).modifyEnergy(stack, -(int)(summery.energyAllocation[i] / (double)summery.totalEnergyStored * (totalPointsToAdd * energyAmount)));
                    final float pointsForPiece = summery.pointsDown[i] / Math.max(1.0f, summery.maxProtectionPoints - summery.protectionPoints) * totalPointsToAdd;
                    final float[] allocation = summery.allocation;
                    final int n = i;
                    allocation[n] += pointsForPiece;
                    if (summery.allocation[i] > maxForPiece || maxForPiece - summery.allocation[i] < 0.1f) {
                        summery.allocation[i] = maxForPiece;
                    }
                    ItemNBTHelper.setFloat(stack, "ProtectionPoints", summery.allocation[i]);
                    if (player.field_70172_ad <= 0) {
                        ItemNBTHelper.setFloat(stack, "ShieldEntropy", summery.entropy);
                    }
                }
            }
        }
        summery.saveStacks(player);
    }
    
    public static void tickArmorEffects(final ArmorSummery summery, final EntityPlayer player) {
        if (DEConfig.enableFlight) {
            if (summery != null && summery.flight[0]) {
                CustomArmorHandler.playersWithFlight.put(player, true);
                player.field_71075_bZ.field_75101_c = true;
                if (summery.flight[1]) {
                    player.field_71075_bZ.field_75100_b = true;
                }
                if (player.field_70170_p.field_72995_K) {
                    setPlayerFlySpeed(player, 0.05f + 0.05f * summery.flightSpeedModifier * (float)ToolStats.FLIGHT_SPEED_MODIFIER);
                }
                if (!player.field_70122_E && player.field_71075_bZ.field_75100_b && player.field_70181_x != 0.0 && summery.flightVModifier > 0.0f) {
                    if (BrandonsCore.proxy.isJumpKeyDown() && !BrandonsCore.proxy.isSneakKeyDown()) {
                        player.field_70181_x = 0.225f * summery.flightVModifier;
                    }
                    if (BrandonsCore.proxy.isSneakKeyDown() && !BrandonsCore.proxy.isJumpKeyDown()) {
                        player.field_70181_x = -0.225f * summery.flightVModifier;
                    }
                }
                if (summery.flight[2] && player.field_191988_bg == 0.0f && player.field_70702_br == 0.0f && player.field_71075_bZ.field_75100_b) {
                    player.field_70159_w *= 0.5;
                    player.field_70179_y *= 0.5;
                }
            }
            else {
                if (!CustomArmorHandler.playersWithFlight.containsKey(player)) {
                    CustomArmorHandler.playersWithFlight.put(player, false);
                }
                if (CustomArmorHandler.playersWithFlight.get(player) && !player.field_70170_p.field_72995_K) {
                    CustomArmorHandler.playersWithFlight.put(player, false);
                    if (!player.field_71075_bZ.field_75098_d) {
                        player.field_71075_bZ.field_75101_c = false;
                        player.field_71075_bZ.field_75100_b = false;
                        player.func_71016_p();
                    }
                }
                if (player.field_70170_p.field_72995_K && CustomArmorHandler.playersWithFlight.get(player)) {
                    CustomArmorHandler.playersWithFlight.put(player, false);
                    if (!player.field_71075_bZ.field_75098_d) {
                        player.field_71075_bZ.field_75101_c = false;
                        player.field_71075_bZ.field_75100_b = false;
                    }
                    setPlayerFlySpeed(player, 0.05f);
                }
            }
        }
        final IAttribute speedAttr = SharedMonsterAttributes.field_111263_d;
        if (summery != null && summery.speedModifier > 0.0f) {
            final double value = summery.speedModifier;
            if (player.func_110148_a(speedAttr).func_111127_a(CustomArmorHandler.WALK_SPEED_UUID) == null) {
                player.func_110148_a(speedAttr).func_111121_a(new AttributeModifier(CustomArmorHandler.WALK_SPEED_UUID, speedAttr.func_111108_a(), value, 1));
            }
            else if (player.func_110148_a(speedAttr).func_111127_a(CustomArmorHandler.WALK_SPEED_UUID).func_111164_d() != value) {
                player.func_110148_a(speedAttr).func_111124_b(player.func_110148_a(speedAttr).func_111127_a(CustomArmorHandler.WALK_SPEED_UUID));
                player.func_110148_a(speedAttr).func_111121_a(new AttributeModifier(CustomArmorHandler.WALK_SPEED_UUID, speedAttr.func_111108_a(), value, 1));
            }
            if (!player.field_70122_E && player.func_184187_bx() == null) {
                player.field_70747_aH = 0.02f + 0.02f * summery.speedModifier;
            }
        }
        else if (player.func_110148_a(speedAttr).func_111127_a(CustomArmorHandler.WALK_SPEED_UUID) != null) {
            player.func_110148_a(speedAttr).func_111124_b(player.func_110148_a(speedAttr).func_111127_a(CustomArmorHandler.WALK_SPEED_UUID));
        }
        if (summery != null && player.field_70170_p.field_72995_K) {
            final boolean highStepListed = CustomArmorHandler.playersWithUphillStep.contains(player.getDisplayNameString()) && player.field_70138_W >= 1.0f;
            final boolean hasHighStep = summery.hasHillStep;
            if (hasHighStep && !highStepListed) {
                CustomArmorHandler.playersWithUphillStep.add(player.getDisplayNameString());
                player.field_70138_W = 1.0625f;
            }
            if (!hasHighStep && highStepListed) {
                CustomArmorHandler.playersWithUphillStep.remove(player.getDisplayNameString());
                player.field_70138_W = 0.6f;
            }
        }
    }
    
    private static void setPlayerFlySpeed(final EntityPlayer player, final float speed) {
        player.field_71075_bZ.func_75092_a(speed);
    }
    
    private static boolean applyArmorDamageBlocking(final LivingAttackEvent event, final ArmorSummery summery) {
        if (summery == null) {
            return false;
        }
        if (event.getSource().func_76347_k() && summery.fireResistance >= 1.0f) {
            event.setCanceled(true);
            event.getEntityLiving().func_70066_B();
            return true;
        }
        if (event.getSource().field_76373_n.equals("fall") && summery.jumpModifier > 0.0f && event.getAmount() < summery.jumpModifier * 5.0f) {
            event.setCanceled(true);
            return true;
        }
        if ((event.getSource().field_76373_n.equals("inWall") || event.getSource().field_76373_n.equals("drown")) && !((ItemStack)summery.armorStacks.get(3)).func_190926_b()) {
            if (event.getAmount() <= 2.0f) {
                event.setCanceled(true);
            }
            return true;
        }
        return false;
    }
    
    static {
        WALK_SPEED_UUID = UUID.fromString("0ea6ce8e-d2e8-11e5-ab30-625662870761");
        ADMIN_KILL = new DamageSource("administrative.kill").func_76359_i().func_76348_h().func_151518_m();
        CustomArmorHandler.playersWithFlight = new WeakHashMap<EntityPlayer, Boolean>();
        CustomArmorHandler.playersWithUphillStep = new ArrayList<String>();
    }
    
    public static class ArmorSummery
    {
        public float maxProtectionPoints;
        public float protectionPoints;
        public int pieces;
        public float[] allocation;
        public float[] pointsDown;
        public NonNullList<ItemStack> armorStacks;
        public NonNullList<ItemStack> baublesStacks;
        public float entropy;
        public float meanRecoveryPoints;
        public long totalEnergyStored;
        public long maxTotalEnergyStorage;
        public int[] energyAllocation;
        public boolean[] flight;
        public float flightVModifier;
        public float speedModifier;
        public float jumpModifier;
        public float fireResistance;
        public float flightSpeedModifier;
        public boolean hasHillStep;
        public boolean hasDraconic;
        
        public ArmorSummery() {
            this.maxProtectionPoints = 0.0f;
            this.protectionPoints = 0.0f;
            this.pieces = 0;
            this.baublesStacks = null;
            this.entropy = 0.0f;
            this.meanRecoveryPoints = 0.0f;
            this.totalEnergyStored = 0L;
            this.maxTotalEnergyStorage = 0L;
            this.flight = new boolean[] { false, false, false };
            this.flightVModifier = 0.0f;
            this.speedModifier = 0.0f;
            this.jumpModifier = 0.0f;
            this.fireResistance = 0.0f;
            this.flightSpeedModifier = 0.0f;
            this.hasHillStep = false;
            this.hasDraconic = false;
        }
        
        public ArmorSummery getSummery(final EntityPlayer player) {
            final List<ItemStack> armorStacks = new ArrayList<ItemStack>((Collection<? extends ItemStack>)player.field_71071_by.field_70460_b);
            float totalEntropy = 0.0f;
            float totalRecoveryPoints = 0.0f;
            if (ModHelper.isBaublesInstalled) {
                this.getBaubles(player, armorStacks);
            }
            this.allocation = new float[armorStacks.size()];
            this.armorStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(armorStacks.size(), (Object)ItemStack.field_190927_a);
            this.pointsDown = new float[armorStacks.size()];
            this.energyAllocation = new int[armorStacks.size()];
            for (int i = 0; i < armorStacks.size(); ++i) {
                final ItemStack stack = armorStacks.get(i);
                if (!stack.func_190926_b()) {
                    if (stack.func_77973_b() instanceof ICustomArmor) {
                        final ICustomArmor armor = (ICustomArmor)stack.func_77973_b();
                        ++this.pieces;
                        this.allocation[i] = ItemNBTHelper.getFloat(stack, "ProtectionPoints", 0.0f);
                        this.protectionPoints += this.allocation[i];
                        totalEntropy += ItemNBTHelper.getFloat(stack, "ShieldEntropy", 0.0f);
                        this.armorStacks.set(i, (Object)stack);
                        totalRecoveryPoints += armor.getRecoveryRate(stack);
                        final float maxPoints = armor.getProtectionPoints(stack);
                        this.pointsDown[i] = maxPoints - this.allocation[i];
                        this.maxProtectionPoints += maxPoints;
                        this.energyAllocation[i] = armor.getEnergyStored(stack);
                        this.totalEnergyStored += this.energyAllocation[i];
                        this.maxTotalEnergyStorage += armor.getMaxEnergyStored(stack);
                        if (stack.func_77973_b() instanceof DraconicArmor) {
                            this.hasDraconic = true;
                        }
                        this.fireResistance += armor.getFireResistance(stack);
                        switch (i) {
                            case 3: {
                                break;
                            }
                            case 2: {
                                final boolean[] fa = armor.hasFlight(stack);
                                this.flight[0] = (this.flight[0] || fa[0]);
                                this.flight[1] = (this.flight[1] || fa[1]);
                                this.flight[2] = (this.flight[2] || fa[2]);
                                if (this.flight[0]) {
                                    this.flightVModifier = Math.max(this.flightVModifier, armor.getFlightVModifier(stack, player));
                                    this.flightSpeedModifier = Math.max(this.flightVModifier, armor.getFlightSpeedModifier(stack, player));
                                    break;
                                }
                                break;
                            }
                            case 1: {
                                this.speedModifier = Math.max(this.speedModifier, armor.getSpeedModifier(stack, player));
                                break;
                            }
                            case 0: {
                                this.hasHillStep = (this.hasHillStep || armor.hasHillStep(stack, player));
                                this.jumpModifier = Math.max(this.jumpModifier, armor.getJumpModifier(stack, player));
                                break;
                            }
                            default: {
                                final boolean[] fa = armor.hasFlight(stack);
                                this.flight[0] = (this.flight[0] || fa[0]);
                                this.flight[1] = (this.flight[1] || fa[1]);
                                this.flight[2] = (this.flight[2] || fa[2]);
                                if (this.flight[0]) {
                                    this.flightVModifier = Math.max(this.flightVModifier, armor.getFlightVModifier(stack, player));
                                    this.flightSpeedModifier = Math.max(this.flightSpeedModifier, armor.getFlightSpeedModifier(stack, player));
                                }
                                this.speedModifier = Math.max(this.speedModifier, armor.getSpeedModifier(stack, player));
                                this.hasHillStep = (this.hasHillStep || armor.hasHillStep(stack, player));
                                this.jumpModifier = Math.max(this.jumpModifier, armor.getJumpModifier(stack, player));
                                break;
                            }
                        }
                    }
                }
            }
            if (this.pieces == 0) {
                return null;
            }
            this.entropy = totalEntropy / this.pieces;
            this.meanRecoveryPoints = totalRecoveryPoints / this.pieces;
            return this;
        }
        
        private void getBaubles(final EntityPlayer player, final List<ItemStack> stacks) {
            final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
            this.baublesStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(baubles.getSlots(), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < baubles.getSlots(); ++i) {
                this.baublesStacks.set(i, (Object)baubles.getStackInSlot(i).func_77946_l());
            }
            stacks.addAll((Collection<? extends ItemStack>)this.baublesStacks);
        }
        
        public void saveStacks(final EntityPlayer player) {
            if (ModHelper.isBaublesInstalled) {
                this.saveBaubles(player);
            }
        }
        
        private void saveBaubles(final EntityPlayer player) {
            if (this.baublesStacks != null) {
                final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
                for (int i = 0; i < baubles.getSlots(); ++i) {
                    baubles.setStackInSlot(i, (ItemStack)this.baublesStacks.get(i));
                }
            }
        }
    }
}
