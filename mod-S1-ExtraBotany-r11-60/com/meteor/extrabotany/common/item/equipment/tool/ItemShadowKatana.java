// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.meteor.extrabotany.common.entity.EntityDarkPixie;
import java.util.Iterator;
import java.util.List;
import com.meteor.extrabotany.common.core.handler.DarkPixieHandler;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.mana.IManaUsingItem;
import com.meteor.extrabotany.client.render.IModelReg;
import net.minecraft.item.ItemSword;

public class ItemShadowKatana extends ItemSword implements IModelReg, IManaUsingItem
{
    private static final int MANA_PER_DAMAGE = 60;
    
    public ItemShadowKatana() {
        super(BotaniaAPI.elementiumToolMaterial);
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", "shadowkatana"));
        this.func_77655_b("shadowkatana");
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int itemSlot, final boolean isSelected) {
        super.func_77663_a(stack, world, player, itemSlot, isSelected);
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 120, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
        if (world.func_72935_r()) {
            ItemNBTHelper.setBoolean(stack, "isnight", false);
        }
        else {
            ItemNBTHelper.setBoolean(stack, "isnight", true);
        }
        final int RANGE = 8;
        if (player instanceof EntityPlayer) {
            if (!(((EntityPlayer)player).func_184614_ca().func_77973_b() instanceof ItemShadowKatana)) {
                return;
            }
            final List<EntityLivingBase> livings = world.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(player.func_180425_c().func_177982_a(-RANGE, -RANGE, -RANGE), player.func_180425_c().func_177982_a(RANGE + 1, RANGE + 1, RANGE + 1)));
            if (livings.size() > 1) {
                for (final EntityLivingBase living : livings) {
                    if (living == player) {
                        continue;
                    }
                    if (((EntityPlayer)player).field_110158_av != 4 || !living.func_70089_S() || !ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 100, true)) {
                        continue;
                    }
                    final EntityDarkPixie pixie = DarkPixieHandler.getPixie((EntityPlayer)player, living, stack);
                    if (!world.field_72995_K) {
                        world.func_72838_d((Entity)pixie);
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        super.func_77644_a(stack, target, attacker);
        if (!attacker.func_130014_f_().func_72935_r()) {
            attacker.func_70691_i(2.0f);
        }
        return true;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot.toString()).hashCode(), 0L);
        final boolean night = ItemNBTHelper.getBoolean(stack, "isnight", false);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            attrib.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(uuid, "ShadowKatana modifier", night ? 10.0 : 0.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(uuid, "ShadowKatana modifier", night ? 0.15000000596046448 : 0.0, 1));
        }
        return attrib;
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
}
