// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.armor;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.init.MobEffects;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraft.entity.SharedMonsterAttributes;
import com.brandon3055.brandonscore.lib.EnergyContainerWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import com.brandon3055.brandonscore.BrandonsCore;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.items.tools.ToolStats;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.brandonscore.utils.InfoHelper;
import com.brandon3055.draconicevolution.items.tools.ToolBase;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.List;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IntegerConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import java.util.Iterator;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.model.ModelWyvernArmor;
import com.brandon3055.brandonscore.api.IFOVModifierItem;
import com.brandon3055.draconicevolution.api.itemupgrade.IUpgradableItem;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import net.minecraft.item.ItemArmor;

public class WyvernArmor extends ItemArmor implements IConfigurableItem, IUpgradableItem, ICustomArmor, IFOVModifierItem
{
    private static ItemArmor.ArmorMaterial wyvernMaterial;
    @SideOnly(Side.CLIENT)
    public ModelWyvernArmor model;
    
    public WyvernArmor(final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(WyvernArmor.wyvernMaterial, renderIndexIn, equipmentSlotIn);
        this.func_77656_e(-1);
    }
    
    public WyvernArmor(final ItemArmor.ArmorMaterial materialIn, final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(materialIn, renderIndexIn, equipmentSlotIn);
        this.func_77656_e(-1);
    }
    
