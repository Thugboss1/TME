// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.armour;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.Locale;
import net.minecraft.item.Item;
import net.minecraft.enchantment.Enchantment;
import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.nbt.NBTBase;
import java.util.UUID;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import java.util.function.Consumer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.soul.PlayerDemonWillHandler;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.iface.IMultiWillTool;
import WayofTime.bloodmagic.client.IMeshProvider;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.item.ItemArmor;

public class ItemSentientArmour extends ItemArmor implements ISpecialArmor, IMeshProvider, IMultiWillTool
{
    public static String[] names;
    public static double[] willBracket;
    public static double[] consumptionPerHit;
    public static double[] extraProtectionLevel;
    public static double[] steadfastProtectionLevel;
    public static double[] knockbackBonus;
    public static double[] damageBoost;
    public static double[] attackSpeed;
    public static double[] speedBonus;
    
    public ItemSentientArmour(final EntityEquipmentSlot armorType) {
        super(ItemArmor.ArmorMaterial.IRON, 0, armorType);
        this.func_77655_b("bloodmagic.sentientArmour.");
        this.func_77656_e(250);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        if (this == RegistrarBloodMagicItems.SENTIENT_ARMOUR_CHEST || this == RegistrarBloodMagicItems.SENTIENT_ARMOUR_HELMET || this == RegistrarBloodMagicItems.SENTIENT_ARMOUR_BOOTS) {
            switch (this.getCurrentType(stack)) {
                case DEFAULT: {
                    return "bloodmagic:models/armor/sentientArmour_layer_1.png";
                }
                case CORROSIVE: {
                    return "bloodmagic:models/armor/sentientArmour_corrosive_layer_1.png";
                }
                case VENGEFUL: {
                    return "bloodmagic:models/armor/sentientArmour_vengeful_layer_1.png";
                }
                case DESTRUCTIVE: {
                    return "bloodmagic:models/armor/sentientArmour_destructive_layer_1.png";
                }
                case STEADFAST: {
                    return "bloodmagic:models/armor/sentientArmour_steadfast_layer_1.png";
                }
                default: {
                    return "bloodmagic:models/armor/sentientArmour_layer_1.png";
                }
            }
        }
        else {
            if (this != RegistrarBloodMagicItems.SENTIENT_ARMOUR_LEGGINGS) {
                return null;
            }
            switch (this.getCurrentType(stack)) {
                case DEFAULT: {
                    return "bloodmagic:models/armor/sentientArmour_layer_2.png";
                }
                case CORROSIVE: {
                    return "bloodmagic:models/armor/sentientArmour_corrosive_layer_2.png";
                }
                case VENGEFUL: {
                    return "bloodmagic:models/armor/sentientArmour_vengeful_layer_2.png";
                }
                case DESTRUCTIVE: {
                    return "bloodmagic:models/armor/sentientArmour_destructive_layer_2.png";
                }
                case STEADFAST: {
                    return "bloodmagic:models/armor/sentientArmour_steadfast_layer_2.png";
                }
                default: {
                    return "bloodmagic:models/armor/sentientArmour_layer_1.png";
                }
            }
        }
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (this.field_77881_a == EntityEquipmentSlot.CHEST) {
            final EnumDemonWillType type = this.getCurrentType(stack);
            switch (type) {
                case CORROSIVE: {
                    if (player.func_70644_a(MobEffects.field_76436_u)) {
                        player.func_184596_c(MobEffects.field_76436_u);
                    }
                    if (player.func_70644_a(MobEffects.field_82731_v)) {
                        player.func_184596_c(MobEffects.field_82731_v);
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    public void onPlayerAttacked(final ItemStack stack, final DamageSource source, final EntityPlayer attackedPlayer) {
        if (source.func_76346_g() instanceof EntityLivingBase) {
            final EntityLivingBase attacker = (EntityLivingBase)source.func_76346_g();
            final EnumDemonWillType type = this.getCurrentType(stack);
            switch (type) {
                case CORROSIVE: {
                    if (!source.func_76352_a()) {
                        attacker.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 100));
                        break;
                    }
                    break;
                }
                case DEFAULT: {}
                case DESTRUCTIVE: {}
            }
        }
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack stack, final DamageSource source, final double damage, final int slot) {
        double armourReduction = 0.0;
        double damageAmount = 0.25;
        if (this == RegistrarBloodMagicItems.SENTIENT_ARMOUR_BOOTS || this == RegistrarBloodMagicItems.SENTIENT_ARMOUR_HELMET) {
            damageAmount = 0.09;
        }
        else if (this == RegistrarBloodMagicItems.SENTIENT_ARMOUR_LEGGINGS) {
            damageAmount = 0.18;
        }
        else if (this == RegistrarBloodMagicItems.SENTIENT_ARMOUR_CHEST) {
            damageAmount = 0.64;
        }
        final double armourPenetrationReduction = 0.0;
        final int maxAbsorption = 100000;
        if (source.equals(DamageSource.field_76369_e)) {
            return new ISpecialArmor.ArmorProperties(-1, 0.0, 0);
        }
        if (source.equals(DamageSource.field_76380_i)) {
            return new ISpecialArmor.ArmorProperties(-1, 0.0, 0);
        }
        if (this == RegistrarBloodMagicItems.SENTIENT_ARMOUR_CHEST) {
            armourReduction = 0.375;
            final ItemStack helmet = player.func_184582_a(EntityEquipmentSlot.HEAD);
            final ItemStack leggings = player.func_184582_a(EntityEquipmentSlot.LEGS);
            final ItemStack boots = player.func_184582_a(EntityEquipmentSlot.FEET);
            if (helmet.func_190926_b() || leggings.func_190926_b() || boots.func_190926_b()) {
                damageAmount *= armourReduction;
                return new ISpecialArmor.ArmorProperties(-1, damageAmount, maxAbsorption);
            }
            if (!(helmet.func_77973_b() instanceof ItemSentientArmour) || !(leggings.func_77973_b() instanceof ItemSentientArmour) || !(boots.func_77973_b() instanceof ItemSentientArmour)) {
                return new ISpecialArmor.ArmorProperties(-1, 0.0, 0);
            }
            double remainder = 1.0;
            remainder *= 1.0 - this.getArmourModifier(stack);
            armourReduction += (1.0 - remainder) * (1.0 - armourReduction);
            damageAmount *= armourReduction;
            if (source.func_76363_c()) {
                return new ISpecialArmor.ArmorProperties(-1, damageAmount * armourPenetrationReduction, maxAbsorption);
            }
            return new ISpecialArmor.ArmorProperties(-1, damageAmount, maxAbsorption);
        }
        else {
            if (source.func_76363_c()) {
                return new ISpecialArmor.ArmorProperties(-1, damageAmount * armourPenetrationReduction, maxAbsorption);
            }
            return new ISpecialArmor.ArmorProperties(-1, damageAmount, maxAbsorption);
        }
    }
    
    public int getArmorDisplay(final EntityPlayer player, final ItemStack armor, final int slot) {
        if (armor.func_77973_b() == RegistrarBloodMagicItems.SENTIENT_ARMOUR_HELMET) {
            return 3;
        }
        if (armor.func_77973_b() == RegistrarBloodMagicItems.SENTIENT_ARMOUR_CHEST) {
            return 8;
        }
        if (armor.func_77973_b() == RegistrarBloodMagicItems.SENTIENT_ARMOUR_LEGGINGS) {
            return 6;
        }
        if (armor.func_77973_b() == RegistrarBloodMagicItems.SENTIENT_ARMOUR_BOOTS) {
            return 3;
        }
        return 5;
    }
    
    public void damageArmor(final EntityLivingBase entity, final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final EnumDemonWillType type = this.getCurrentType(stack);
            final double willRequired = this.getCostModifier(stack) * damage;
            final double willLeft = PlayerDemonWillHandler.getTotalDemonWill(type, player);
            if (willLeft >= willRequired && canSustainArmour(type, willLeft)) {
                this.setAbilitiesOfArmour(type, willLeft - willRequired, stack);
                PlayerDemonWillHandler.consumeDemonWill(type, player, willRequired);
            }
            else {
                this.revertArmour(player, stack);
            }
        }
    }
    
    public double getCostModifier(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("costModifier");
    }
    
    public void setCostModifier(final ItemStack stack, final double modifier) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("costModifier", modifier);
    }
    
    public double getArmourModifier(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("armourModifier");
    }
    
    public void setArmourModifier(final ItemStack stack, final double modifier) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("armourModifier", modifier);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + ItemSentientArmour.names[3 - this.field_77881_a.func_188454_b()];
    }
    
