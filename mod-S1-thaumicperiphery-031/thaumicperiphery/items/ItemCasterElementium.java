// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import thaumicperiphery.ThaumicPeriphery;
import java.text.DecimalFormat;
import vazkii.botania.api.mana.IManaUsingItem;
import thaumcraft.common.items.casters.ItemCaster;

public class ItemCasterElementium extends ItemCaster implements IManaUsingItem
{
    public static final float MANA_RATIO = 50.0f;
    DecimalFormat myFormatter;
    
    public ItemCasterElementium() {
        super("caster_elementium", 0);
        this.myFormatter = new DecimalFormat("#######.#");
        this.func_77637_a(ThaumicPeriphery.thaumicPeripheryTab);
    }
    
    public boolean consumeVis(final ItemStack is, final EntityPlayer player, float amount, final boolean crafting, final boolean sim) {
        amount *= this.getConsumptionModifier(is, player, crafting);
        return ManaItemHandler.requestManaExact(is, player, (int)amount, !sim);
    }
    
    public float getConsumptionModifier(final ItemStack is, final EntityPlayer player, final boolean crafting) {
        float consumptionModifier = 1.0f;
        if (player != null) {
            consumptionModifier -= ManaItemHandler.getFullDiscountForTools(player, is);
        }
        return Math.max(consumptionModifier, 0.1f) * 50.0f;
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
        if (this.getFocus(stack) != null) {
            tooltip.add(TextFormatting.BOLD + "" + TextFormatting.ITALIC + "" + TextFormatting.GREEN + this.getFocus(stack).func_77653_i(this.getFocusStack(stack)));
            this.getFocus(stack).addFocusInformation(this.getFocusStack(stack), worldIn, (List)tooltip, flagIn);
        }
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
}
