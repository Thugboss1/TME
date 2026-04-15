// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.draconicevolution.api.itemconfig.ExternalConfigField;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import codechicken.lib.model.bakedmodels.OverrideListModel;
import com.brandon3055.draconicevolution.client.model.tool.ToolOverrideList;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.brandon3055.brandonscore.registry.Feature;
import java.util.Collection;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.utils.InfoHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.nbt.NBTTagList;
import java.util.HashMap;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import java.util.Map;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.enchantment.Enchantment;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import java.util.Iterator;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.brandon3055.draconicevolution.client.model.tool.IToolModelProvider;
import com.brandon3055.draconicevolution.api.IHudDisplay;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import com.brandon3055.draconicevolution.api.itemupgrade.IUpgradableItem;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.items.ItemEnergyBase;

public abstract class ToolBase extends ItemEnergyBase implements IRenderOverride, IUpgradableItem, IConfigurableItem, IHudDisplay, IToolModelProvider
{
    private float baseAttackDamage;
    private float baseAttackSpeed;
    protected int energyPerOperation;
    
    public ToolBase() {
        this.energyPerOperation = 1024;
        this.func_77625_d(1);
    }
    
    public abstract double getBaseAttackSpeedConfig();
    
    public abstract double getBaseAttackDamageConfig();
    
    public abstract void loadEnergyStats();
    
    public void loadStatConfig() {
        this.baseAttackDamage = (float)this.getBaseAttackDamageConfig();
        this.baseAttackSpeed = (float)this.getBaseAttackSpeedConfig();
        this.loadEnergyStats();
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        super.func_150895_a(tab, (NonNullList)subItems);
        if (this.func_194125_a(tab)) {
            final ItemStack uberStack = new ItemStack((Item)this);
            for (final String upgrade : this.getValidUpgrades(uberStack)) {
                UpgradeHelper.setUpgradeLevel(uberStack, upgrade, this.getMaxUpgradeLevel(uberStack, upgrade));
            }
            this.setEnergy(uberStack, this.getCapacity(uberStack));
            subItems.add((Object)uberStack);
        }
    }
    
    public boolean shouldCauseBlockBreakReset(final ItemStack oldStack, final ItemStack newStack) {
        return newStack.func_77973_b() != oldStack.func_77973_b();
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 23 + this.getToolTier(stack) * 3;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityPersistentItem(world, location, itemstack);
    }
    
    public int getProfileCount(final ItemStack stack) {
        return 5;
    }
    
    protected void addEnchantConfig(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        final Map<Enchantment, Integer> enchants = this.getAllEnchants(stack);
        final Map<Enchantment, Integer> disEnchants = this.getDisabledEnchants(stack);
        enchants.forEach((enchantment, integer) -> {
            ToolConfigHelper.getFieldStorage(stack).func_82580_o(enchantment.func_77320_a());
            new BooleanConfigField(enchantment.getRegistryName() + "", Boolean.valueOf(!disEnchants.containsKey(enchantment)), "config.field.toggleEnchant.description") {
                final /* synthetic */ Enchantment val$enchantment;
                final /* synthetic */ Integer val$integer;
                
                @Override
                public String getUnlocalizedName() {
                    return this.val$enchantment.func_77316_c((int)this.val$integer);
                }
                
                @Override
                public void readFromNBT(final NBTTagCompound compound) {
                    super.readFromNBT(compound);
                }
                
                @Override
                public void writeToNBT(final NBTTagCompound compound) {
                    super.writeToNBT(compound);
                }
                
                @Override
                public Integer getValue() {
                    return super.getValue();
                }
                
                @Override
                public String getReadableValue() {
                    return super.getReadableValue();
                }
            };
            final BooleanConfigField field;
            registry.registerOverridden(stack, field);
        });
    }
    
