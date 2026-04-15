// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.Item;
import net.minecraft.item.EnumRarity;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.item.ItemStack;

public class ItemShaderBag extends ItemIEBase
{
    public ItemShaderBag() {
        super("shader_bag", 64, new String[0]);
    }
    
    public boolean hasCustomItemColours() {
        return true;
    }
    
    public int getColourForIEItem(final ItemStack stack, final int pass) {
        return ClientUtils.getFormattingColour(this.func_77613_e(stack).field_77937_e);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = ShaderRegistry.sortedRarityMap.size() - 1; i >= 0; --i) {
                final EnumRarity rarity = ShaderRegistry.sortedRarityMap.get(i);
                final ItemStack s = new ItemStack((Item)this);
                ItemNBTHelper.setString(s, "rarity", rarity.toString());
                list.add((Object)s);
            }
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        return this.func_77613_e(stack).field_77934_f + " " + super.func_77653_i(stack);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        final String r = ItemNBTHelper.getString(stack, "rarity");
        for (final EnumRarity rarity : EnumRarity.values()) {
            if (rarity.toString().equalsIgnoreCase(r)) {
                return rarity;
            }
        }
        return EnumRarity.COMMON;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K && ShaderRegistry.totalWeight.containsKey(stack.func_77953_t())) {
            final String shader = ShaderRegistry.getRandomShader(player.func_70005_c_(), player.func_70681_au(), stack.func_77953_t(), true);
            if (shader == null || shader.isEmpty()) {
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
            }
            final ItemStack shaderItem = new ItemStack((Item)IEContent.itemShader);
            ItemNBTHelper.setString(shaderItem, "shader_name", shader);
            if (ShaderRegistry.sortedRarityMap.indexOf(ShaderRegistry.shaderRegistry.get(shader).getRarity()) <= ShaderRegistry.sortedRarityMap.indexOf(EnumRarity.EPIC) && ShaderRegistry.sortedRarityMap.indexOf(stack.func_77953_t()) >= ShaderRegistry.sortedRarityMap.indexOf(EnumRarity.COMMON)) {
                Utils.unlockIEAdvancement(player, "main/secret_luckofthedraw");
            }
            stack.func_190918_g(1);
            if (stack.func_190916_E() <= 0) {
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)shaderItem);
            }
            if (!player.field_71071_by.func_70441_a(shaderItem)) {
                player.func_146097_a(shaderItem, false, true);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
}
