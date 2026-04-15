// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.tools;

import net.foxmcloud.draconicadditions.utils.DATextures;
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
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.foxmcloud.draconicadditions.items.IChaosItem;
import com.brandon3055.draconicevolution.items.tools.DraconicStaffOfPower;

public class ChaoticStaffOfPower extends DraconicStaffOfPower implements IChaosItem
{
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        super.func_150895_a(tab, (NonNullList)subItems);
        if (this.func_194125_a(tab)) {
            final ItemStack uberStack = (ItemStack)subItems.remove(subItems.size() - 1);
            this.setChaosStable(uberStack, true);
            subItems.add((Object)uberStack);
        }
    }
    
    public double getBaseMinSpeedConfig() {
        return ToolStats.CHAOTIC_STAFF_MINING_SPEED;
    }
    
    public double getBaseAttackSpeedConfig() {
        return ToolStats.CHAOTIC_STAFF_ATTACK_SPEED;
    }
    
    public double getBaseAttackDamageConfig() {
        return ToolStats.CHAOTIC_STAFF_ATTACK_DAMAGE;
    }
    
    public int getBaseMinAOEConfig() {
        return ToolStats.BASE_CHAOTIC_MINING_AOE + 1;
    }
    
    public void loadEnergyStats() {
        final int capacity = ToolStats.CHAOTIC_BASE_CAPACITY * 3;
        this.setEnergyStats(capacity, capacity, 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        if (this.getChaosInfoStable(stack) != null) {
            tooltip.add(this.getChaosInfoStable(stack));
        }
        super.func_77624_a(stack, player, (List)tooltip, advanced);
    }
    
    public List<String> getValidUpgrades(final ItemStack stack) {
        final List<String> list = super.getValidUpgrades(stack);
        return list;
    }
    
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 4;
    }
    
    public int getToolTier(final ItemStack stack) {
        return 3;
    }
    
    protected double getMaxAttackAOE(final ItemStack stack) {
        final int level = UpgradeHelper.getUpgradeLevel(stack, "attackAOE");
        if (level == 0) {
            return 3.0;
        }
        if (level == 1) {
            return 5.0;
        }
        if (level == 2) {
            return 8.0;
        }
        if (level == 3) {
            return 11.0;
        }
        if (level == 4) {
            return 15.0;
        }
        return 0.0;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        if (this.isChaosStable(stack)) {
            super.getFields(stack, registry);
        }
        else {
            this.addEnchantConfig(stack, registry);
        }
        return registry;
    }
    
    public double getWeaponAOE(final ItemStack stack) {
        if (!this.isChaosStable(stack)) {
            return this.getMaxAttackAOE(stack);
        }
        return ToolConfigHelper.getDoubleField("attackAOE", stack);
    }
    
    public int getReaperLevel(final ItemStack stack) {
        return 5;
    }
    
    public void registerRenderer(final Feature feature) {
        super.registerRenderer(feature);
        ToolOverrideList.putOverride((Item)this, (BiFunction)ChaoticStaffOfPower::handleTransforms);
    }
    
    @SideOnly(Side.CLIENT)
    private static IModelState handleTransforms(final ItemCameraTransforms.TransformType transformType, final IModelState state) {
        return (IModelState)((transformType == ItemCameraTransforms.TransformType.FIXED || transformType == ItemCameraTransforms.TransformType.GROUND) ? ToolTransforms.STAFF_STATE : state);
    }
    
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DATextures.CHAOTIC_STAFF_OF_POWER, (Object)new ResourceLocation("draconicadditions", "models/item/tools/chaotic_staff_of_power.obj"));
    }
}
