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
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.DoubleConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.IReaperItem;

public class WyvernSword extends ToolBase implements IAOEWeapon, IReaperItem
{
    @Override
    public double getBaseAttackSpeedConfig() {
        return ToolStats.WYV_SWORD_ATTACK_SPEED;
    }
    
    @Override
    public double getBaseAttackDamageConfig() {
        return ToolStats.WYV_SWORD_ATTACK_DAMAGE;
    }
    
    @Override
    public void loadEnergyStats() {
        this.setEnergyStats(ToolStats.WYVERN_BASE_CAPACITY, 512000, 0);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return this.canHarvestBlock(state, stack) ? 25.0f : 1.0f;
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        final Material mat = state.func_185904_a();
        return mat.func_76222_j() || mat == Material.field_151569_G || mat == Material.field_151580_n || mat == Material.field_151593_r || mat == Material.field_151584_j || mat == Material.field_151585_k;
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
        return 2;
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !this.getDisabledEnchants(stack).containsKey(enchantment) && (enchantment.field_77351_y == EnumEnchantmentType.WEAPON || enchantment.field_77351_y == EnumEnchantmentType.ALL);
    }
    
    @Override
    public int getToolTier(final ItemStack stack) {
        return 0;
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        final boolean cancel = super.onBlockStartBreak(itemstack, pos, player) || player.field_71075_bZ.field_75098_d;
        if (cancel && player instanceof EntityPlayerMP) {
            ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketBlockChange(player.field_70170_p, pos));
        }
        return cancel;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        registry.register(stack, new DoubleConfigField("attackAOE", this.getMaxWeaponAOE(stack), 0.0, this.getMaxWeaponAOE(stack), "config.field.attackAOE.description", IItemConfigField.EnumControlType.SLIDER));
        this.addEnchantConfig(stack, registry);
        return registry;
    }
    
    @Override
    public double getWeaponAOE(final ItemStack stack) {
        return ToolConfigHelper.getDoubleField("attackAOE", stack);
    }
    
    @Override
    public double getMaxWeaponAOE(final ItemStack stack) {
        final int level = UpgradeHelper.getUpgradeLevel(stack, "attackAOE");
        if (level == 0) {
            return 0.0;
        }
        if (level == 1) {
            return 1.0;
        }
        if (level == 2) {
            return 2.0;
        }
        if (level == 3) {
            return 5.0;
        }
        if (level == 4) {
            return 10.0;
        }
        return 0.0;
    }
    
    @Override
    public void setWeaponAOE(final ItemStack stack, final double value) {
        ToolConfigHelper.setDoubleField("attackAOE", stack, value);
    }
    
    @Override
    public int getReaperLevel(final ItemStack stack) {
        return 1;
    }
    
    @Override
    public void registerRenderer(final Feature feature) {
        super.registerRenderer(feature);
        ToolOverrideList.putOverride((Item)this, WyvernSword::handleTransforms);
    }
    
    @SideOnly(Side.CLIENT)
    private static IModelState handleTransforms(final ItemCameraTransforms.TransformType transformType, final IModelState state) {
        return (IModelState)((transformType == ItemCameraTransforms.TransformType.FIXED || transformType == ItemCameraTransforms.TransformType.GROUND) ? ToolTransforms.WY_SWORD_STATE : state);
    }
    
    @SideOnly(Side.CLIENT)
    public PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack stack) {
        return (PairKV<TextureAtlasSprite, ResourceLocation>)new PairKV((Object)DETextures.WYVERN_SWORD, (Object)new ResourceLocation("draconicevolution", "models/item/tools/wyvern_sword.obj"));
    }
}