    public Map<Enchantment, Integer> getDisabledEnchants(final ItemStack stack) {
        final NBTTagList list = ItemNBTHelper.getCompound(stack).func_150295_c("disableEnchants", 10);
        final Map<Enchantment, Integer> disEnch = new HashMap<Enchantment, Integer>();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final Enchantment enchantment = Enchantment.func_185262_c((int)list.func_150305_b(i).func_74765_d("id"));
            final int level = list.func_150305_b(i).func_74765_d("lvl");
            disEnch.put(enchantment, level);
        }
        return disEnch;
    }
    
    public Map<Enchantment, Integer> getAllEnchants(final ItemStack stack) {
        final Map<Enchantment, Integer> enchants = new HashMap<Enchantment, Integer>();
        enchants.putAll(this.getDisabledEnchants(stack));
        enchants.putAll(EnchantmentHelper.func_82781_a(stack));
        return enchants;
    }
    
    public void onFieldChanged(final ItemStack stack, final IItemConfigField field) {
        if (field instanceof BooleanConfigField && field.getDescription().equals("config.field.toggleEnchant.description")) {
            final Enchantment target = (Enchantment)Enchantment.field_185264_b.func_82594_a((Object)new ResourceLocation(field.getName()));
            if (EnchantmentHelper.func_82781_a(stack).containsKey(target)) {
                final Map<Enchantment, Integer> enchants = EnchantmentHelper.func_82781_a(stack);
                for (final Enchantment enchantment : enchants.keySet()) {
                    if (enchantment == target) {
                        final NBTTagList list = ItemNBTHelper.getCompound(stack).func_150295_c("disableEnchants", 10);
                        final NBTTagCompound ench = new NBTTagCompound();
                        ench.func_74777_a("id", (short)Enchantment.func_185258_b(enchantment));
                        ench.func_74777_a("lvl", enchants.get(enchantment).shortValue());
                        list.func_74742_a((NBTBase)ench);
                        ItemNBTHelper.getCompound(stack).func_74782_a("disableEnchants", (NBTBase)list);
                        enchants.remove(enchantment);
                        EnchantmentHelper.func_82782_a((Map)enchants, stack);
                        ToolConfigHelper.getFieldStorage(stack).func_74757_a(field.getName(), false);
                    }
                }
            }
            else {
                final Map<Enchantment, Integer> enchants = this.getDisabledEnchants(stack);
                for (final Enchantment enchantment : enchants.keySet()) {
                    if (enchantment == target) {
                        final NBTTagList list = ItemNBTHelper.getCompound(stack).func_150295_c("disableEnchants", 10);
                        for (int i = 0; i < list.func_74745_c(); ++i) {
                            final Enchantment e = Enchantment.func_185262_c((int)list.func_150305_b(i).func_74765_d("id"));
                            if (e == enchantment) {
                                list.func_74744_a(i);
                                break;
                            }
                        }
                        stack.func_77966_a(enchantment, (int)enchants.get(enchantment));
                        ToolConfigHelper.getFieldStorage(stack).func_74757_a(field.getName(), true);
                    }
                }
            }
        }
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !this.getDisabledEnchants(stack).containsKey(enchantment);
    }
    
    public List<String> getValidUpgrades(final ItemStack stack) {
        return new ArrayList<String>() {
            {
                this.add("rfCap");
            }
        };
    }
    
    public abstract int getMaxUpgradeLevel(final ItemStack p0, final String p1);
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        holdCTRLForUpgrades(tooltip, stack);
        super.func_77624_a(stack, playerIn, (List)tooltip, advanced);
    }
    
    public static void holdCTRLForUpgrades(final List<String> list, final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof IUpgradableItem)) {
            return;
        }
        if (!InfoHelper.isCtrlKeyDown()) {
            list.add(I18n.func_135052_a("upgrade.de.holdCtrlForUpgrades.info", new Object[] { TextFormatting.AQUA + "" + TextFormatting.ITALIC, TextFormatting.RESET + "" + TextFormatting.GRAY }));
        }
        else {
            list.add(TextFormatting.GOLD + I18n.func_135052_a("upgrade.de.upgrades.info", new Object[0]));
            list.addAll(UpgradeHelper.getUpgradeStats(stack));
        }
    }
    
    public int getCapacity(final ItemStack stack) {
        final int level = UpgradeHelper.getUpgradeLevel(stack, "rfCap");
        if (level == 0) {
            return super.getCapacity(stack);
        }
        return super.getCapacity(stack) * (int)Math.pow(2.0, level + 1);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        final ModelResourceLocation modelLocation = new ModelResourceLocation("draconicevolution:" + feature.getName(), "inventory");
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, modelLocation);
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> modelLocation);
        ModelRegistryHelper.register(modelLocation, (IBakedModel)new OverrideListModel((ItemOverrideList)new ToolOverrideList()));
    }
    
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        if (this instanceof IAOEWeapon && player.func_184825_o(0.5f) >= 0.95f && ((IAOEWeapon)this).getWeaponAOE(stack) > 0.0) {
            final List<EntityLivingBase> entities = player.field_70170_p.func_72872_a((Class)EntityLivingBase.class, entity.func_174813_aQ().func_72314_b(((IAOEWeapon)this).getWeaponAOE(stack), 0.25, ((IAOEWeapon)this).getWeaponAOE(stack)));
            for (final EntityLivingBase aoeEntity : entities) {
                if (aoeEntity != player && aoeEntity != entity && !player.func_184191_r(entity) && this.extractAttackEnergy(stack, (Entity)aoeEntity, player)) {
                    aoeEntity.func_70653_a((Entity)player, 0.4f, (double)MathHelper.func_76126_a(player.field_70177_z * 0.017453292f), (double)(-MathHelper.func_76134_b(player.field_70177_z * 0.017453292f)));
                    aoeEntity.func_70097_a(DamageSource.func_76365_a(player), this.getAttackDamage(stack));
                }
            }
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187730_dW, player.func_184176_by(), 1.0f, 1.0f);
            player.func_184810_cG();
        }
        this.extractAttackEnergy(stack, entity, player);
        return super.onLeftClickEntity(stack, player, entity);
    }
    
    protected boolean extractAttackEnergy(final ItemStack stack, final Entity entity, final EntityPlayer player) {
        if (this.getEnergyStored(stack) > this.energyPerOperation) {
            this.modifyEnergy(stack, -this.energyPerOperation);
            return true;
        }
        return false;
    }
    
    public float getAttackDamage(final ItemStack stack) {
        float damage = this.baseAttackDamage + UpgradeHelper.getUpgradeLevel(stack, "attackDmg") * (this.baseAttackDamage / 4.0f);
        if (this.getEnergyStored(stack) < this.energyPerOperation) {
            damage /= 10.0f;
        }
        return damage;
    }
    
    private float getAttackSpeed(final ItemStack stack) {
        return this.baseAttackSpeed;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot equipmentSlot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(equipmentSlot, stack);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ToolBase.field_111210_e, "Weapon modifier", this.getAttackDamage(stack) - 1.0, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ToolBase.field_185050_h, "Weapon modifier", (double)this.getAttackSpeed(stack), 0));
        }
        return multimap;
    }
    
    public abstract int getToolTier(final ItemStack p0);
    
    @SideOnly(Side.CLIENT)
    public void addDisplayData(@Nullable final ItemStack stack, final World world, @Nullable final BlockPos pos, final List<String> displayList) {
        final ItemConfigFieldRegistry registry = new ItemConfigFieldRegistry();
        this.getFields(stack, registry);
        displayList.add(TextFormatting.DARK_PURPLE + ToolConfigHelper.getProfileName(stack, ToolConfigHelper.getProfile(stack)));
        for (final IItemConfigField field : registry.getFields()) {
            if (field instanceof ExternalConfigField) {
                continue;
            }
            displayList.add(InfoHelper.ITC() + I18n.func_135052_a(field.getUnlocalizedName(), new Object[0]) + ": " + InfoHelper.HITC() + field.getReadableValue());
        }
    }
}
