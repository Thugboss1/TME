// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.tools;

import thaumcraft.api.items.ItemsTC;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.DamageSource;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketLocalizedMessage;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.item.Item;
import thaumcraft.api.items.IWarpingGear;
import net.minecraft.item.ItemSword;

public class ItemPrimalDestroyer extends ItemSword implements IWarpingGear
{
    public static final int MAX_HUNGER = 600;
    public static Item.ToolMaterial toolMatVoidflame;
    
    public ItemPrimalDestroyer() {
        super(ItemPrimalDestroyer.toolMatVoidflame);
        this.func_77637_a(ThaumicWonders.CREATIVE_TAB);
        this.setRegistryName("thaumicwonders", "primal_destroyer");
        this.func_77655_b("thaumicwonders." + this.getRegistryName().func_110623_a());
    }
    
    public int getWarp(final ItemStack itemStack, final EntityPlayer player) {
        return 3;
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        super.func_77663_a(stack, worldIn, entityIn, itemSlot, isSelected);
        if (!worldIn.field_72995_K && entityIn != null && entityIn.field_70173_aa % 20 == 0 && entityIn instanceof EntityPlayer) {
            final EntityPlayer entityPlayer = (EntityPlayer)entityIn;
            if (stack.func_77951_h()) {
                stack.func_77972_a(-1, (EntityLivingBase)entityPlayer);
            }
            final boolean inOffHand = itemSlot == 0 && ItemStack.func_77989_b(stack, entityPlayer.func_184592_cb());
            final boolean held = isSelected || inOffHand;
            final boolean onHotbar = itemSlot >= 0 && itemSlot <= 8;
            final boolean equipped = held || onHotbar;
            if (equipped) {
                int hunger = 0;
                if (stack.func_77942_o()) {
                    hunger = stack.func_77978_p().func_74762_e("hunger");
                }
                if (hunger >= 600) {
                    if (entityIn instanceof EntityPlayerMP) {
                        PacketHandler.INSTANCE.sendTo((IMessage)new PacketLocalizedMessage("event.primal_destroyer.hunger_full"), (EntityPlayerMP)entityIn);
                    }
                    entityPlayer.func_70097_a(new DamageSource("primalDestroyerHunger"), 12.0f);
                    entityPlayer.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 60));
                    entityPlayer.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 120));
                    hunger = 0;
                    final IPlayerKnowledge knowledge = ThaumcraftCapabilities.getKnowledge(entityPlayer);
                    if (!knowledge.isResearchKnown("f_thevoidhungers")) {
                        knowledge.addResearch("f_thevoidhungers");
                        knowledge.sync((EntityPlayerMP)entityPlayer);
                    }
                }
                else {
                    ++hunger;
                }
                stack.func_77983_a("hunger", (NBTBase)new NBTTagInt(hunger));
            }
        }
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return (oldStack.func_77973_b() != newStack.func_77973_b() || slotChanged) && super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged);
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        Label_0078: {
            if (!target.field_70170_p.field_72995_K) {
                if (target instanceof EntityPlayer && attacker instanceof EntityPlayer) {
                    if (!FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W()) {
                        break Label_0078;
                    }
                }
                try {
                    target.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 60));
                    target.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 120));
                    target.func_70015_d(3);
                }
                catch (final Exception ex) {}
            }
        }
        if (!target.field_70170_p.field_72995_K) {
            if (target.func_110143_aJ() <= 0.0f) {
                this.decreaseHunger(stack, 600);
            }
            else {
                this.decreaseHunger(stack, 120);
            }
        }
        return super.func_77644_a(stack, target, attacker);
    }
    
    private void decreaseHunger(final ItemStack stack, final int delta) {
        int hunger = 0;
        if (stack.func_77942_o()) {
            hunger = stack.func_77978_p().func_74762_e("hunger");
        }
        hunger = Math.max(0, hunger - delta);
        stack.func_77983_a("hunger", (NBTBase)new NBTTagInt(hunger));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(TextFormatting.GOLD + I18n.func_135052_a("enchantment.special.sapgreat", new Object[0]));
        tooltip.add(TextFormatting.GOLD + I18n.func_135052_a("enchantment.special.voidflame", new Object[0]));
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.EPIC;
    }
    
    static {
        ItemPrimalDestroyer.toolMatVoidflame = EnumHelper.addToolMaterial("VOIDFLAME", 4, 200, 8.0f, 8.0f, 20).setRepairItem(new ItemStack(ItemsTC.ingots, 1, 1));
    }
}
