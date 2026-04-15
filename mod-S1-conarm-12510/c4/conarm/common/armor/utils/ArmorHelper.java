// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.utils;

import c4.conarm.lib.events.ArmoryEvent;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.lib.traits.IArmorAbility;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.DamageSource;
import c4.conarm.lib.capabilities.ArmorAbilityHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.inventory.EntityEquipmentSlot;
import slimeknights.tconstruct.library.traits.ITrait;
import net.minecraft.nbt.NBTTagList;
import c4.conarm.lib.traits.IArmorTrait;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.utils.ToolHelper;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.item.ItemStack;

public class ArmorHelper
{
    public static final int[] durabilityMultipliers;
    public static final float[] defenseMultipliers;
    protected static final float[] ARMOR_PROTECTION_CAPS;
    
    public static boolean isUnbrokenTinkersArmor(final ItemStack stack) {
        return stack.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(stack);
    }
    
    public static boolean disableRender(final ItemStack stack, final EntityLivingBase entityLivingBase) {
        if (stack.func_77973_b() instanceof TinkersArmor) {
            final NBTTagList list = TagUtil.getTraitsTagList(stack);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                if (trait != null && trait instanceof IArmorTrait && ((IArmorTrait)trait).disableRendering(stack, entityLivingBase)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static ISpecialArmor.ArmorProperties getPropertiesAfterAbsorb(final ItemStack armor, final double damage, final float totalArmor, final float totalToughness, final EntityEquipmentSlot slot) {
        final float defenseReduction = (float)damage / (totalToughness / 4.0f + 2.0f) * 0.01f;
        final float absorbRatio = MathHelper.func_76131_a(totalArmor / 25.0f - defenseReduction, totalArmor / 125.0f, ArmorHelper.ARMOR_PROTECTION_CAPS[slot.func_188454_b()]);
        return new ISpecialArmor.ArmorProperties(0, (double)absorbRatio, (int)Math.ceil(Math.max(damage, (armor.func_77958_k() - armor.func_77952_i()) * 4)));
    }
    
    public static float getArmor(final ItemStack stack, final int slot) {
        if (slot > 3) {
            return 0.0f;
        }
        return (int)(getDefense(stack) * ArmorHelper.defenseMultipliers[slot] * 100.0f + 0.5) / 100.0f;
    }
    
    public static float getDefense(final ItemStack stack) {
        return getFloatTag(stack, "Defense");
    }
    
    public static float getToughness(final ItemStack stack) {
        return getFloatTag(stack, "Toughness");
    }
    
    private static float getFloatTag(final ItemStack stack, final String key) {
        final NBTTagCompound tag = TagUtil.getToolTag(stack);
        return tag.func_74760_g(key);
    }
    
    public static double getArmorAbilityLevel(final EntityPlayer entityplayer, final String identifier) {
        final ArmorAbilityHandler.IArmorAbilities armorAbilities = ArmorAbilityHandler.getArmorAbilitiesData(entityplayer);
        if (armorAbilities != null) {
            return armorAbilities.getAbilityLevel(identifier);
        }
        return 0.0;
    }
    
    public static void addArmorAbility(final EntityPlayer entityplayer, final String identifier, final int amount) {
        final ArmorAbilityHandler.IArmorAbilities armorAbilities = ArmorAbilityHandler.getArmorAbilitiesData(entityplayer);
        if (armorAbilities != null) {
            armorAbilities.addAbility(identifier, amount);
        }
    }
    
    public static void removeArmorAbility(final EntityPlayer entityplayer, final String identifier, final int amount) {
        final ArmorAbilityHandler.IArmorAbilities armorAbilities = ArmorAbilityHandler.getArmorAbilitiesData(entityplayer);
        if (armorAbilities != null) {
            armorAbilities.removeAbility(identifier, amount);
        }
    }
    
    public static void damageArmor(final ItemStack stack, final DamageSource source, final int amount, final EntityPlayer player) {
        damageArmor(stack, source, amount, player, EntityLiving.func_184640_d(stack).func_188454_b());
    }
    
    @Deprecated
    public static void damageArmor(final ItemStack stack, final DamageSource source, final int amount, final EntityPlayer player, final int slot) {
        if (amount == 0 || ToolHelper.isBroken(stack)) {
            return;
        }
        int actualAmount = amount;
        final NBTTagList list = TagUtil.getTraitsTagList(stack);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
            if (trait != null && trait instanceof IArmorTrait) {
                if (amount > 0) {
                    actualAmount = ((IArmorTrait)trait).onArmorDamage(stack, source, amount, actualAmount, player, slot);
                }
                else {
                    actualAmount = ((IArmorTrait)trait).onArmorHeal(stack, source, amount, actualAmount, player, slot);
                }
            }
        }
        if (actualAmount > 0 && TagUtil.getTagSafe(stack).func_74767_n("Unbreakable")) {
            actualAmount = 0;
        }
        actualAmount = Math.min(actualAmount, ToolHelper.getCurrentDurability(stack));
        stack.func_77964_b(stack.func_77952_i() + actualAmount);
        if (ToolHelper.getCurrentDurability(stack) == 0) {
            ToolHelper.breakTool(stack, (EntityLivingBase)player);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound compound = list.func_150305_b(i);
                final IModifier mod = TinkerRegistry.getModifier(compound.func_74779_i("identifier"));
                if (mod != null && mod instanceof IArmorAbility) {
                    final ModifierNBT data = ModifierNBT.readTag(compound);
                    removeArmorAbility(player, mod.getIdentifier(), ((IArmorAbility)mod).getAbilityLevel(data));
                }
            }
        }
    }
    
    public static void healArmor(final ItemStack stack, final int amount, final EntityPlayer player, final int slot) {
        damageArmor(stack, new DamageSource("heal"), -amount, player, slot);
    }
    
    public static void repairArmor(final ItemStack stack, final int amount) {
        repairArmor(stack, amount, null);
    }
    
    public static void repairArmor(final ItemStack stack, final int amount, final EntityPlayer player) {
        ToolHelper.unbreakTool(stack);
        ArmoryEvent.OnRepair.fireEvent(stack, amount);
        healArmor(stack, amount, player, EntityLiving.func_184640_d(stack).func_188454_b());
    }
    
    static {
        durabilityMultipliers = new int[] { 13, 15, 16, 11 };
        defenseMultipliers = new float[] { 0.14f, 0.3f, 0.4f, 0.16f };
        ARMOR_PROTECTION_CAPS = new float[] { 0.12f, 0.24f, 0.32f, 0.12f };
    }
}
