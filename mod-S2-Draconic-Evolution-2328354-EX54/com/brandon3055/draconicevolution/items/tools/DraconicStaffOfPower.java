// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.draconicevolution.utils.DETextures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.brandon3055.brandonscore.lib.PairKV;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.model.tool.ToolTransforms;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.client.model.tool.ToolOverrideList;
import com.brandon3055.brandonscore.registry.Feature;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.DoubleConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.IReaperItem;

public class DraconicStaffOfPower extends MiningToolBase implements IAOEWeapon, IReaperItem
{
    public DraconicStaffOfPower() {
        super(DraconicStaffOfPower.PICKAXE_OVERRIDES);
        this.setHarvestLevel("pickaxe", 10);
        this.setHarvestLevel("axe", 10);
        this.setHarvestLevel("shovel", 10);
    }
    
    @Override
    public double getBaseMinSpeedConfig() {
        return ToolStats.DRA_STAFF_MINING_SPEED;
    }
    
    @Override
    public double getBaseAttackSpeedConfig() {
        return ToolStats.DRA_STAFF_ATTACK_SPEED;
    }
    
    @Override
    public double getBaseAttackDamageConfig() {
        return ToolStats.DRA_STAFF_ATTACK_DAMAGE;
    }
    
    @Override
    public int getBaseMinAOEConfig() {
        return ToolStats.BASE_DRACONIC_MINING_AOE + 1;
    }
    
    @Override
    public void loadEnergyStats() {
        this.setEnergyStats(ToolStats.DRACONIC_BASE_CAPACITY * 3, 16000000, 0);
    }
    
    @Override
    public List<String> getValidUpgrades(final ItemStack stack) {
        final List<String> list = super.getValidUpgrades(stack);
        list.add("attackDmg");
        list.add("attackAOE");
        return list;
    }
    
    @Override
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 3;
    }
    
    @Override
    public int getToolTier(final ItemStack stack) {
        return 2;
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !this.getDisabledEnchants(stack).containsKey(enchantment) && (super.canApplyAtEnchantingTable(stack, enchantment) || enchantment.field_77351_y == EnumEnchantmentType.WEAPON);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    @Override
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        return super.onBlockStartBreak(itemstack, pos, player);
    }
    
    @Override
    public double getMaxWeaponAOE(final ItemStack stack) {
        final int level = UpgradeHelper.getUpgradeLevel(stack, "attackAOE");
        if (level == 0) {
            return 2.0;
        }
        if (level == 1) {
            return 3.0;
        }
        if (level == 2) {
            return 5.0;
        }
        if (level == 3) {
            return 8.0;
        }
        if (level == 4) {
            return 15.0;
        }
        return 0.0;
    }
    
    @Override
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        registry.register(stack, new DoubleConfigField("attackAOE", this.getMaxWeaponAOE(stack), 0.0, this.getMaxWeaponAOE(stack), "config.field.attackAOE.description", IItemConfigField.EnumControlType.SLIDER));
        return super.getFields(stack, registry);
    }
    
    @Override
    public double getWeaponAOE(final ItemStack stack) {
        return ToolConfigHelper.getDoubleField("attackAOE", stack);
    }
    
    @Override
    public void setWeaponAOE(final ItemStack stack, final double value) {
        ToolConfigHelper.setDoubleField("attackAOE", stack, value);
    }
    
    @Override
    public int getReaperLevel(final ItemStack stack) {
        return 3;
    }
    
    @Override
    public void registerRenderer(final Feature feature) {
        super.registerRenderer(feature);
        ToolOverrideList.putOverride((Item)this, DraconicStaffOfPower::handleTransforms);
    }
    
    @SideOnly(Side.CLIENT)
    private static IModelState handleTransforms(final ItemCameraTransforms.TransformType transformType, final IModelState state) {
        return (IModelState)((transformType == ItemCameraTransforms.TransformType.FIXED || transformType == ItemCameraTransforms.TransformType.GROUND) ? ToolTransforms.STAFF_STATE : state);
    }
    
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DETextures.DRACONIC_STAFF_OF_POWER, (Object)new ResourceLocation("draconicevolution", "models/item/tools/draconic_staff_of_power.obj"));
    }
}
