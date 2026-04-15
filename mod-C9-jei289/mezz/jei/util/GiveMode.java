// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.item.ItemStack;

public enum GiveMode
{
    INVENTORY {
        @Override
        public int getStackSize(final ItemStack itemStack, final int mouseButton) {
            return (mouseButton == 0) ? itemStack.func_77976_d() : 1;
        }
    }, 
    MOUSE_PICKUP {
        @Override
        public int getStackSize(final ItemStack itemStack, final int mouseButton) {
            final boolean modifierActive = GuiScreen.func_146272_n() || Minecraft.func_71410_x().field_71474_y.field_74322_I.isActiveAndMatches(mouseButton - 100);
            return modifierActive ? itemStack.func_77976_d() : 1;
        }
    };
    
    public abstract int getStackSize(final ItemStack p0, final int p1);
}
