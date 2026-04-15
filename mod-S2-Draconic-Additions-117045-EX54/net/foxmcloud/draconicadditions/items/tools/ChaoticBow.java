// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.tools;

import net.foxmcloud.draconicadditions.utils.DATextures;
import codechicken.lib.util.ItemNBTUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.brandon3055.brandonscore.lib.PairKV;
import com.brandon3055.draconicevolution.client.model.tool.ToolTransforms;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.function.BiFunction;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.client.model.tool.ToolOverrideList;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IntegerConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.DoubleConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import com.brandon3055.draconicevolution.items.tools.ToolStats;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.foxmcloud.draconicadditions.items.IChaosItem;
import com.brandon3055.draconicevolution.items.tools.DraconicBow;

public class ChaoticBow extends DraconicBow implements IChaosItem
{
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        super.func_150895_a(tab, (NonNullList)subItems);
        if (this.func_194125_a(tab)) {
            final ItemStack uberStack = (ItemStack)subItems.remove(subItems.size() - 1);
            this.setChaosStable(uberStack, true);
            subItems.add((Object)uberStack);
        }
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        final double maxDamage = ToolStats.BOW_BASE_DAMAGE + this.getToolTier(stack) * ToolStats.BOW_TIER_MULT_DAMAGE + UpgradeHelper.getUpgradeLevel(stack, "arrowDmg") * ToolStats.BOW_MULT_DAMAGE;
        final int maxSpeed = ToolStats.BOW_BASE_SPEED + this.getToolTier(stack) * ToolStats.BOW_TIER_MULT_SPEED + UpgradeHelper.getUpgradeLevel(stack, "arrowSpeed") * ToolStats.BOW_MULT_SPEED;
        registry.register(stack, (IItemConfigField)new DoubleConfigField("bowArrowDamage", maxDamage, 0.0, maxDamage, "config.field.bowArrowDamage.description", IItemConfigField.EnumControlType.SLIDER));
        registry.register(stack, (IItemConfigField)new IntegerConfigField("bowArrowSpeedModifier", maxSpeed, 0, maxSpeed, "config.field.bowArrowSpeedModifier.description", IItemConfigField.EnumControlType.SLIDER).setPrefix("+").setExtension("%"));
        registry.register(stack, (IItemConfigField)new BooleanConfigField("bowAutoFire", Boolean.valueOf(false), "config.field.bowAutoFire.description"));
        registry.register(stack, (IItemConfigField)new IntegerConfigField("bowZoomModifier", 0, 0, this.getMaxZoomModifier(stack), "config.field.bowZoomModifier.description", IItemConfigField.EnumControlType.SLIDER));
        registry.register(stack, (IItemConfigField)new DoubleConfigField("bowShockPower", 0.0, 0.0, 5.0, "config.field.bowShockPower.description", IItemConfigField.EnumControlType.SLIDER));
        registry.register(stack, (IItemConfigField)new BooleanConfigField("bowFireArrow", Boolean.valueOf(true), "config.field.bowFireArrow.description.disabled"));
        return registry;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (world.func_72820_D() % 20L == 0L) {
            if (!this.isChaosStable(stack)) {
                final double maxDamage = ToolStats.BOW_BASE_DAMAGE + this.getToolTier(stack) * ToolStats.BOW_TIER_MULT_DAMAGE + UpgradeHelper.getUpgradeLevel(stack, "arrowDmg") * ToolStats.BOW_MULT_DAMAGE;
                final int maxSpeed = ToolStats.BOW_BASE_SPEED + this.getToolTier(stack) * ToolStats.BOW_TIER_MULT_SPEED + UpgradeHelper.getUpgradeLevel(stack, "arrowSpeed") * ToolStats.BOW_MULT_SPEED;
                ToolConfigHelper.setDoubleField("bowArrowDamage", stack, maxDamage);
                ToolConfigHelper.setIntegerField("bowArrowSpeedModifier", stack, maxSpeed);
                ToolConfigHelper.setDoubleField("bowShockPower", stack, 1.0);
                ToolConfigHelper.setBooleanField("bowAutoFire", stack, true);
            }
            ToolConfigHelper.setBooleanField("bowFireArrow", stack, true);
        }
    }
    
    public int getProfileCount(final ItemStack stack) {
        return this.isChaosStable(stack) ? 5 : 1;
    }
    
    public void loadEnergyStats() {
        final int capacity = net.foxmcloud.draconicadditions.items.tools.ToolStats.CHAOTIC_BASE_CAPACITY;
        this.setEnergyStats(capacity, capacity, 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        if (this.getChaosInfoStable(stack) != null) {
            tooltip.add(this.getChaosInfoStable(stack));
        }
        super.func_77624_a(stack, player, (List)tooltip, advanced);
    }
    
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 4;
    }
    
    public int getToolTier(final ItemStack stack) {
        return 3;
    }
    
    public int getReaperLevel(final ItemStack stack) {
        return 3;
    }
    
    public void registerRenderer(final Feature feature) {
        super.registerRenderer(feature);
        ToolOverrideList.putOverride((Item)this, (BiFunction)ChaoticBow::handleTransforms);
    }
    
    @SideOnly(Side.CLIENT)
    private static IModelState handleTransforms(final ItemCameraTransforms.TransformType transformType, final IModelState state) {
        return (IModelState)((transformType == ItemCameraTransforms.TransformType.FIXED || transformType == ItemCameraTransforms.TransformType.GROUND) ? ToolTransforms.STAFF_STATE : state);
    }
    
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        final byte pull = ItemNBTUtils.getByte(stack, "render:bow_pull");
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DATextures.CHAOTIC_BOW[pull], (Object)new ResourceLocation("draconicadditions", String.format("models/item/tools/chaotic_bow0%s.obj", pull)));
    }
}
