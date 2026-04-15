// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.common.IRarity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCauldron;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import thaumcraft.api.items.RechargeHelper;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import java.util.function.Predicate;
import thecodex6824.thaumicaugmentation.api.entity.PlayerMovementAbilityManager;
import net.minecraft.entity.player.EntityPlayer;
import java.util.function.BiFunction;
import thaumcraft.api.items.IWarpingGear;
import net.minecraftforge.common.ISpecialArmor;
import thaumcraft.api.items.IVisDiscountGear;
import thaumcraft.api.items.IRechargable;
import thecodex6824.thaumicaugmentation.api.item.IArmorReduceFallDamage;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import thecodex6824.thaumicaugmentation.api.item.IDyeableItem;
import net.minecraft.item.ItemArmor;

public class ItemVoidBoots extends ItemArmor implements IDyeableItem, IModelProvider<Item>, IArmorReduceFallDamage, IRechargable, IVisDiscountGear, ISpecialArmor, IWarpingGear
{
    protected static final String TEXTURE_PATH;
    protected static final String TEXTURE_PATH_OVERLAY;
    protected static final BiFunction<EntityPlayer, PlayerMovementAbilityManager.MovementType, Float> MOVEMENT_FUNC;
    protected static final Predicate<EntityPlayer> CONTINUE_FUNC;
    
    public ItemVoidBoots() {
        super(TAMaterials.VOID_BOOTS, 0, EntityEquipmentSlot.FEET);
    }
    
    public void damageArmor(final EntityLivingBase entity, @Nonnull final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        if (source != DamageSource.field_76379_h) {
            stack.func_77972_a(damage, entity);
        }
    }
    
    public int getArmorDisplay(final EntityPlayer player, @Nonnull final ItemStack armor, final int slot) {
        return 0;
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, @Nonnull final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        int priority = 0;
        double ratio = 0.04;
        if (source.func_82725_o()) {
            priority = 1;
            ratio = 0.028571428571429;
        }
        else if (source.func_76363_c()) {
            priority = 0;
            ratio = 0.0;
        }
        return new ISpecialArmor.ArmorProperties(priority, ratio, armor.func_77958_k() + 1 - armor.func_77952_i());
    }
    
    public int getVisDiscount(final ItemStack stack, final EntityPlayer player) {
        return 5;
    }
    
    public int getWarp(final ItemStack stack, final EntityPlayer player) {
        return 3;
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return (type == null) ? ItemVoidBoots.TEXTURE_PATH : ItemVoidBoots.TEXTURE_PATH_OVERLAY;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            final ItemStack base = new ItemStack((Item)this, 1, 0);
            items.add((Object)base);
            final ItemStack charged = base.func_77946_l();
            RechargeHelper.rechargeItemBlindly(charged, (EntityPlayer)null, this.getMaxCharge(charged, null));
            items.add((Object)charged);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase entity) {
        return 480;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack arg0, final EntityLivingBase arg1) {
        return IRechargable.EnumChargeDisplay.PERIODIC;
    }
    
    public int getDefaultDyedColorForMeta(final int meta) {
        return (meta == 0) ? TAConfig.defaultVoidBootsColor.getValue() : 0;
    }
    
    public int getDyedColor(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        if (!stack.func_77978_p().func_150297_b("color", 3)) {
            stack.func_77978_p().func_74768_a("color", this.getDefaultDyedColorForMeta(stack.func_77960_j()));
        }
        return stack.func_77978_p().func_74762_e("color");
    }
    
