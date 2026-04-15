// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import vazkii.botania.client.core.handler.ModelHandler;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class ItemAncientWill extends ItemMod
{
    private static final int SUBTYPES = 6;
    
    public ItemAncientWill() {
        super("ancientWill");
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 6; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flag) {
        this.addStringToTooltip(I18n.func_135052_a("botaniamisc.craftToAddWill", new Object[0]), list);
        this.addStringToTooltip(I18n.func_135052_a("botania.armorset.will" + stack.func_77952_i() + ".shortDesc", new Object[0]), list);
    }
    
    public void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 6, "ancientWill");
    }
}
