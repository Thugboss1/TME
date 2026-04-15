// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import thaumcraft.common.items.casters.ItemFocus;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import thaumcraft.common.items.casters.CasterManager;
import teamroots.embers.util.EmberInventoryUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import thaumicperiphery.ThaumicPeriphery;
import java.text.DecimalFormat;
import thaumcraft.common.items.casters.ItemCaster;

public class ItemCasterEmber extends ItemCaster
{
    public static final float EMBER_RATIO = 7.0f;
    DecimalFormat myFormatter;
    
    public ItemCasterEmber() {
        super("caster_ember", 0);
        this.myFormatter = new DecimalFormat("#######.#");
        this.func_77637_a(ThaumicPeriphery.thaumicPeripheryTab);
    }
    
    public boolean consumeVis(final ItemStack is, final EntityPlayer player, float amount, final boolean crafting, final boolean sim) {
        amount *= this.getConsumptionModifier(is, player, crafting);
        amount = (int)(amount * 10.0f) / 10.0f;
        if (EmberInventoryUtil.getEmberTotal(player) < amount) {
            return false;
        }
        if (!sim) {
            EmberInventoryUtil.removeEmber(player, (double)amount);
        }
        return true;
    }
    
    public float getConsumptionModifier(final ItemStack is, final EntityPlayer player, final boolean crafting) {
        float consumptionModifier = 1.0f;
        if (player != null) {
            consumptionModifier -= CasterManager.getTotalVisDiscount(player);
        }
        return Math.max(consumptionModifier, 0.1f) * 7.0f;
    }
    
    public void func_77663_a(final ItemStack is, final World w, final Entity e, final int slot, final boolean currentItem) {
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == ThaumicPeriphery.thaumicPeripheryTab || tab == CreativeTabs.field_78027_g) {
            items.add((Object)new ItemStack((Item)this));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77942_o()) {
            String text = "";
            final ItemStack focus = this.getFocusStack(stack);
            if (focus != null && !focus.func_190926_b()) {
                final float amt = ((ItemFocus)focus.func_77973_b()).getVisCost(focus) * 7.0f;
                if (amt > 0.0f) {
                    text = "§r" + this.myFormatter.format(amt) + " " + I18n.func_74838_a("item.Focus.cost_ember");
                }
            }
            tooltip.add(TextFormatting.ITALIC + "" + TextFormatting.RED + I18n.func_74838_a("thaumicperiphery.ember.cost") + " " + text);
        }
        if (this.getFocus(stack) != null) {
            tooltip.add(TextFormatting.BOLD + "" + TextFormatting.ITALIC + "" + TextFormatting.GREEN + this.getFocus(stack).func_77653_i(this.getFocusStack(stack)));
            this.getFocus(stack).addFocusInformation(this.getFocusStack(stack), worldIn, (List)tooltip, flagIn);
        }
    }
}
