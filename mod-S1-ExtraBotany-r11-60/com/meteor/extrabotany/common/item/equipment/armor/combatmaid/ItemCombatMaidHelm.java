// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.combatmaid;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import javax.annotation.Nullable;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketRemoveEntityEffect;
import net.minecraft.world.WorldServer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.util.math.MathHelper;
import vazkii.botania.api.mana.ManaItemHandler;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.ArrayList;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.DamageSource;
import java.util.List;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.api.mana.IManaGivingItem;
import vazkii.botania.api.mana.IManaDiscountArmor;

public class ItemCombatMaidHelm extends ItemCombatMaidArmor implements IManaDiscountArmor, IManaGivingItem, IManaUsingItem
{
    public List<DamageSource> source;
    
    public ItemCombatMaidHelm() {
        this("combatmaidhelm");
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.source.add(DamageSource.field_82728_o);
        this.source.add(DamageSource.field_76367_g);
        this.source.add(DamageSource.field_76369_e);
        this.source.add(DamageSource.field_76379_h);
        this.source.add(DamageSource.field_82729_p);
        this.source.add(DamageSource.field_76372_a);
        this.source.add(DamageSource.field_76371_c);
        this.source.add(DamageSource.field_76370_b);
        this.source.add(DamageSource.field_180137_b);
    }
    
    public ItemCombatMaidHelm(final String name) {
        super(EntityEquipmentSlot.HEAD, name);
        this.source = new ArrayList<DamageSource>();
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        super.onArmorTick(world, player, stack);
        if (this.hasArmorSet(player)) {
            ExtraBotanyAPI.unlockAdvancement(player, "armorsetCombat");
            if (player.func_70996_bM() && player.field_70173_aa % 50 == 0 && ManaItemHandler.requestManaExactForTool(stack, player, 20, true)) {
                player.func_70691_i(1.0f);
            }
            ManaItemHandler.dispatchManaExact(stack, player, 1, true);
            if (player.field_70173_aa % 40 == 0) {
                this.clearPotions(player);
            }
        }
    }
    
    private void clearPotions(final EntityPlayer player) {
        final int posXInt = MathHelper.func_76141_d((float)player.func_180425_c().func_177958_n());
        final int posZInt = MathHelper.func_76141_d((float)player.func_180425_c().func_177952_p());
        final List<Potion> potionsToRemove = player.func_70651_bq().stream().filter(effect -> effect.func_188419_a().func_76398_f()).map((Function<? super Object, ?>)PotionEffect::func_188419_a).distinct().collect((Collector<? super Object, ?, List<Potion>>)Collectors.toList());
        potionsToRemove.forEach(potion -> {
            player.func_184589_d(potion);
            if (!player.func_130014_f_().field_72995_K) {
                ((WorldServer)player.func_130014_f_()).func_184164_w().func_187301_b(posXInt >> 4, posZInt >> 4).func_187267_a((Packet)new SPacketRemoveEntityEffect(player.func_145782_y(), potion));
            }
        });
    }
    
    public float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player, @Nullable final ItemStack tool) {
        return this.hasArmorSet(player) ? 0.25f : 0.0f;
    }
    
    @SubscribeEvent
    public void onEntityAttacked(final LivingHurtEvent event) {
        final Entity attacker = event.getSource().func_76364_f();
        final EntityLivingBase target = event.getEntityLiving();
        if (attacker instanceof EntityPlayer && target != null && target != attacker) {
            final EntityPlayer player = (EntityPlayer)attacker;
            if (this.hasArmorSet(player)) {
                if (player.func_184614_ca() == ItemStack.field_190927_a && ManaItemHandler.requestManaExactForTool(new ItemStack(Items.field_151034_e), player, 250, true)) {
                    event.setAmount(event.getAmount() + 10.0f);
                }
                if (player.func_70996_bM() && ManaItemHandler.requestManaExactForTool(new ItemStack(Items.field_151034_e), player, 100, true)) {
                    player.func_70691_i(event.getAmount() / 8.0f);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerAttacked(final LivingHurtEvent event) {
        final Entity target = (Entity)event.getEntityLiving();
        if (target instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)target;
            if (this.hasArmorSet(player) && this.source.contains(event.getSource())) {
                event.setAmount(0.0f);
            }
        }
    }
}
