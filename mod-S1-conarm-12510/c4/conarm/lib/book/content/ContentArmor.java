// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.book.content;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.mantle.client.book.data.element.ImageData;
import slimeknights.mantle.util.ItemStackList;
import slimeknights.tconstruct.library.book.elements.ElementTinkerItem;
import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.tconstruct.library.book.content.ContentTool;
import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import slimeknights.mantle.client.book.data.BookData;
import java.util.Collection;
import com.google.common.collect.Lists;
import c4.conarm.common.ConstructsRegistry;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import c4.conarm.lib.ArmoryRegistry;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.element.TextData;
import c4.conarm.lib.armor.ArmorPart;
import c4.conarm.lib.armor.ArmorCore;
import java.util.List;
import slimeknights.tconstruct.library.book.TinkerPage;

public class ContentArmor extends TinkerPage
{
    public static final transient String ID = "armor";
    private transient List<ArmorCore> armor;
    private transient List<ArmorPart> coreParts;
    public TextData[] text;
    public String[] properties;
    
    public ContentArmor() {
        this.text = new TextData[0];
        this.properties = new String[0];
    }
    
    public ContentArmor(final List<ArmorCore> armor) {
        this.text = new TextData[0];
        this.properties = new String[0];
        this.armor = armor;
    }
    
    public void load() {
        if (this.armor == null) {
            this.armor = new ArrayList<ArmorCore>();
            this.armor = ArmoryRegistry.getArmor().stream().filter(armorCore -> armorCore.getAppearanceName().equals("classic")).collect((Collector<? super Object, ?, List<ArmorCore>>)Collectors.toList());
        }
        if (this.coreParts == null) {
            (this.coreParts = new ArrayList<ArmorPart>()).addAll(Lists.newArrayList((Object[])new ArmorPart[] { ConstructsRegistry.helmetCore, ConstructsRegistry.chestCore, ConstructsRegistry.leggingsCore, ConstructsRegistry.bootsCore }));
        }
    }
    
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        this.addTitle((ArrayList)list, this.parent.translate("armor.title"));
        final int padding = 5;
        final int h = GuiBook.PAGE_WIDTH / 3 - 10;
        int y = 16;
        list.add((BookElement)new ElementText(padding, y, GuiBook.PAGE_WIDTH - padding * 2, h, this.text));
        final ImageData img = ContentTool.IMG_SLOTS;
        final int imgX = GuiBook.PAGE_WIDTH - img.width - 8;
        final int imgY = GuiBook.PAGE_HEIGHT - img.height - 16;
        final int armorX = imgX + (img.width - 16) / 2;
        final int armorY = imgY + 28;
        y = imgY - 6;
        if (this.properties.length > 0) {
            final TextData head = new TextData(this.parent.translate("armor.properties"));
            head.underlined = true;
            list.add((BookElement)new ElementText(padding, y, 86 - padding, GuiBook.PAGE_HEIGHT - h - 20, new TextData[] { head }));
            final List<TextData> effectData = Lists.newArrayList();
            for (final String e : this.properties) {
                effectData.add(new TextData("\u25cf "));
                effectData.add(new TextData(e));
                effectData.add(new TextData("\n"));
            }
            y += 10;
            list.add((BookElement)new ElementText(padding, y, GuiBook.PAGE_WIDTH / 2 + 5, GuiBook.PAGE_HEIGHT - h - 20, (Collection)effectData));
        }
        final int[] slotX = { -21, -25, 0, 25, 21 };
        final int[] slotY = { 22, -4, -25, -4, 22 };
        list.add((BookElement)new ElementImage(imgX + (img.width - ContentTool.IMG_TABLE.width) / 2, imgY + 28, -1, -1, ContentTool.IMG_TABLE));
        list.add((BookElement)new ElementImage(imgX, imgY, -1, -1, img, book.appearance.slotColor));
        final ItemStackList demo = this.getDemoArmor();
        final ElementTinkerItem toolItem = new ElementTinkerItem(armorX, armorY, 1.0f, (Collection)demo);
        toolItem.noTooltip = true;
        list.add((BookElement)toolItem);
        list.add((BookElement)new ElementImage(armorX - 3, armorY - 3, -1, -1, ContentTool.IMG_SLOT_1, 16777215));
        final Material material = this.armor.get(0).getMaterialForPartForGuiRendering(0);
        final ItemStackList stacks = ItemStackList.withSize(this.coreParts.size());
        for (int i = 0; i < this.coreParts.size(); ++i) {
            stacks.set(i, (Object)this.coreParts.get(i).getItemstackWithMaterial(material));
        }
        final ElementTinkerItem partItem = new ElementTinkerItem(armorX + slotX[0], armorY + slotY[0], 1.0f, (Collection)stacks);
        partItem.noTooltip = true;
        list.add((BookElement)partItem);
        final ElementTinkerItem plateItem = new ElementTinkerItem(armorX + slotX[1], armorY + slotY[1], 1.0f, ConstructsRegistry.armorPlate.getItemstackWithMaterial(this.armor.get(0).getMaterialForPartForGuiRendering(1)));
        plateItem.noTooltip = true;
        list.add((BookElement)plateItem);
        final ElementTinkerItem trimItem = new ElementTinkerItem(armorX + slotX[2], armorY + slotY[2], 1.0f, ConstructsRegistry.armorTrim.getItemstackWithMaterial(this.armor.get(0).getMaterialForPartForGuiRendering(2)));
        trimItem.noTooltip = true;
        list.add((BookElement)trimItem);
    }
    
    protected ItemStackList getDemoArmor() {
        final ItemStackList demo = ItemStackList.withSize(this.armor.size());
        for (int i = 0; i < this.armor.size(); ++i) {
            if (this.armor.get(i) != null) {
                demo.set(i, (Object)this.armor.get(i).buildItemForRenderingInGui());
            }
            else if (this.armor != null) {
                demo.set(i, (Object)new ItemStack((Item)this.armor.get(i)));
            }
        }
        return demo;
    }
}
