// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import forestry.api.genetics.IAlleleSpecies;
import javax.annotation.Nullable;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import forestry.core.items.ItemForestry;

public abstract class ItemGE extends ItemForestry
{
    protected ItemGE(final CreativeTabs creativeTab) {
        super(creativeTab);
        this.func_77627_a(true);
    }
    
    @Nullable
    public abstract IIndividual getIndividual(final ItemStack p0);
    
    protected abstract IAlleleSpecies getSpecies(final ItemStack p0);
    
    public boolean func_77645_m() {
        return false;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public boolean func_77651_p() {
        return true;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return false;
        }
        final IAlleleSpecies species = this.getSpecies(stack);
        return species.hasEffect();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (itemstack.func_77978_p() == null) {
            return;
        }
        final IIndividual individual = this.getIndividual(itemstack);
        if (individual != null && individual.isAnalyzed()) {
            if (GuiScreen.func_146272_n()) {
                individual.addTooltip(list);
            }
            else {
                list.add(TextFormatting.ITALIC + "<" + Translator.translateToLocal("for.gui.tooltip.tmi") + ">");
            }
        }
        else {
            list.add("<" + Translator.translateToLocal("for.gui.unknown") + ">");
        }
    }
    
    @Nullable
    public String getCreatorModId(final ItemStack itemStack) {
        final IAlleleSpecies species = this.getSpecies(itemStack);
        return species.getModID();
    }
}
