// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.armor;

import cofh.redstoneflux.util.EnergyContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.init.CoreEnchantments;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.MathHelper;
import cofh.redstonearsenal.init.RAProps;
import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.util.helpers.EnergyHelper;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import cofh.core.item.IEnchantableItem;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraftforge.common.ISpecialArmor;
import cofh.core.item.ItemArmorCore;

public class ItemArmorFlux extends ItemArmorCore implements ISpecialArmor, IEnergyContainerItem, IEnchantableItem
{
    private static final ISpecialArmor.ArmorProperties FLUX;
    private static final ISpecialArmor.ArmorProperties FALL;
    protected int maxEnergy;
    protected int maxTransfer;
    protected double absorbRatio;
    protected int energyPerDamage;
    
    public ItemArmorFlux(final ItemArmor.ArmorMaterial material, final EntityEquipmentSlot type) {
        super(material, type);
        this.maxEnergy = 800000;
        this.maxTransfer = 4000;
        this.absorbRatio = 0.9;
        this.energyPerDamage = 200;
        this.func_77656_e(0);
        this.setNoRepair();
    }
    
    public ItemArmorFlux setEnergyParams(final int maxEnergy, final int maxTransfer) {
        this.maxEnergy = maxEnergy;
        this.maxTransfer = maxTransfer;
        return this;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        if (stack.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(stack, 0);
        }
        tooltip.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.formatNumber((long)stack.func_77978_p().func_74762_e("Energy")) + " / " + StringHelper.formatNumber((long)this.getMaxEnergyStored(stack)) + " RF");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this, 1, 0), 0));
            items.add((Object)EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this, 1, 0), this.maxEnergy));
        }
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        if (EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y)) {
            return enchantment.equals(Enchantments.field_185307_s);
        }
        return enchantment.field_77351_y.func_77557_a((Item)this);
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return false;
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || this.getEnergyStored(oldStack) > 0 != this.getEnergyStored(newStack) > 0);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return RAProps.showArmorCharge && this.getEnergyStored(stack) > 0;
    }
    
    public int getMaxDamage(final ItemStack stack) {
        return 0;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return 13635600;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(stack, 0);
        }
        return MathHelper.clamp(1.0 - stack.func_77978_p().func_74762_e("Energy") / (double)this.getMaxEnergyStored(stack), 0.0, 1.0);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        return (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        final int absorbMax = (this.energyPerDamage > 0) ? (25 * this.getEnergyStored(armor) / this.energyPerDamage) : 0;
        return new ISpecialArmor.ArmorProperties(0, this.absorbRatio * this.func_82812_d().func_78044_b(this.field_77881_a) * 0.05, absorbMax);
    }
    
    public int getArmorDisplay(final EntityPlayer player, final ItemStack armor, final int slot) {
        if (this.getEnergyStored(armor) >= this.energyPerDamage) {
            return this.func_82812_d().func_78044_b(this.field_77881_a);
        }
        return 0;
    }
    
    public void damageArmor(final EntityLivingBase entity, final ItemStack armor, final DamageSource source, final int damage, final int slot) {
        if (source.field_76373_n.equals("flux")) {
            this.receiveEnergy(armor, damage * this.energyPerDamage, false);
        }
        else {
            final int unbreakingLevel = MathHelper.clamp(EnchantmentHelper.func_77506_a(Enchantments.field_185307_s, armor), 0, 10);
            if (MathHelper.RANDOM.nextInt(3 + unbreakingLevel) >= 3) {
                return;
            }
            this.extractEnergy(armor, damage * this.energyPerDamage, false);
        }
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        if (container.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(container, 0);
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int receive = Math.min(maxReceive, Math.min(this.getMaxEnergyStored(container) - stored, this.maxTransfer));
        if (!simulate) {
            stored += receive;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return receive;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        if (container.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(container, 0);
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int extract = Math.min(maxExtract, stored);
        if (!simulate) {
            stored -= extract;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return extract;
    }
    
    public int getEnergyStored(final ItemStack container) {
        if (container.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(container, 0);
        }
        return Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, container);
        return this.maxEnergy + this.maxEnergy * enchant / 2;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerItemWrapper(stack, (IEnergyContainerItem)this);
    }
    
    static {
        FLUX = new ISpecialArmor.ArmorProperties(0, 0.2, Integer.MAX_VALUE);
        FALL = new ISpecialArmor.ArmorProperties(0, 0.0, 0);
    }
}
