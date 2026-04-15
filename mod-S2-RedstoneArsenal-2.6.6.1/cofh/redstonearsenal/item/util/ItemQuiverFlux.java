// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.util;

import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import cofh.redstoneflux.util.EnergyContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import cofh.redstonearsenal.entity.projectile.EntityArrowFlux;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import cofh.core.init.CoreEnchantments;
import net.minecraft.item.EnumRarity;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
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
import net.minecraft.util.ResourceLocation;
import cofh.redstonearsenal.RedstoneArsenal;
import net.minecraft.item.ItemStack;
import cofh.api.item.IToolQuiver;
import cofh.api.item.IMultiModeItem;
import cofh.redstoneflux.api.IEnergyContainerItem;
import cofh.core.item.IEnchantableItem;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemCore;

public class ItemQuiverFlux extends ItemCore implements IInitializer, IModelRegister, IEnchantableItem, IEnergyContainerItem, IMultiModeItem, IToolQuiver
{
    protected int maxEnergy;
    protected int maxTransfer;
    protected int energyPerUse;
    protected int energyPerUseCharged;
    protected boolean showInCreative;
    public static boolean enable;
    public static ItemStack quiverElectrumFlux;
    
    public ItemQuiverFlux() {
        super("redstonearsenal");
        this.maxEnergy = 320000;
        this.maxTransfer = 4000;
        this.energyPerUse = 800;
        this.energyPerUseCharged = 6400;
        this.showInCreative = true;
        this.func_77656_e(0);
        this.setNoRepair();
        this.func_77625_d(1);
        this.func_77655_b("redstonearsenal.util.fluxQuiver");
        this.func_77637_a(RedstoneArsenal.tabBasicCombat);
        this.func_185043_a(new ResourceLocation("active"), (stack, world, entity) -> (this.getEnergyStored(stack) > 0 && !this.isEmpowered(stack)) ? 1.0f : 0.0f);
        this.func_185043_a(new ResourceLocation("empowered"), (stack, world, entity) -> this.isEmpowered(stack) ? 1.0f : 0.0f);
    }
    
    public ItemQuiverFlux setEnergyParams(final int maxEnergy, final int maxTransfer, final int energyPerUse, final int energyPerUseCharged) {
        this.maxEnergy = maxEnergy;
        this.maxTransfer = maxTransfer;
        this.energyPerUse = energyPerUse;
        this.energyPerUseCharged = energyPerUseCharged;
        return this;
    }
    
    protected boolean isEmpowered(final ItemStack stack) {
        return this.getMode(stack) == 1 && this.getEnergyStored(stack) >= this.energyPerUseCharged;
    }
    
    protected int getEnergyPerUse(final ItemStack stack) {
        final int unbreakingLevel = MathHelper.clamp(EnchantmentHelper.func_77506_a(Enchantments.field_185307_s, stack), 0, 4);
        return (this.isEmpowered(stack) ? this.energyPerUseCharged : this.energyPerUse) * (5 - unbreakingLevel) / 5;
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
        return RAProps.showToolCharge && this.getEnergyStored(stack) > 0;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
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
    
    public EntityArrow createEntityArrow(final World world, final ItemStack item, final EntityLivingBase shooter) {
        return new EntityArrowFlux(world, shooter, this.isEmpowered(item));
    }
    
    public boolean allowCustomArrowOverride(final ItemStack item) {
        return false;
    }
    
    public boolean isEmpty(final ItemStack item, final EntityLivingBase shooter) {
        return (!(shooter instanceof EntityPlayer) || !((EntityPlayer)shooter).field_71075_bZ.field_75098_d) && this.getEnergyStored(item) <= 0;
    }
    
    public void onArrowFired(final ItemStack item, final EntityLivingBase shooter) {
        if (shooter instanceof EntityPlayer) {
            this.extractEnergy(item, this.getEnergyPerUse(item), ((EntityPlayer)shooter).field_71075_bZ.field_75098_d);
        }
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
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("redstonearsenal:util/quiver_flux", "inventory"));
    }
    
    public boolean preInit() {
        this.setRegistryName("util.quiver_flux");
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this);
        config();
        this.showInCreative = ItemQuiverFlux.enable;
        ItemQuiverFlux.quiverElectrumFlux = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this, 1, 0), 0);
        RedstoneArsenal.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemQuiverFlux.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemQuiverFlux.quiverElectrumFlux, new Object[] { "AA ", "GIS", "IGS", 'A', Items.field_151032_g, 'G', "gemCrystalFlux", 'I', "ingotElectrumFlux", 'S', "string" });
        return true;
    }
    
    private static void config() {
        final String category = "Equipment.Tools.Flux";
        ItemQuiverFlux.enable = RedstoneArsenal.CONFIG.get(category, "Quiver", true);
    }
}
