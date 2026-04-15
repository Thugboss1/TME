// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.content;

import slimeknights.mantle.client.gui.book.Textures;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import slimeknights.mantle.client.gui.book.element.ElementItem;
import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.element.TextData;
import slimeknights.mantle.client.book.data.element.ItemStackData;
import slimeknights.mantle.client.book.data.element.ImageData;

public class ContentSmelting extends PageContent
{
    public static final transient int TEX_SIZE = 128;
    public static final transient ImageData IMG_SMELTING;
    public static final transient int INPUT_X = 5;
    public static final transient int INPUT_Y = 5;
    public static final transient int RESULT_X = 74;
    public static final transient int RESULT_Y = 41;
    public static final transient int FUEL_X = 5;
    public static final transient int FUEL_Y = 77;
    public static final transient float ITEM_SCALE = 2.0f;
    public String title;
    public ItemStackData input;
    public ItemStackData result;
    public TextData[] description;
    
    public ContentSmelting() {
        this.title = "Smelting";
    }
    
    @Override
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        final int x = GuiBook.PAGE_WIDTH / 2 - ContentSmelting.IMG_SMELTING.width / 2;
        final int y = 16;
        final TextData tdTitle = new TextData(this.title);
        tdTitle.underlined = true;
        list.add(new ElementText(0, 0, GuiBook.PAGE_WIDTH, 9, new TextData[] { tdTitle }));
        list.add(new ElementImage(x, y, ContentSmelting.IMG_SMELTING.width, ContentSmelting.IMG_SMELTING.height, ContentSmelting.IMG_SMELTING, book.appearance.slotColor));
        if (this.input != null && !this.input.id.equals("")) {
            list.add(new ElementItem(x + 5, y + 5, 2.0f, (Collection<ItemStack>)this.input.getItems(), this.input.action));
        }
        if (this.result != null && !this.result.id.equals("")) {
            list.add(new ElementItem(x + 74, y + 41, 2.0f, (Collection<ItemStack>)this.result.getItems(), this.result.action));
        }
        list.add(new ElementItem(x + 5, y + 77, 2.0f, (Collection<ItemStack>)this.getFuelsList()));
        if (this.description != null && this.description.length > 0) {
            list.add(new ElementText(0, ContentSmelting.IMG_SMELTING.height + y + 5, GuiBook.PAGE_WIDTH, GuiBook.PAGE_HEIGHT - y - 5, this.description));
        }
    }
    
    public NonNullList<ItemStack> getFuelsList() {
        final NonNullList<ItemStack> fuels = (NonNullList<ItemStack>)NonNullList.func_191197_a(13, (Object)ItemStack.field_190927_a);
        fuels.set(0, (Object)new ItemStack((Block)Blocks.field_150376_bx));
        fuels.set(1, (Object)new ItemStack(Blocks.field_150344_f));
        fuels.set(2, (Object)new ItemStack(Blocks.field_150402_ci));
        fuels.set(3, (Object)new ItemStack(Items.field_151039_o));
        fuels.set(4, (Object)new ItemStack(Items.field_151041_m));
        fuels.set(5, (Object)new ItemStack(Items.field_151017_I));
        fuels.set(6, (Object)new ItemStack(Items.field_151055_y));
        fuels.set(7, (Object)new ItemStack(Items.field_151044_h));
        fuels.set(8, (Object)new ItemStack(Items.field_151129_at));
        fuels.set(9, (Object)new ItemStack(Blocks.field_150345_g));
        fuels.set(10, (Object)new ItemStack(Items.field_151072_bj));
        fuels.set(11, (Object)new ItemStack(Items.field_151038_n));
        fuels.set(12, (Object)new ItemStack(Items.field_151053_p));
        return fuels;
    }
    
    static {
        IMG_SMELTING = new ImageData(Textures.TEX_SMELTING, 0, 0, 110, 114, 128, 128);
    }
}
