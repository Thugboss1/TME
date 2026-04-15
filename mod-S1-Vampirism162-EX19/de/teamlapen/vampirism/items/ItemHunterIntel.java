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
import de.teamlapen.vampirism.player.hunter.HunterLevelingConf;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemHunterIntel extends VampirismItem
{
    private static final String name = "hunter_intel";
    
    public ItemHunterIntel() {
        super("hunter_intel");
        this.field_77787_bX = true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(TextFormatting.RED + UtilLib.translate("text.vampirism.for_level") + ": " + HunterLevelingConf.instance().getLevelForHunterIntelMeta(stack.func_77960_j()));
    }
    
    public ITextComponent getDisplayName(final ItemStack stack) {
        return new TextComponentTranslation(this.func_77658_a() + ".name", new Object[0]).func_150257_a((ITextComponent)new TextComponentString(" ")).func_150257_a((ITextComponent)new TextComponentTranslation("text.vampirism.for_level", new Object[0])).func_150257_a((ITextComponent)new TextComponentString(" " + HunterLevelingConf.instance().getLevelForHunterIntelMeta(stack.func_77960_j())));
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            int i = 0;
            while (true) {
                final int n = i;
                HunterLevelingConf.instance().getClass();
                if (n >= 11 - 1) {
                    break;
                }
                items.add((Object)new ItemStack((Item)this, 1, i));
                ++i;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
}
