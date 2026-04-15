// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.items.curios;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import thaumcraft.common.items.ItemTCBase;

public class ItemEnchantmentPlaceholder extends ItemTCBase
{
    public ItemEnchantmentPlaceholder() {
        super("enchanted_placeholder", new String[0]);
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return false;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.RARE;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        tooltip.add(TextFormatting.ITALIC + "" + TextFormatting.DARK_AQUA + I18n.func_74838_a("item.enchanted_placeholder.text"));
    }
    
    public boolean func_150897_b(final IBlockState blockIn) {
        return true;
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        return true;
    }
    
    public int getHarvestLevel(final ItemStack stack, final String toolClass, final EntityPlayer player, final IBlockState blockState) {
        return 99;
    }
}
