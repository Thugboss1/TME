// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import codechicken.nei.util.helper.GuiHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import codechicken.nei.LayoutManager;
import codechicken.lib.vec.Rectangle4i;

public class OptionUtilities extends OptionStringSet
{
    public OptionUtilities(final String name) {
        super(name);
        this.options.add("time");
        this.options.add("rain");
        this.options.add("heal");
        this.options.add("delete");
        this.options.add("magnet");
        this.options.add("gamemode");
        this.options.add("enchant");
        this.options.add("potion");
        this.options.add("item");
        this.groups.put((Object)"gamemode", (Object)"creative");
        this.groups.put((Object)"gamemode", (Object)"creative+");
        this.groups.put((Object)"gamemode", (Object)"adventure");
    }
    
    @Override
    public void drawIcons() {
        int x = this.buttonX();
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(120, 24, 12, 12));
        x += 24;
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(120, 12, 12, 12));
        x += 24;
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(168, 24, 12, 12));
        x += 24;
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(144, 12, 12, 12));
        x += 24;
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(180, 24, 12, 12));
        x += 24;
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(132, 12, 12, 12));
        x += 24;
        RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        final ItemStack sword = new ItemStack(Items.field_151048_u);
        sword.func_77966_a(Enchantment.func_180305_b("sharpness"), 1);
        GuiHelper.drawItem(x + 2, 2, sword);
        x += 24;
        GuiHelper.drawItem(x + 2, 2, new ItemStack((Item)Items.field_151068_bn));
        x += 24;
        GuiHelper.drawItem(x + 2, 2, new ItemStack(Blocks.field_150348_b));
        x += 24;
    }
}
