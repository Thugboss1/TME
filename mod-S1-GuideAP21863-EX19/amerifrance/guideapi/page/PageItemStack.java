// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class PageItemStack extends PageText
{
    public ItemStack stack;
    
    public PageItemStack(final String draw, final ItemStack stack) {
        super(draw, 60);
        this.stack = stack;
    }
    
    public PageItemStack(final String draw, final Item item) {
        this(draw, new ItemStack(item));
    }
    
    public PageItemStack(final String draw, final Block block) {
        this(draw, new ItemStack(block));
    }
    
    public PageItemStack(final String draw, final String entry) {
        super(draw, 60);
        this.stack = new ItemStack((Block)Blocks.field_150480_ab);
        if (!OreDictionary.getOres(entry).isEmpty()) {
            for (int i = 0; i < OreDictionary.getOres(entry).size(); ++i) {
                final ItemStack stack = (ItemStack)OreDictionary.getOres(entry).get(i);
                this.stack = stack;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        GuiHelper.drawScaledItemStack(this.stack, guiLeft + 75, guiTop + 20, 3.0f);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PageItemStack)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final PageItemStack that = (PageItemStack)o;
        return (this.stack != null) ? this.stack.equals(that.stack) : (that.stack == null);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + ((this.stack != null) ? this.stack.hashCode() : 0);
        return result;
    }
}
