// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.tool;

import cofh.redstoneflux.util.EnergyContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.init.CoreEnchantments;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumRarity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.DamageHelper;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.client.Minecraft;
import cofh.redstonearsenal.init.RAProps;
import cofh.core.util.helpers.EnergyHelper;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import cofh.api.item.IMultiModeItem;
import cofh.redstoneflux.api.IEnergyContainerItem;
import cofh.core.item.IEnchantableItem;
import net.minecraft.item.ItemSword;

public class ItemSwordFlux extends ItemSword implements IEnchantableItem, IEnergyContainerItem, IMultiModeItem
{
    protected int maxEnergy;
    protected int maxTransfer;
    protected int energyPerUse;
    protected int energyPerUseCharged;
    protected int damage;
    protected int damageCharged;
    protected float attackSpeed;
    protected boolean showInCreative;
    
    public ItemSwordFlux(final Item.ToolMaterial toolMaterial) {
        super(toolMaterial);
        this.maxEnergy = 320000;
        this.maxTransfer = 4000;
        this.energyPerUse = 200;
        this.energyPerUseCharged = 800;
        this.damage = 5;
        this.damageCharged = 10;
        this.attackSpeed = -2.4f;
        this.showInCreative = true;
        this.func_77656_e(0);
        this.setNoRepair();
        this.func_185043_a(new ResourceLocation("active"), (stack, world, entity) -> (this.getEnergyStored(stack) > 0 && !this.isEmpowered(stack)) ? 1.0f : 0.0f);
        this.func_185043_a(new ResourceLocation("empowered"), (stack, world, entity) -> this.isEmpowered(stack) ? 1.0f : 0.0f);
    }
    
    public ItemSwordFlux setEnergyParams(final int maxEnergy, final int maxTransfer, final int energyPerUse, final int energyPerUseCharged) {
        this.maxEnergy = maxEnergy;
        this.maxTransfer = maxTransfer;
        this.energyPerUse = energyPerUse;
        this.energyPerUseCharged = energyPerUseCharged;
        return this;
    }
    
    public ItemSwordFlux setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    protected boolean isEmpowered(final ItemStack stack) {
        return this.getMode(stack) == 1 && this.getEnergyStored(stack) >= this.energyPerUseCharged;
    }
    
    protected int getEnergyPerUse(final ItemStack stack) {
        return this.isEmpowered(stack) ? this.energyPerUseCharged : this.energyPerUse;
    }
    
    protected int useEnergy(final ItemStack stack, final boolean simulate) {
        final int unbreakingLevel = MathHelper.clamp(EnchantmentHelper.func_77506_a(Enchantments.field_185307_s, stack), 0, 10);
        if (MathHelper.RANDOM.nextInt(2 + unbreakingLevel) >= 2) {
            return 0;
        }
        return this.extractEnergy(stack, this.isEmpowered(stack) ? this.energyPerUseCharged : this.energyPerUse, simulate);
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
        tooltip.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.getScaledNumber((long)this.getEnergyStored(stack)) + " / " + StringHelper.getScaledNumber((long)this.getMaxEnergyStored(stack)) + " RF");
        tooltip.add("§6" + this.getEnergyPerUse(stack) + " " + StringHelper.localize("info.redstonearsenal.tool.energyPerUse") + "§r");
        RAProps.addEmpoweredTip((IMultiModeItem)this, stack, tooltip);
        if (this.getEnergyStored(stack) >= this.getEnergyPerUse(stack) && worldIn != null) {
            final int adjustedDamage = (int)(this.damage + Minecraft.func_71410_x().field_71439_g.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111125_b());
            tooltip.add("");
            tooltip.add("§9" + adjustedDamage + " " + StringHelper.localize("info.cofh.damageAttack") + "§r");
            tooltip.add("§a" + (this.isEmpowered(stack) ? this.damageCharged : 1) + " " + StringHelper.localize("info.cofh.damageFlux") + "§r");
        }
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
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase entity, final EntityLivingBase player) {
        if (stack.func_77952_i() > 0) {
            stack.func_77964_b(0);
        }
        final EntityPlayer thePlayer = (EntityPlayer)player;
        if (thePlayer.field_71075_bZ.field_75098_d || this.getEnergyStored(stack) >= this.getEnergyPerUse(stack)) {
            final int fluxDamage = this.isEmpowered(stack) ? this.damageCharged : 1;
            float potionDamage = 1.0f;
            if (player.func_70644_a(MobEffects.field_76420_g)) {
                potionDamage += player.func_70660_b(MobEffects.field_76420_g).func_76458_c() * 1.3f;
            }
            entity.func_70097_a(DamageHelper.causePlayerFluxDamage(thePlayer), fluxDamage * potionDamage);
            this.useEnergy(stack, thePlayer.field_71075_bZ.field_75098_d);
        }
        return true;
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLivingy) {
        if (state.func_185887_b(world, pos) != 0.0) {
            this.extractEnergy(stack, this.energyPerUse, false);
        }
        return true;
    }
    
    public boolean shouldCauseBlockBreakReset(final ItemStack oldStack, final ItemStack newStack) {
        return !oldStack.equals(newStack) && this.getEnergyStored(oldStack) > 0 != this.getEnergyStored(newStack) > 0;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || this.getEnergyStored(oldStack) > 0 != this.getEnergyStored(newStack) > 0);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return RAProps.showToolCharge && this.getEnergyStored(stack) > 0;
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
        return this.isEmpowered(stack) ? EnumRarity.RARE : EnumRarity.UNCOMMON;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (slot == EntityEquipmentSlot.MAINHAND) {
            if (this.getEnergyStored(stack) >= this.getEnergyPerUse(stack)) {
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemSwordFlux.field_185050_h, "Tool modifier", this.isEmpowered(stack) ? ((double)(this.attackSpeed + 0.4f)) : ((double)this.attackSpeed), 0));
                multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemSwordFlux.field_111210_e, "Tool modifier", (double)((this.isEmpowered(stack) ? this.damageCharged : 1) + this.damage), 0));
            }
            else {
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemSwordFlux.field_185050_h, "Tool modifier", (double)this.attackSpeed, 0));
                multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemSwordFlux.field_111210_e, "Tool modifier", 1.0, 0));
            }
        }
        return multimap;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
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
            if (stored == 0) {
                this.setMode(container, 0);
            }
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
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        if (this.isEmpowered(stack)) {
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187754_de, SoundCategory.PLAYERS, 0.4f, 1.0f);
        }
        else {
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.2f, 0.6f);
        }
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerItemWrapper(stack, (IEnergyContainerItem)this);
    }
}