    public boolean func_77645_m() {
        return false;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this));
            final ItemStack stack = new ItemStack((Item)this);
            this.modifyEnergy(stack, this.getCapacity(stack));
            subItems.add((Object)stack);
            final ItemStack uberStack = new ItemStack((Item)this);
            for (final String upgrade : this.getValidUpgrades(uberStack)) {
                UpgradeHelper.setUpgradeLevel(uberStack, upgrade, this.getMaxUpgradeLevel(uberStack, upgrade));
            }
            this.modifyEnergy(uberStack, this.getCapacity(uberStack));
            subItems.add((Object)uberStack);
        }
    }
    
    protected float getProtectionShare() {
        switch (this.field_77881_a) {
            case HEAD: {
                return 0.15f;
            }
            case CHEST: {
                return 0.4f;
            }
            case LEGS: {
                return 0.3f;
            }
            case FEET: {
                return 0.15f;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public int getProfileCount(final ItemStack stack) {
        return 3;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        if (this.field_77881_a == EntityEquipmentSlot.LEGS) {
            final int u = UpgradeHelper.getUpgradeLevel(stack, "moveSpeed");
            final int i = 100 + 100 * u + Math.max(u - 1, 0) * 50;
            registry.register(stack, new IntegerConfigField("armorSpeedModifier", 0, 0, i, "config.field.armorSpeedModifier.description", IItemConfigField.EnumControlType.SLIDER).setPrefix("+").setExtension("%"));
            registry.register(stack, new BooleanConfigField("armorSpeedFOVWarp", false, "config.field.armorSpeedFOVWarp.description"));
        }
        if (this.field_77881_a == EntityEquipmentSlot.FEET) {
            final int u = UpgradeHelper.getUpgradeLevel(stack, "jumpBoost");
            final int i = 100 + 100 * u + Math.max(u - 1, 0) * 50;
            registry.register(stack, new IntegerConfigField("armorJumpModifier", 0, 0, i, "config.field.armorSpeedModifier.description", IItemConfigField.EnumControlType.SLIDER).setPrefix("+").setExtension("%"));
        }
        if (this.field_77881_a == EntityEquipmentSlot.FEET || this.field_77881_a == EntityEquipmentSlot.LEGS) {
            registry.register(stack, new BooleanConfigField("sprintBoost", false, "config.field.sprintBoost.description"));
        }
        return registry;
    }
    
    public List<String> getValidUpgrades(final ItemStack stack) {
        final ArrayList<String> list = new ArrayList<String>();
        list.add("rfCap");
        if (this.field_77881_a == EntityEquipmentSlot.FEET) {
            list.add("jumpBoost");
        }
        if (this.field_77881_a == EntityEquipmentSlot.LEGS) {
            list.add("moveSpeed");
        }
        list.add("shieldCap");
        list.add("shieldRec");
        return list;
    }
    
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 2;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        ToolBase.holdCTRLForUpgrades(tooltip, stack);
        InfoHelper.addEnergyInfo(stack, (List)tooltip);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        if (DEConfig.disable3DModels) {
            return super.getArmorModel(entityLiving, itemStack, armorSlot, _default);
        }
        if (this.model == null) {
            if (this.field_77881_a == EntityEquipmentSlot.HEAD) {
                this.model = new ModelWyvernArmor(0.5f, true, false, false, false);
            }
            else if (this.field_77881_a == EntityEquipmentSlot.CHEST) {
                this.model = new ModelWyvernArmor(1.5f, false, true, false, false);
            }
            else if (this.field_77881_a == EntityEquipmentSlot.LEGS) {
                this.model = new ModelWyvernArmor(1.5f, false, false, true, false);
            }
            else {
                this.model = new ModelWyvernArmor(1.0f, false, false, false, true);
            }
            this.model.field_78116_c.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
            this.model.field_178720_f.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
            this.model.field_78115_e.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST || this.field_77881_a == EntityEquipmentSlot.LEGS);
            this.model.field_178724_i.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
            this.model.field_178723_h.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
            this.model.field_178722_k.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
            this.model.field_178721_j.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        }
        this.model.entityModel = _default;
        if (entityLiving == null) {
            return this.model;
        }
        this.model.field_78117_n = entityLiving.func_70093_af();
        this.model.field_78093_q = entityLiving.func_184218_aH();
        this.model.field_78091_s = entityLiving.func_70631_g_();
        this.model.field_178720_f.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
        this.model.field_78115_e.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST || this.field_77881_a == EntityEquipmentSlot.LEGS);
        this.model.field_178724_i.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
        this.model.field_178723_h.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
        this.model.field_178722_k.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        this.model.field_178721_j.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        return this.model;
    }
    
    public float getProtectionPoints(final ItemStack stack) {
        final int upgradeLevel = UpgradeHelper.getUpgradeLevel(stack, "shieldCap");
        final float points = ToolStats.WYVERN_BASE_SHIELD_CAPACITY * this.getProtectionShare() * (upgradeLevel + 1);
        return points;
    }
    
    public float getRecoveryRate(final ItemStack stack) {
        return (float)ToolStats.WYVERN_SHIELD_RECOVERY * (1.0f + UpgradeHelper.getUpgradeLevel(stack, "shieldRec"));
    }
    
    public float getSpeedModifier(final ItemStack stack, final EntityPlayer player) {
        float modifier = ToolConfigHelper.getIntegerField("armorSpeedModifier", stack) / 100.0f;
        if (ToolConfigHelper.getBooleanField("sprintBoost", stack) && !player.func_70051_ag()) {
            modifier /= 5.0f;
        }
        return modifier;
    }
    
    public float getJumpModifier(final ItemStack stack, final EntityPlayer player) {
        float modifier = ToolConfigHelper.getIntegerField("armorJumpModifier", stack) / 100.0f;
        if (ToolConfigHelper.getBooleanField("sprintBoost", stack) && !BrandonsCore.proxy.isSprintKeyDown()) {
            modifier /= 5.0f;
        }
        return modifier;
    }
    
    public boolean hasHillStep(final ItemStack stack, final EntityPlayer player) {
        return false;
    }
    
    public float getFireResistance(final ItemStack stack) {
        switch (this.field_77881_a) {
            case HEAD: {
                return 0.15f;
            }
            case CHEST: {
                return 0.4f;
            }
            case LEGS: {
                return 0.3f;
            }
            case FEET: {
                return 0.15f;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public boolean[] hasFlight(final ItemStack stack) {
        return new boolean[] { false, false, false };
    }
    
    public float getFlightSpeedModifier(final ItemStack stack, final EntityPlayer player) {
        return 0.0f;
    }
    
    public float getFlightVModifier(final ItemStack stack, final EntityPlayer player) {
        return 0.0f;
    }
    
    public int getEnergyPerProtectionPoint() {
        return ToolStats.WYVERN_SHIELD_RECHARGE_COST;
    }
    
    protected int getCapacity(final ItemStack stack) {
        final int level = UpgradeHelper.getUpgradeLevel(stack, "rfCap");
        if (level == 0) {
            return ToolStats.WYVERN_BASE_CAPACITY;
        }
        return ToolStats.WYVERN_BASE_CAPACITY * (int)Math.pow(2.0, level + 1);
    }
    
    protected int getMaxReceive(final ItemStack stack) {
        return ToolStats.WYVERN_MAX_RECIEVE;
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        int energy = ItemNBTHelper.getInteger(container, "Energy", 0);
        final int energyReceived = Math.min(this.getCapacity(container) - energy, Math.min(this.getMaxReceive(container), maxReceive));
        if (!simulate) {
            energy += energyReceived;
            ItemNBTHelper.setInteger(container, "Energy", energy);
        }
        return energyReceived;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored(final ItemStack container) {
        return ItemNBTHelper.getInteger(container, "Energy", 0);
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        return this.getCapacity(container);
    }
    
    public void modifyEnergy(final ItemStack container, final int modify) {
        int energy = ItemNBTHelper.getInteger(container, "Energy", 0);
        energy += modify;
        if (energy > this.getCapacity(container)) {
            energy = this.getCapacity(container);
        }
        else if (energy < 0) {
            energy = 0;
        }
        ItemNBTHelper.setInteger(container, "Energy", energy);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return this.getEnergyStored(stack) != this.getMaxEnergyStored(stack);
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - this.getEnergyStored(stack) / (double)this.getMaxEnergyStored(stack);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerWrapper(stack);
    }
    
    public float getNewFOV(final EntityPlayer player, final ItemStack stack, final float currentFOV, final float originalFOV, final EntityEquipmentSlot slot) {
        if (DEConfig.disableArmorFOVCorrection) {
            return currentFOV;
        }
        final AttributeModifier modifier = player.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111127_a(CustomArmorHandler.WALK_SPEED_UUID);
        if (slot == EntityEquipmentSlot.LEGS && modifier != null) {
            final boolean fly = player.field_71075_bZ.field_75100_b;
            final float speedModifier = (float)modifier.func_111164_d() / (player.func_70051_ag() ? (fly ? 1.35f : 1.5f) : (fly ? 1.8181818f : 2.0f));
            float newFov = currentFOV - speedModifier;
            if (!ToolConfigHelper.getBooleanField("armorSpeedFOVWarp", stack)) {
                newFov += speedModifier * 0.25f;
            }
            if (newFov < 1.0f && player.func_70660_b(MobEffects.field_76421_d) == null) {
                newFov = 1.0f;
            }
            return newFov;
        }
        return currentFOV;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityPersistentItem(world, location, itemstack);
    }
    
    static {
        WyvernArmor.wyvernMaterial = EnumHelper.addArmorMaterial("wyvernArmor", "draconicevolution:wyvern_armor", -1, new int[] { 3, 6, 8, 3 }, 15, SoundEvents.field_187716_o, 2.0f);
    }
}
