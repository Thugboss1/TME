// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item.tome;

import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import cofh.core.render.IModelRegister;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.capabilities.FluidContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.enchantment.Enchantment;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraft.util.EnumActionResult;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.CoreUtils;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import cofh.core.item.IEnchantableItem;
import cofh.api.fluid.IFluidContainerItem;

public class ItemTomeExperience extends ItemTome implements IFluidContainerItem, IEnchantableItem
{
    public static final int CAPACITY = 10000;
    public static boolean enable;
    public static ItemStack tomeExperience;
    
    public ItemTomeExperience() {
        this.func_77655_b("experience");
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalfoundation.tome.experience.0"));
        tooltip.add(StringHelper.localize("info.thermalfoundation.tome.experience.1"));
        tooltip.add(StringHelper.getNoticeText("info.thermalfoundation.tome.experience.2"));
        tooltip.add(StringHelper.localizeFormat("info.thermalfoundation.tome.experience.a." + (this.isEmpowered(stack) ? 1 : 0), new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        tooltip.add(StringHelper.localize("info.cofh.experience") + ": " + StringHelper.formatNumber((long)getExperience(stack)) + " / " + StringHelper.formatNumber((long)getMaxExperience(stack)));
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemTomeExperience.enable) {
            super.func_150895_a(tab, (NonNullList)items);
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean isSelected) {
        if (!this.isEmpowered(stack)) {
            return;
        }
        final NBTTagCompound tag = entity.getEntityData();
        tag.func_74772_a("thermalfoundation.experience_timer", entity.field_70170_p.func_82737_E());
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || !ItemHelper.areItemStacksEqualIgnoreTags(oldStack, newStack, new String[] { "Experience" }));
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return 8039506;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return MathHelper.clamp(1.0 - getExperience(stack) / (double)getMaxExperience(stack), 0.0, 1.0);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (CoreUtils.isFakePlayer((Entity)player) || hand != EnumHand.MAIN_HAND || ServerHelper.isClientWorld(world)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        final int curLevel = player.field_71068_ca;
        if (player.func_70093_af()) {
            if (getExtraPlayerExperience(player) > 0) {
                final int exp = Math.min(getTotalExpForLevel(player.field_71068_ca + 1) - getTotalExpForLevel(player.field_71068_ca) - getExtraPlayerExperience(player), getExperience(stack));
                setPlayerExperience(player, getPlayerExperience(player) + exp);
                if (player.field_71068_ca < curLevel + 1 && getPlayerExperience(player) >= getTotalExpForLevel(curLevel + 1)) {
                    setPlayerLevel(player, curLevel + 1);
                }
                modifyExperience(stack, -exp);
            }
            else {
                final int exp = Math.min(getTotalExpForLevel(player.field_71068_ca + 1) - getTotalExpForLevel(player.field_71068_ca), getExperience(stack));
                setPlayerExperience(player, getPlayerExperience(player) + exp);
                if (player.field_71068_ca < curLevel + 1 && getPlayerExperience(player) >= getTotalExpForLevel(curLevel + 1)) {
                    setPlayerLevel(player, curLevel + 1);
                }
                modifyExperience(stack, -exp);
            }
        }
        else if (getExtraPlayerExperience(player) > 0) {
            final int exp = Math.min(getExtraPlayerExperience(player), getSpace(stack));
            setPlayerExperience(player, getPlayerExperience(player) - exp);
            if (player.field_71068_ca < curLevel) {
                setPlayerLevel(player, curLevel);
            }
            modifyExperience(stack, exp);
        }
        else if (player.field_71068_ca > 0) {
            final int exp = Math.min(getTotalExpForLevel(player.field_71068_ca) - getTotalExpForLevel(player.field_71068_ca - 1), getSpace(stack));
            setPlayerExperience(player, getPlayerExperience(player) - exp);
            if (player.field_71068_ca < curLevel - 1) {
                setPlayerLevel(player, curLevel - 1);
            }
            modifyExperience(stack, exp);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
    }
    
    public static int getExperience(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p().func_74762_e("Experience");
    }
    
    public static int getSpace(final ItemStack stack) {
        return getMaxExperience(stack) - getExperience(stack);
    }
    
    public static int getMaxExperience(final ItemStack stack) {
        return 10000 + 10000 * EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack) / 2;
    }
    
    public static int modifyExperience(final ItemStack stack, final int exp) {
        int storedExp = getExperience(stack) + exp;
        if (storedExp > getMaxExperience(stack)) {
            storedExp = getMaxExperience(stack);
        }
        else if (storedExp < 0) {
            storedExp = 0;
        }
        stack.func_77978_p().func_74768_a("Experience", storedExp);
        return storedExp;
    }
    
    public static int getPlayerExperience(final EntityPlayer player) {
        return getTotalExpForLevel(player.field_71068_ca) + getExtraPlayerExperience(player);
    }
    
    public static int getLevelPlayerExperience(final EntityPlayer player) {
        return getTotalExpForLevel(player.field_71068_ca);
    }
    
    public static int getExtraPlayerExperience(final EntityPlayer player) {
        return Math.round(player.field_71106_cc * player.func_71050_bK());
    }
    
    public static void setPlayerExperience(final EntityPlayer player, final int exp) {
        player.field_71068_ca = 0;
        player.field_71106_cc = 0.0f;
        player.field_71067_cb = 0;
        addExperienceToPlayer(player, exp);
    }
    
    public static void setPlayerLevel(final EntityPlayer player, final int level) {
        player.field_71068_ca = level;
        player.field_71106_cc = 0.0f;
    }
    
    public static void addExperienceToPlayer(final EntityPlayer player, int exp) {
        final int i = Integer.MAX_VALUE - player.field_71067_cb;
        if (exp > i) {
            exp = i;
        }
        player.field_71106_cc += exp / (float)player.func_71050_bK();
        player.field_71067_cb += exp;
        while (player.field_71106_cc >= 1.0f) {
            player.field_71106_cc = (player.field_71106_cc - 1.0f) * player.func_71050_bK();
            addExperienceLevelToPlayer(player, 1);
            player.field_71106_cc /= player.func_71050_bK();
        }
    }
    
    public static void addExperienceLevelToPlayer(final EntityPlayer player, final int levels) {
        player.field_71068_ca += levels;
        if (player.field_71068_ca < 0) {
            player.field_71068_ca = 0;
            player.field_71106_cc = 0.0f;
            player.field_71067_cb = 0;
        }
    }
    
    public static int getTotalExpForLevel(final int level) {
        return (level >= 32) ? ((9 * level * level - 325 * level + 4440) / 2) : ((level >= 17) ? ((5 * level * level - 81 * level + 720) / 2) : (level * level + 6 * level));
    }
    
    public static boolean onXPPickup(final PlayerPickupXpEvent event, final ItemStack stack) {
        final EntityXPOrb orb = event.getOrb();
        final int toAdd = Math.min(getSpace(stack), orb.field_70530_e);
        if (toAdd > 0) {
            stack.func_190915_d(5);
            final EntityPlayer player = event.getEntityPlayer();
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.1f, (MathHelper.RANDOM.nextFloat() - MathHelper.RANDOM.nextFloat()) * 0.35f + 0.9f);
            modifyExperience(stack, toAdd);
            final EntityXPOrb entityXPOrb = orb;
            entityXPOrb.field_70530_e -= toAdd;
            if (orb.field_70530_e <= 0) {
                orb.func_70106_y();
            }
        }
        return orb.field_70128_L;
    }
    
    public FluidStack getFluid(final ItemStack container) {
        final int experience = getExperience(container);
        return (experience > 0) ? new FluidStack(TFFluids.fluidExperience, experience * 20) : null;
    }
    
    public int getCapacity(final ItemStack container) {
        return getMaxExperience(container) * 20;
    }
    
    public int fill(final ItemStack container, final FluidStack resource, final boolean doFill) {
        if (resource == null || (resource.getFluid() != TFFluids.fluidExperience && !resource.getFluid().getName().equals("essence") && !resource.getFluid().getName().equals("xpjuice"))) {
            return 0;
        }
        final int experience = getExperience(container);
        final int filled = Math.min(getMaxExperience(container) - experience, resource.amount / 20);
        if (doFill) {
            modifyExperience(container, filled);
        }
        return filled * 20;
    }
    
    public FluidStack drain(final ItemStack container, final int maxDrain, final boolean doDrain) {
        final int experience = getExperience(container);
        if (experience <= 0) {
            return null;
        }
        final int drained = Math.min(experience, maxDrain / 20);
        if (doDrain) {
            modifyExperience(container, -drained);
        }
        return new FluidStack(TFFluids.fluidExperience, drained * 20);
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidContainerItemWrapper(stack, (IFluidContainerItem)this, false, true);
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("tome_experience"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemTomeExperience.tomeExperience = new ItemStack((Item)this);
        return true;
    }
    
    public boolean initialize() {
        if (ItemTomeExperience.enable) {
            RecipeHelper.addShapedRecipe(ItemTomeExperience.tomeExperience, new Object[] { " L ", "EBE", " L ", 'B', Items.field_151122_aG, 'E', "gemEmerald", 'L', "gemLapis" });
        }
        return true;
    }
    
    public static void config() {
        final String category = "Tome.Experience";
        final String comment = "If TRUE, the recipe for the Tome of Knowledge is enabled. Set this to FALSE only if you know what you are doing and/or want to create needless inconvenience.";
        ItemTomeExperience.enable = ThermalFoundation.CONFIG.getConfiguration().getBoolean("EnableRecipe", category, ItemTomeExperience.enable, comment);
    }
    
    static {
        ItemTomeExperience.enable = true;
    }
}
