// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.genetics.genetics.IGeneItem;
import binnie.core.util.I18N;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import binnie.genetics.CreativeTabGenetics;
import forestry.core.items.IColoredItem;
import binnie.core.item.ItemCore;

public abstract class ItemGene extends ItemCore implements IColoredItem
{
    public ItemGene(final String unlocName) {
        super(unlocName);
        this.func_77625_d(1);
        this.func_77656_e(16);
        this.func_77655_b(unlocName);
        this.func_77637_a(CreativeTabGenetics.INSTANCE);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, @Nullable final World worldIn, final List<String> list, final ITooltipFlag flagIn) {
        final int damage = itemstack.func_77958_k() - itemstack.func_77952_i();
        if (damage == 0) {
            list.add(I18N.localise("genetics.item.gene.empty"));
        }
        else if (damage == 1) {
            list.add("1 " + I18N.localise("genetics.item.gene.charge"));
        }
        else {
            list.add(damage + " " + I18N.localise("genetics.item.gene.charges"));
        }
        final IGeneItem gene = this.getGeneItem(itemstack);
        if (gene != null) {
            gene.getInfo(list);
        }
    }
    
    public int getCharges(final ItemStack stack) {
        return stack.func_77958_k() - stack.func_77952_i();
    }
    
    public abstract String func_77653_i(final ItemStack p0);
    
    public abstract void func_150895_a(final CreativeTabs p0, final NonNullList<ItemStack> p1);
    
    @Nullable
    public abstract IGeneItem getGeneItem(final ItemStack p0);
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final IGeneItem gene = this.getGeneItem(stack);
        if (gene != null) {
            return gene.getColor(tintIndex);
        }
        return 16777215;
    }
    
    public boolean func_77651_p() {
        return true;
    }
    
    public boolean isRepairable() {
        return false;
    }
}
