// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import java.util.Iterator;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor;
import net.minecraft.inventory.EntityEquipmentSlot;

public class ItemArmorOfSwiftness extends VampirismHunterArmor implements IItemWithTierNBTImpl
{
    private static final String baseRegName = "armor_of_swiftness";
    private final int[] DAMAGE_REDUCTION_ULTIMATE;
    private final int[] DAMAGE_REDUCTION_ENHANCED;
    private final int[] DAMAGE_REDUCTION_NORMAL;
    
    public ItemArmorOfSwiftness(final EntityEquipmentSlot equipmentSlotIn) {
        super(ItemArmor.ArmorMaterial.LEATHER, equipmentSlotIn, "armor_of_swiftness");
        this.DAMAGE_REDUCTION_ULTIMATE = new int[] { 3, 6, 8, 3 };
        this.DAMAGE_REDUCTION_ENHANCED = new int[] { 2, 5, 6, 2 };
        this.DAMAGE_REDUCTION_NORMAL = new int[] { 1, 2, 3, 1 };
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, tooltip, flagIn);
        this.addTierInformation(stack, tooltip);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        if (type == null) {
            return this.getTextureLocationLeather(slot);
        }
        switch (this.getTier(stack)) {
            case ENHANCED: {
                return this.getTextureLocation("swiftness_enhanced", slot, type);
            }
            case ULTIMATE: {
                return this.getTextureLocation("swiftness_ultimate", slot, type);
            }
            default: {
                return this.getTextureLocation("swiftness", slot, type);
            }
        }
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot equipmentSlot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = super.getAttributeModifiers(equipmentSlot, stack);
        if (equipmentSlot == this.field_77881_a) {
            final IItemWithTier.TIER tier = this.getTier(stack);
            multimap.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(ItemArmorOfSwiftness.VAMPIRISM_ARMOR_MODIFIER[equipmentSlot.func_188454_b()], "Armor Swiftness", this.getSpeedBoost(tier), 2));
        }
        return multimap;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final IItemWithTier.TIER t : IItemWithTier.TIER.values()) {
                items.add((Object)this.setTier(new ItemStack((Item)this), t));
            }
        }
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        super.onArmorTick(world, player, itemStack);
        if (player.field_70173_aa % 45 == 3 && this.field_77881_a == EntityEquipmentSlot.CHEST) {
            boolean flag = true;
            int boost = Integer.MAX_VALUE;
            for (final ItemStack stack : player.field_71071_by.field_70460_b) {
                if (stack.func_190926_b() || !(stack.func_77973_b() instanceof ItemArmorOfSwiftness)) {
                    flag = false;
                    break;
                }
                final int b = this.getJumpBoost(this.getTier(stack));
                if (b >= boost) {
                    continue;
                }
                boost = b;
            }
            if (flag && boost > -1) {
                player.func_70690_d(new PotionEffect(MobEffects.field_76430_j, 50, boost, false, false));
            }
        }
    }
    
    @Override
    protected int getDamageReduction(final int slot, final ItemStack stack) {
        final IItemWithTier.TIER tier = this.getTier(stack);
        switch (tier) {
            case ULTIMATE: {
                return this.DAMAGE_REDUCTION_ULTIMATE[slot];
            }
            case ENHANCED: {
                return this.DAMAGE_REDUCTION_ENHANCED[slot];
            }
            default: {
                return this.DAMAGE_REDUCTION_NORMAL[slot];
            }
        }
    }
    
    private int getJumpBoost(final IItemWithTier.TIER tier) {
        switch (tier) {
            case ULTIMATE: {
                return 1;
            }
            case ENHANCED: {
                return 0;
            }
            default: {
                return -1;
            }
        }
    }
    
    private double getSpeedBoost(final IItemWithTier.TIER tier) {
        switch (tier) {
            case ULTIMATE: {
                return 0.1;
            }
            case ENHANCED: {
                return 0.075;
            }
            default: {
                return 0.035;
            }
        }
    }
    
    private String getTextureLocationLeather(final EntityEquipmentSlot slot) {
        return String.format("minecraft:textures/models/armor/leather_layer_%d.png", (slot == EntityEquipmentSlot.LEGS) ? 2 : 1);
    }
}