    public void revertArmour(final EntityPlayer player, final ItemStack itemStack) {
        final ItemStack stack = this.getContainedArmourStack(itemStack);
        player.func_184201_a(this.field_77881_a, stack);
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return stack -> {
            final EnumDemonWillType type = ((ItemSentientArmour)RegistrarBloodMagicItems.SENTIENT_ARMOUR_HELMET).getCurrentType(stack);
            final String additional = "_" + type.func_176610_l().toLowerCase();
            if (stack.func_77973_b() == RegistrarBloodMagicItems.SENTIENT_ARMOUR_HELMET) {
                return new ModelResourceLocation(this.getCustomLocation(), "armour=head" + additional);
            }
            if (stack.func_77973_b() == RegistrarBloodMagicItems.SENTIENT_ARMOUR_CHEST) {
                return new ModelResourceLocation(this.getCustomLocation(), "armour=body" + additional);
            }
            if (stack.func_77973_b() == RegistrarBloodMagicItems.SENTIENT_ARMOUR_LEGGINGS) {
                return new ModelResourceLocation(this.getCustomLocation(), "armour=leg" + additional);
            }
            return new ModelResourceLocation(this.getCustomLocation(), "armour=feet" + additional);
        };
    }
    
    public ResourceLocation getCustomLocation() {
        return new ResourceLocation("bloodmagic", "sentient_armour");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            final String additional = "_" + type.func_176610_l().toLowerCase();
            variants.accept("armour=head" + additional);
            variants.accept("armour=body" + additional);
            variants.accept("armour=leg" + additional);
            variants.accept("armour=feet" + additional);
        }
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (slot == EntityEquipmentSlot.CHEST) {
            multimap.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(new UUID(0L, 318145L), "Armor modifier", this.getHealthBonus(stack), 0));
            multimap.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(new UUID(0L, 8145L), "Armor modifier", this.getKnockbackResistance(stack), 0));
            multimap.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(new UUID(0L, 94021L), "Armor modifier", this.getSpeedBoost(stack), 2));
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(new UUID(0L, 96721L), "Armor modifier", this.getDamageBoost(stack), 2));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(new UUID(0L, 73245L), "Armor modifier", this.getAttackSpeedBoost(stack), 2));
        }
        return multimap;
    }
    
    public void setContainedArmourStack(final ItemStack newArmour, final ItemStack previousArmour) {
        if (newArmour == null || previousArmour == null) {
            return;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        previousArmour.func_77955_b(tag);
        NBTTagCompound omegaTag = newArmour.func_77978_p();
        if (omegaTag == null) {
            omegaTag = new NBTTagCompound();
            newArmour.func_77982_d(omegaTag);
        }
        omegaTag.func_74782_a("armour", (NBTBase)tag);
        final Map<Enchantment, Integer> enchantmentMap = EnchantmentHelper.func_82781_a(previousArmour);
        EnchantmentHelper.func_82782_a((Map)enchantmentMap, newArmour);
    }
    
    public ItemStack getContainedArmourStack(final ItemStack newArmour) {
        final NBTTagCompound omegaTag = newArmour.func_77978_p();
        if (omegaTag == null) {
            return null;
        }
        final NBTTagCompound tag = omegaTag.func_74775_l("armour");
        return new ItemStack(tag);
    }
    
    public ItemStack getSubstituteStack(final EnumDemonWillType type, final double will, final ItemStack previousArmour) {
        final ItemStack newArmour = new ItemStack((Item)this);
        this.setContainedArmourStack(newArmour, previousArmour);
        this.setAbilitiesOfArmour(type, will, newArmour);
        return newArmour;
    }
    
    public EnumDemonWillType getCurrentType(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        if (!tag.func_74764_b("demonWillType")) {
            return EnumDemonWillType.DEFAULT;
        }
        return EnumDemonWillType.valueOf(tag.func_74779_i("demonWillType").toUpperCase(Locale.ENGLISH));
    }
    
    public void setCurrentType(final EnumDemonWillType type, final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74778_a("demonWillType", type.toString());
    }
    
    public void setAbilitiesOfArmour(final EnumDemonWillType type, final double willValue, final ItemStack armourStack) {
        final int willBracket = getWillBracket(willValue);
        if (willBracket >= 0) {
            final double recurringCost = ItemSentientArmour.consumptionPerHit[willBracket];
            this.setCostModifier(armourStack, recurringCost);
            this.setCurrentType(type, armourStack);
            if (this.field_77881_a == EntityEquipmentSlot.CHEST) {
                this.setArmourModifier(armourStack, this.getArmourModifier(type, willBracket));
                this.setHealthBonus(armourStack, this.getHealthModifier(type, willBracket));
                this.setKnockbackResistance(armourStack, this.getKnockbackModifier(type, willBracket));
                this.setSpeedBoost(armourStack, this.getSpeedModifier(type, willBracket));
                this.setDamageBoost(armourStack, this.getDamageModifier(type, willBracket));
                this.setAttackSpeedBoost(armourStack, this.getAttackSpeedModifier(type, willBracket));
            }
        }
    }
    
    public double getArmourModifier(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case STEADFAST: {
                return ItemSentientArmour.steadfastProtectionLevel[willBracket];
            }
            default: {
                return ItemSentientArmour.extraProtectionLevel[willBracket];
            }
        }
    }
    
    public double getHealthModifier(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            default: {
                return 0.0;
            }
        }
    }
    
    public double getKnockbackModifier(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case STEADFAST: {
                return ItemSentientArmour.knockbackBonus[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getSpeedModifier(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case VENGEFUL: {
                return ItemSentientArmour.speedBonus[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getDamageModifier(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case DESTRUCTIVE: {
                return ItemSentientArmour.damageBoost[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getAttackSpeedModifier(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case DESTRUCTIVE: {
                return ItemSentientArmour.attackSpeed[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getHealthBonus(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordHealth");
    }
    
    public void setHealthBonus(final ItemStack stack, final double hp) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordHealth", hp);
    }
    
    public double getKnockbackResistance(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("knockback");
    }
    
    public void setKnockbackResistance(final ItemStack stack, final double kb) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("knockback", kb);
    }
    
    public double getSpeedBoost(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("speed");
    }
    
    public void setSpeedBoost(final ItemStack stack, final double speed) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("speed", speed);
    }
    
    public double getDamageBoost(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("damage");
    }
    
    public void setDamageBoost(final ItemStack stack, final double damage) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("damage", damage);
    }
    
    public double getAttackSpeedBoost(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("attackSpeed");
    }
    
    public void setAttackSpeedBoost(final ItemStack stack, final double attackSpeed) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("attackSpeed", attackSpeed);
    }
    
    public static void revertAllArmour(final EntityPlayer player) {
        final NonNullList<ItemStack> armourInventory = (NonNullList<ItemStack>)player.field_71071_by.field_70460_b;
        for (final ItemStack stack : armourInventory) {
            if (stack != null && stack.func_77973_b() instanceof ItemSentientArmour) {
                ((ItemSentientArmour)stack.func_77973_b()).revertArmour(player, stack);
            }
        }
    }
    
    public static boolean convertPlayerArmour(final EnumDemonWillType type, final double will, final EntityPlayer player) {
        if (!canSustainArmour(type, will)) {
            return false;
        }
        final ItemStack helmetStack = player.func_184582_a(EntityEquipmentSlot.HEAD);
        final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
        final ItemStack leggingsStack = player.func_184582_a(EntityEquipmentSlot.LEGS);
        final ItemStack bootsStack = player.func_184582_a(EntityEquipmentSlot.FEET);
        final ItemStack omegaHelmetStack = ((ItemSentientArmour)RegistrarBloodMagicItems.SENTIENT_ARMOUR_HELMET).getSubstituteStack(type, will, helmetStack);
        final ItemStack omegaChestStack = ((ItemSentientArmour)RegistrarBloodMagicItems.SENTIENT_ARMOUR_CHEST).getSubstituteStack(type, will, chestStack);
        final ItemStack omegaLeggingsStack = ((ItemSentientArmour)RegistrarBloodMagicItems.SENTIENT_ARMOUR_LEGGINGS).getSubstituteStack(type, will, leggingsStack);
        final ItemStack omegaBootsStack = ((ItemSentientArmour)RegistrarBloodMagicItems.SENTIENT_ARMOUR_BOOTS).getSubstituteStack(type, will, bootsStack);
        player.func_184201_a(EntityEquipmentSlot.HEAD, omegaHelmetStack);
        player.func_184201_a(EntityEquipmentSlot.CHEST, omegaChestStack);
        player.func_184201_a(EntityEquipmentSlot.LEGS, omegaLeggingsStack);
        player.func_184201_a(EntityEquipmentSlot.FEET, omegaBootsStack);
        return true;
    }
    
    public static boolean canSustainArmour(final EnumDemonWillType type, final double willValue) {
        return getWillBracket(willValue) >= 0;
    }
    
    public static int getWillBracket(final double will) {
        int bracket = -1;
        for (int i = 0; i < ItemSentientArmour.willBracket.length; ++i) {
            if (will >= ItemSentientArmour.willBracket[i]) {
                bracket = i;
            }
        }
        return bracket;
    }
    
    static {
        ItemSentientArmour.names = new String[] { "helmet", "chest", "legs", "boots" };
        ItemSentientArmour.willBracket = new double[] { 30.0, 200.0, 600.0, 1500.0, 4000.0, 6000.0, 8000.0, 16000.0 };
        ItemSentientArmour.consumptionPerHit = new double[] { 0.1, 0.12, 0.15, 0.2, 0.3, 0.35, 0.4, 0.5 };
        ItemSentientArmour.extraProtectionLevel = new double[] { 0.0, 0.25, 0.5, 0.6, 0.7, 0.75, 0.85, 0.9 };
        ItemSentientArmour.steadfastProtectionLevel = new double[] { 0.25, 0.5, 0.6, 0.7, 0.75, 0.85, 0.9, 0.95 };
        ItemSentientArmour.knockbackBonus = new double[] { 0.2, 0.4, 0.6, 0.8, 1.0, 1.0, 1.0, 1.0 };
        ItemSentientArmour.damageBoost = new double[] { 0.03, 0.06, 0.09, 0.12, 0.15, 0.18, 0.22, 0.25 };
        ItemSentientArmour.attackSpeed = new double[] { -0.02, -0.04, -0.06, -0.08, -0.1, -0.12, -0.14, -0.16 };
        ItemSentientArmour.speedBonus = new double[] { 0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.35, 0.4 };
    }
}
