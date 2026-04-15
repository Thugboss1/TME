// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemPureBlood extends VampirismItem
{
    public static final int COUNT = 6;
    private static final String name = "pure_blood";
    
    public ItemPureBlood() {
        super("pure_blood");
        this.func_77627_a(true);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(TextFormatting.RED + UtilLib.translate("text.vampirism.purity") + ": " + (stack.func_77952_i() + 1) + "/" + 5);
    }
    
    public ITextComponent getDisplayName(final ItemStack stack) {
        final ITextComponent t = (ITextComponent)new TextComponentTranslation(this.func_77658_a() + ".name", new Object[0]);
        if (stack.func_77960_j() != 32767) {
            t.func_150257_a((ITextComponent)new TextComponentString(" ")).func_150257_a((ITextComponent)new TextComponentTranslation("text.vampirism.purity", new Object[0])).func_150257_a((ITextComponent)new TextComponentString(" " + (stack.func_77952_i() + 1)));
        }
        return t;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 5; ++i) {
                items.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
}
