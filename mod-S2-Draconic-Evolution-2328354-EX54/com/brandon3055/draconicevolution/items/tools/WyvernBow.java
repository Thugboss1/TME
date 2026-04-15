// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import codechicken.lib.model.bakery.ModelBakery;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IntegerConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.DoubleConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import com.brandon3055.brandonscore.BrandonsCore;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import com.brandon3055.draconicevolution.utils.DETextures;
import codechicken.lib.util.ItemNBTUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.brandon3055.brandonscore.lib.PairKV;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.client.model.tool.ToolModelBakery;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.ActionResult;
import net.minecraft.item.EnumAction;
import com.brandon3055.draconicevolution.handlers.BowHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemArrow;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.api.IReaperItem;
import com.brandon3055.brandonscore.api.IFOVModifierItem;

public class WyvernBow extends ToolBase implements IFOVModifierItem, IReaperItem
{
    @Override
    public double getBaseAttackSpeedConfig() {
        return 0.0;
    }
    
    @Override
    public double getBaseAttackDamageConfig() {
        return 1.0;
    }
    
    @Override
    public void loadEnergyStats() {
        this.setEnergyStats(ToolStats.WYVERN_BASE_CAPACITY, 512000, 0);
    }
    
    private ItemStack findAmmo(final EntityPlayer player) {
        if (this.isArrow(player.func_184586_b(EnumHand.OFF_HAND))) {
            return player.func_184586_b(EnumHand.OFF_HAND);
        }
        if (this.isArrow(player.func_184586_b(EnumHand.MAIN_HAND))) {
            return player.func_184586_b(EnumHand.MAIN_HAND);
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (this.isArrow(itemstack)) {
                return itemstack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    protected boolean isArrow(@Nonnull final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemArrow;
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase entityLiving, final int timeLeft) {
        if (entityLiving instanceof EntityPlayer) {
            BowHandler.onPlayerStoppedUsingBow(stack, world, (EntityPlayer)entityLiving, timeLeft);
        }
    }
    
    public static float getArrowVelocity(final int charge) {
        float f = charge / 20.0f;
        f = (f * f + f * 2.0f) / 3.0f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        return f;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BOW;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        return BowHandler.onBowRightClick(player.func_184586_b(hand), world, player, hand);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase entityLivingBase, final int count) {
        if (entityLivingBase instanceof EntityPlayer) {
            BowHandler.onBowUsingTick(stack, (EntityPlayer)entityLivingBase, count);
        }
    }
    
    @Override
    public void registerRenderer(final Feature feature) {
        super.registerRenderer(feature);
        ToolModelBakery.registerItemKeyGenerator((Item)this, stack -> ModelBakery.defaultItemKeyGenerator.generateKey(stack) + "|" + ItemNBTUtils.getByte(stack, "render:bow_pull"));
    }
    
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        final byte pull = ItemNBTUtils.getByte(stack, "render:bow_pull");
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DETextures.WYVERN_BOW[pull], (Object)new ResourceLocation("draconicevolution", String.format("models/item/tools/wyvern_bow0%s.obj", pull)));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addDisplayData(@Nullable final ItemStack stack, final World world, @Nullable final BlockPos pos, final List<String> displayList) {
        super.addDisplayData(stack, world, pos, displayList);
        if (BrandonsCore.proxy.getClientPlayer() != null) {
            final BowHandler.BowProperties properties = new BowHandler.BowProperties(stack, BrandonsCore.proxy.getClientPlayer());
            displayList.add(InfoHelper.ITC() + I18n.func_135052_a("gui.de.rfPerShot.txt", new Object[0]) + ": " + InfoHelper.HITC() + Utils.addCommas(properties.calculateEnergyCost()));
            if (!properties.canFire() && properties.cantFireMessage != null) {
                displayList.add(TextFormatting.DARK_RED + I18n.func_135052_a(properties.cantFireMessage, new Object[0]));
            }
        }
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        final double maxDamage = ToolStats.BOW_BASE_DAMAGE + this.getToolTier(stack) * ToolStats.BOW_TIER_MULT_DAMAGE + UpgradeHelper.getUpgradeLevel(stack, "arrowDmg") * ToolStats.BOW_MULT_DAMAGE;
        final int maxSpeed = ToolStats.BOW_BASE_SPEED + this.getToolTier(stack) * ToolStats.BOW_TIER_MULT_SPEED + UpgradeHelper.getUpgradeLevel(stack, "arrowSpeed") * ToolStats.BOW_MULT_SPEED;
        registry.register(stack, new DoubleConfigField("bowArrowDamage", maxDamage, 0.0, maxDamage, "config.field.bowArrowDamage.description", IItemConfigField.EnumControlType.SLIDER));
        registry.register(stack, new IntegerConfigField("bowArrowSpeedModifier", maxSpeed, 0, maxSpeed, "config.field.bowArrowSpeedModifier.description", IItemConfigField.EnumControlType.SLIDER).setPrefix("+").setExtension("%"));
        registry.register(stack, new BooleanConfigField("bowAutoFire", false, "config.field.bowAutoFire.description"));
        registry.register(stack, new DoubleConfigField("bowExplosionPower", 0.0, 0.0, 4.0, "config.field.bowExplosionPower.description", IItemConfigField.EnumControlType.SLIDER));
        registry.register(stack, new IntegerConfigField("bowZoomModifier", 0, 0, this.getMaxZoomModifier(stack), "config.field.bowZoomModifier.description", IItemConfigField.EnumControlType.SLIDER));
        return registry;
    }
    
    public int getMaxZoomModifier(final ItemStack stack) {
        return ToolStats.BOW_WYVERN_MAX_ZOOM;
    }
    
    @Override
    public List<String> getValidUpgrades(final ItemStack stack) {
        final List<String> list = super.getValidUpgrades(stack);
        list.add("arrowDmg");
        list.add("arrowSpeed");
        list.add("drawSpeed");
        return list;
    }
    
    @Override
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 2;
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !this.getDisabledEnchants(stack).containsKey(enchantment) && (enchantment.field_77351_y == EnumEnchantmentType.BOW || enchantment.field_77351_y == EnumEnchantmentType.ALL);
    }
    
    @Override
    public int getToolTier(final ItemStack stack) {
        return 0;
    }
    
    public float getNewFOV(final EntityPlayer player, final ItemStack stack, float currentFOV, final float originalFOV, final EntityEquipmentSlot slot) {
        final float zoom = (10 + ToolConfigHelper.getIntegerField("bowZoomModifier", stack)) / 605.0f;
        if (player.func_184607_cu() == stack) {
            if (currentFOV > 1.5f) {
                currentFOV = 1.5f;
            }
            return currentFOV - zoom;
        }
        return currentFOV;
    }
    
    public int getReaperLevel(final ItemStack stack) {
        return 1;
    }
}
