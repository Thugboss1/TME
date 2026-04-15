// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.armor;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.util.FoodStats;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraftforge.common.capabilities.Capability;
import net.foxmcloud.draconicadditions.capabilities.ChaosInBloodProvider;
import net.foxmcloud.draconicadditions.capabilities.IChaosInBlood;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.Potion;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import com.brandon3055.brandonscore.lib.DelayedTask;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemFood;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import net.minecraft.entity.Entity;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.entity.player.EntityPlayer;
import net.foxmcloud.draconicadditions.client.model.ModelChaoticArmor;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.api.itemconfig.IntegerConfigField;
import codechicken.lib.math.MathHelper;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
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
import net.minecraft.client.model.ModelBiped;
import net.minecraft.item.ItemArmor;
import net.foxmcloud.draconicadditions.items.IChaosItem;
import com.brandon3055.draconicevolution.items.armor.DraconicArmor;

public class ChaoticArmor extends DraconicArmor implements IChaosItem
{
    private static ItemArmor.ArmorMaterial chaoticMaterial;
    @SideOnly(Side.CLIENT)
    public ModelBiped model;
    
    public ChaoticArmor(final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(ChaoticArmor.chaoticMaterial, renderIndexIn, equipmentSlotIn);
    }
    
    public ChaoticArmor(final ItemArmor.ArmorMaterial materialIn, final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(materialIn, renderIndexIn, equipmentSlotIn);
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
            this.setChaosStable(uberStack, true);
            subItems.add((Object)uberStack);
        }
    }
    
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return ArmorStats.CHAOTIC_UPGRADE_LEVEL;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        if (this.field_77881_a == EntityEquipmentSlot.HEAD && this.isChaosStable(stack)) {
            registry.register(stack, (IItemConfigField)new BooleanConfigField("armorNV", Boolean.valueOf(false), "config.field.armorNV.description"));
            registry.register(stack, (IItemConfigField)new BooleanConfigField("armorNVLock", Boolean.valueOf(false), "config.field.armorNVLock.description"));
            registry.register(stack, (IItemConfigField)new BooleanConfigField("armorAutoFeed", Boolean.valueOf(false), "config.field.armorAutoFeed.description"));
        }
        if (this.field_77881_a == EntityEquipmentSlot.CHEST) {
            final int speedLimit = MathHelper.clip((DEConfig.flightSpeedLimit != -1) ? DEConfig.flightSpeedLimit : 600, 0, 1200);
            registry.register(stack, (IItemConfigField)new IntegerConfigField("armorFSpeedModifier", 0, this.isChaosStable(stack) ? 0 : speedLimit, speedLimit, "config.field.armorFSpeedModifier.description", IItemConfigField.EnumControlType.SLIDER).setPrefix("+").setExtension("%"));
            registry.register(stack, (IItemConfigField)new IntegerConfigField("armorVFSpeedModifier", 0, this.isChaosStable(stack) ? 0 : speedLimit, speedLimit, "config.field.armorVFSpeedModifier.description", IItemConfigField.EnumControlType.SLIDER).setPrefix("+").setExtension("%"));
            registry.register(stack, (IItemConfigField)new BooleanConfigField("armorInertiaCancel", Boolean.valueOf(false), "config.field.armorInertiaCancel.description"));
            registry.register(stack, (IItemConfigField)new BooleanConfigField("armorFlightLock", Boolean.valueOf(false), "config.field.armorFlightLock.description"));
            if (UpgradeHelper.getUpgradeLevel(stack, "attackDmg") > 0) {
                registry.register(stack, (IItemConfigField)new IntegerConfigField("armorChaosInjection", 1, 1, UpgradeHelper.getUpgradeLevel(stack, "attackDmg"), "config.field.armorChaosInjection.description", IItemConfigField.EnumControlType.SLIDER));
            }
        }
        if (this.field_77881_a == EntityEquipmentSlot.LEGS) {
            final int u = UpgradeHelper.getUpgradeLevel(stack, "moveSpeed");
            final int i = 200 + 100 * u + Math.max(u - 1, 0) * 100 + Math.max(u - 2, 0) * 100;
            registry.register(stack, (IItemConfigField)new IntegerConfigField("armorSpeedModifier", 0, this.isChaosStable(stack) ? 0 : i, i, "config.field.armorSpeedModifier.description", IItemConfigField.EnumControlType.SLIDER).setPrefix("+").setExtension("%"));
            if (this.isChaosStable(stack)) {
                registry.register(stack, (IItemConfigField)new BooleanConfigField("armorSpeedFOVWarp", Boolean.valueOf(false), "config.field.armorSpeedFOVWarp.description"));
            }
        }
        if (this.field_77881_a == EntityEquipmentSlot.FEET) {
            final int u = UpgradeHelper.getUpgradeLevel(stack, "jumpBoost");
            final int i = 200 + 100 * u + Math.max(u - 1, 0) * 100 + Math.max(u - 2, 0) * 100;
            registry.register(stack, (IItemConfigField)new IntegerConfigField("armorJumpModifier", 0, this.isChaosStable(stack) ? 0 : i, i, "config.field.armorSpeedModifier.description", IItemConfigField.EnumControlType.SLIDER).setPrefix("+").setExtension("%"));
            registry.register(stack, (IItemConfigField)new BooleanConfigField("armorHillStep", Boolean.valueOf(true), "config.field.armorHillStep.description"));
        }
        if ((this.field_77881_a == EntityEquipmentSlot.FEET || this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.CHEST) && this.isChaosStable(stack)) {
            registry.register(stack, (IItemConfigField)new BooleanConfigField("sprintBoost", Boolean.valueOf(false), "config.field.sprintBoost.description"));
        }
        if (this.isChaosStable(stack)) {
            registry.register(stack, (IItemConfigField)new BooleanConfigField("hideArmor", Boolean.valueOf(false), "config.field.hideArmor.description"));
        }
        return registry;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        if (stack.func_77973_b() instanceof ChaoticArmor && this.getChaosInfoStable(stack) != null) {
            tooltip.add(this.getChaosInfoStable(stack));
        }
        super.func_77624_a(stack, playerIn, (List)tooltip, advanced);
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        if (DEConfig.disable3DModels) {
            return super.getArmorModel(entityLiving, itemStack, armorSlot, _default);
        }
        if (this.model == null) {
            if (this.field_77881_a == EntityEquipmentSlot.HEAD) {
                this.model = new ModelChaoticArmor(0.5f, true, false, false, false);
            }
            else if (this.field_77881_a == EntityEquipmentSlot.CHEST) {
                this.model = new ModelChaoticArmor(1.5f, false, true, false, false);
            }
            else if (this.field_77881_a == EntityEquipmentSlot.LEGS) {
                this.model = new ModelChaoticArmor(1.5f, false, false, true, false);
            }
            else {
                this.model = new ModelChaoticArmor(1.0f, false, false, false, true);
            }
            this.model.field_78116_c.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
            this.model.field_178720_f.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
            this.model.field_78115_e.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST || this.field_77881_a == EntityEquipmentSlot.LEGS);
            this.model.field_178724_i.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
            this.model.field_178723_h.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
            this.model.field_178722_k.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
            this.model.field_178721_j.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        }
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
        final float points = ArmorStats.CHAOTIC_BASE_SHIELD_CAPACITY * this.getProtectionShare() * (upgradeLevel + 1);
        return points;
    }
    
    public float getRecoveryRate(final ItemStack stack) {
        return (float)ArmorStats.CHAOTIC_SHIELD_RECOVERY * (1.0f + UpgradeHelper.getUpgradeLevel(stack, "shieldRec"));
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        if (stack.func_77973_b() == DAFeatures.chaoticHelm || stack.func_77973_b() == DAFeatures.hermalHelm) {
            if (world.field_72995_K) {
                return;
            }
            if (this.getEnergyStored(stack) >= 5000 && this.clearNegativeEffects((Entity)player)) {
                this.modifyEnergy(stack, -5000);
            }
            final FoodStats foodStats = player.func_71024_bL();
            if (player.field_70173_aa % 100 == 0 && ToolConfigHelper.getBooleanField("armorAutoFeed", stack) && foodStats.func_75121_c() && this.getEnergyStored(stack) >= 500) {
                final IItemHandler handler = (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                if (handler != null) {
                    for (int i = 0; i < handler.getSlots(); ++i) {
                        ItemStack candidate = handler.getStackInSlot(i);
                        if (!candidate.func_190926_b() && candidate.func_77973_b() instanceof ItemFood) {
                            final ItemFood food = (ItemFood)candidate.func_77973_b();
                            final int amount = food.func_150905_g(candidate);
                            if (amount > 0 && food.func_150905_g(candidate) + foodStats.func_75116_a() <= 20) {
                                candidate = candidate.func_77946_l();
                                ItemStack foodStack = handler.extractItem(i, candidate.func_190916_E(), false);
                                if (ItemStack.func_77989_b(foodStack, candidate)) {
                                    foodStats.func_151686_a(food, foodStack);
                                    foodStack = food.func_77654_b(foodStack, world, (EntityLivingBase)player);
                                    if (world.field_73012_v.nextInt(3) == 0) {
                                        DelayedTask.run(20, () -> world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() * 0.1f + 0.9f));
                                    }
                                    world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187537_bA, SoundCategory.PLAYERS, 0.5f + 0.5f * world.field_73012_v.nextInt(2), (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.2f + 1.0f);
                                    foodStack = handler.insertItem(i, foodStack, false);
                                    this.modifyEnergy(stack, -500);
                                    if (!foodStack.func_190926_b()) {
                                        InventoryUtils.givePlayerStack(player, foodStack.func_77946_l());
                                        break;
                                    }
                                    break;
                                }
                                else {
                                    foodStack = handler.insertItem(i, foodStack, false);
                                    if (!foodStack.func_190926_b()) {
                                        InventoryUtils.givePlayerStack(player, foodStack.func_77946_l());
                                    }
                                }
                            }
                        }
                    }
                }
            }
            final Potion nv = Potion.func_180142_b("night_vision");
            if (nv == null) {
                return;
            }
            if (player.field_70173_aa % 200 == 0) {
                final PotionEffect active = player.func_70660_b(nv);
                if (ToolConfigHelper.getBooleanField("armorNV", stack) && (player.field_70170_p.func_175724_o(new BlockPos((int)Math.floor(player.field_70165_t), (int)player.field_70163_u + 1, (int)Math.floor(player.field_70161_v))) < 0.1f || ToolConfigHelper.getBooleanField("armorNVLock", stack))) {
                    player.func_70690_d(new PotionEffect(nv, 900, 0, false, false));
                }
                else if (active != null && ToolConfigHelper.getBooleanField("armorNVLock", stack)) {
                    player.func_184589_d(nv);
                }
            }
        }
        else if (stack.func_77973_b() == DAFeatures.chaoticChest && player.field_70173_aa % (6 - ToolConfigHelper.getIntegerField("armorChaosInjection", stack)) == 0) {
            final IChaosInBlood pCap = (IChaosInBlood)player.getCapability((Capability)ChaosInBloodProvider.PLAYER_CAP, (EnumFacing)null);
            final float chaosInBlood = (pCap != null) ? pCap.getChaos() : 0.0f;
            if (ItemNBTHelper.getBoolean(stack, "injecting", false)) {
                if (chaosInBlood > 0.0f) {
                    pCap.addChaos(0.25f);
                }
                else if (player.func_110143_aJ() > 1.0f) {
                    player.func_70606_j(player.func_110143_aJ() - 1.0f);
                    ItemNBTHelper.setInteger(stack, "storedHP", ItemNBTHelper.getInteger(stack, "storedHP", 0) + 1);
                }
                else {
                    pCap.addChaos(0.25f);
                }
            }
            else if (chaosInBlood > 0.0f) {
                pCap.removeChaos(0.25f);
            }
            else if (ItemNBTHelper.getInteger(stack, "storedHP", 0) > 0) {
                player.func_70691_i(1.0f);
                ItemNBTHelper.setInteger(stack, "storedHP", ItemNBTHelper.getInteger(stack, "storedHP", 0) - 1);
            }
        }
        super.onArmorTick(world, player, stack);
    }
    
    public int getEnergyPerProtectionPoint() {
        return ArmorStats.CHAOTIC_SHIELD_RECHARGE_COST;
    }
    
    protected int getCapacity(final ItemStack stack) {
        final int level = UpgradeHelper.getUpgradeLevel(stack, "rfCap");
        if (level == 0) {
            return ArmorStats.CHAOTIC_BASE_CAPACITY;
        }
        return ArmorStats.CHAOTIC_BASE_CAPACITY * (int)Math.pow(2.0, level + 1);
    }
    
    protected int getMaxReceive(final ItemStack stack) {
        return ArmorStats.CHAOTIC_MAX_RECIEVE;
    }
    
    static {
        ChaoticArmor.chaoticMaterial = EnumHelper.addArmorMaterial("chaoticArmor", "draconicadditions:chaotic_armor", -1, new int[] { 6, 12, 16, 6 }, 0, SoundEvents.field_187716_o, 6.0f);
    }
}
