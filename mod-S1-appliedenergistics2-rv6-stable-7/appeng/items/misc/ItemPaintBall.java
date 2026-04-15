// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.misc;

import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import appeng.api.util.AEColor;
import appeng.core.localization.GuiText;
import net.minecraft.item.ItemStack;
import appeng.items.AEBaseItem;

public class ItemPaintBall extends AEBaseItem
{
    private static final int DAMAGE_THRESHOLD = 20;
    
    public ItemPaintBall() {
        this.func_77627_a(true);
    }
    
    public String func_77653_i(final ItemStack is) {
        return super.func_77653_i(is) + " - " + this.getExtraName(is);
    }
    
    private String getExtraName(final ItemStack is) {
        return ((is.func_77952_i() >= 20) ? (GuiText.Lumen.getLocal() + ' ') : "") + this.getColor(is);
    }
    
    public AEColor getColor(final ItemStack is) {
        int dmg = is.func_77952_i();
        if (dmg >= 20) {
            dmg -= 20;
        }
        if (dmg >= AEColor.values().length) {
            return AEColor.TRANSPARENT;
        }
        return AEColor.values()[dmg];
    }
    
    @Override
    protected void getCheckedSubItems(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
        for (final AEColor c : AEColor.values()) {
            if (c != AEColor.TRANSPARENT) {
                itemStacks.add((Object)new ItemStack((Item)this, 1, c.ordinal()));
            }
        }
        for (final AEColor c : AEColor.values()) {
            if (c != AEColor.TRANSPARENT) {
                itemStacks.add((Object)new ItemStack((Item)this, 1, 20 + c.ordinal()));
            }
        }
    }
    
    public static boolean isLumen(final ItemStack is) {
        final int dmg = is.func_77952_i();
        return dmg >= 20;
    }
}