    public void setDyedColor(final ItemStack stack, final int color) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74768_a("color", color);
    }
    
    public boolean func_82816_b_(final ItemStack stack) {
        return true;
    }
    
    public int func_82814_b(final ItemStack stack) {
        return this.getDyedColor(stack);
    }
    
    public void func_82815_c(final ItemStack stack) {
        this.setDyedColor(stack, this.getDefaultDyedColorForMeta(stack.func_77960_j()));
    }
    
    public void func_82813_b(final ItemStack stack, final int color) {
        this.setDyedColor(stack, color);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == Blocks.field_150383_bp && (int)state.func_177229_b((IProperty)BlockCauldron.field_176591_a) > 0 && this.getDyedColor(stack) != this.getDefaultDyedColorForMeta(stack.func_77960_j())) {
            this.setDyedColor(stack, this.getDefaultDyedColorForMeta(stack.func_77960_j()));
            world.func_175656_a(pos, state.func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)((int)state.func_177229_b((IProperty)BlockCauldron.field_176591_a) - 1)));
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187624_K, SoundCategory.BLOCKS, 0.5f, 1.0f);
            return EnumActionResult.SUCCESS;
        }
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ELDRITCH;
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return repair.func_77973_b() == this.func_82812_d().repairMaterial.func_77973_b();
    }
    
    public float getNewFallDamage(final ItemStack stack, final float origDamage, final float distance) {
        if (RechargeHelper.getCharge(stack) > 0) {
            return origDamage / 6.0f - 1.0f;
        }
        return origDamage;
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (!world.field_72995_K && player.field_70173_aa % 20 == 0) {
            if (stack.func_77952_i() > 0) {
                stack.func_96631_a(-1, player.func_70681_au(), (EntityPlayerMP)((player instanceof EntityPlayerMP) ? player : null));
            }
            int current = 0;
            if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("energyRemaining", 3)) {
                current = stack.func_77978_p().func_74762_e("energyRemaining");
            }
            else if (!stack.func_77942_o()) {
                stack.func_77982_d(new NBTTagCompound());
            }
            if (current > 0) {
                --current;
            }
            if (current <= 0 && RechargeHelper.consumeCharge(stack, (EntityLivingBase)player, 3)) {
                current = 60;
            }
            stack.func_77978_p().func_74768_a("energyRemaining", current);
        }
        if (PlayerMovementAbilityManager.isValidSideForMovement(player)) {
            final boolean apply = !player.field_71075_bZ.field_75100_b && !player.func_184613_cA() && RechargeHelper.getCharge(stack) > 0;
            if (apply && !PlayerMovementAbilityManager.playerHasAbility(player, ItemVoidBoots.MOVEMENT_FUNC, ItemVoidBoots.CONTINUE_FUNC)) {
                PlayerMovementAbilityManager.put(player, ItemVoidBoots.MOVEMENT_FUNC, ItemVoidBoots.CONTINUE_FUNC);
            }
            else if (!apply && PlayerMovementAbilityManager.playerHasAbility(player, ItemVoidBoots.MOVEMENT_FUNC, ItemVoidBoots.CONTINUE_FUNC)) {
                PlayerMovementAbilityManager.remove(player, ItemVoidBoots.MOVEMENT_FUNC, ItemVoidBoots.CONTINUE_FUNC);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final int color = this.getDyedColor(stack);
        if (color != this.getDefaultDyedColorForMeta(stack.func_77960_j())) {
            if (flag.func_194127_a()) {
                tooltip.add(new TextComponentTranslation("item.color", new Object[] { TextFormatting.GRAY + String.format("#%06X", color) }).func_150254_d());
            }
            else {
                tooltip.add(TextFormatting.ITALIC + new TextComponentTranslation("item.dyed", new Object[0]).func_150254_d());
            }
        }
    }
    
    static {
        TEXTURE_PATH = new ResourceLocation("thaumicaugmentation", "textures/models/armor/boots_void.png").toString();
        TEXTURE_PATH_OVERLAY = new ResourceLocation("thaumicaugmentation", "textures/models/armor/boots_void_overlay.png").toString();
        MOVEMENT_FUNC = new BiFunction<EntityPlayer, PlayerMovementAbilityManager.MovementType, Float>() {
            @Override
            public Float apply(final EntityPlayer player, final PlayerMovementAbilityManager.MovementType type) {
                switch (type) {
                    case DRY_GROUND: {
                        final float boost = TAConfig.voidBootsLandSpeedBoost.getValue().floatValue();
                        return player.func_70093_af() ? (boost / TAConfig.voidBootsSneakReduction.getValue().floatValue()) : boost;
                    }
                    case JUMP_BEGIN: {
                        return TAConfig.voidBootsJumpBoost.getValue().floatValue();
                    }
                    case JUMP_FACTOR: {
                        return TAConfig.voidBootsJumpFactor.getValue().floatValue();
                    }
                    case STEP_HEIGHT: {
                        return player.func_70093_af() ? 0.0f : TAConfig.voidBootsStepHeight.getValue().floatValue();
                    }
                    case WATER_GROUND: {
                        final float boost = Math.max(TAConfig.voidBootsLandSpeedBoost.getValue().floatValue() / 4.0f, TAConfig.voidBootsWaterSpeedBoost.getValue().floatValue());
                        return player.func_70093_af() ? (boost / TAConfig.voidBootsSneakReduction.getValue().floatValue()) : boost;
                    }
                    case WATER_SWIM: {
                        final float boost = TAConfig.voidBootsWaterSpeedBoost.getValue().floatValue();
                        return player.func_70093_af() ? (boost / TAConfig.voidBootsSneakReduction.getValue().floatValue()) : boost;
                    }
                    default: {
                        return 0.0f;
                    }
                }
            }
        };
        CONTINUE_FUNC = new Predicate<EntityPlayer>() {
            @Override
            public boolean test(final EntityPlayer player) {
                for (final ItemStack stack : player.func_184193_aE()) {
                    if (stack.func_77973_b() == TAItems.VOID_BOOTS) {
                        return true;
                    }
                }
                return false;
            }
        };
    }
}
