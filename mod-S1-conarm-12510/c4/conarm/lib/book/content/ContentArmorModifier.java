// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.book.content;

import slimeknights.tconstruct.library.materials.Material;
import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.tools.TinkerMaterials;
import c4.conarm.lib.armor.ArmorCore;
import slimeknights.mantle.util.ItemStackList;
import slimeknights.mantle.client.book.data.element.ImageData;
import slimeknights.tconstruct.library.book.elements.ElementTinkerItem;
import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.tconstruct.library.book.content.ContentModifier;
import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.tconstruct.library.client.CustomFontColor;
import java.util.Collection;
import slimeknights.tconstruct.library.modifiers.IModifierDisplay;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.tools.TinkerModifiers;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.Lists;
import slimeknights.tconstruct.library.TinkerRegistry;
import c4.conarm.lib.utils.ConstructUtils;
import com.google.gson.annotations.SerializedName;
import slimeknights.mantle.client.book.data.element.TextData;
import net.minecraft.item.Item;
import java.util.List;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.book.TinkerPage;

public class ContentArmorModifier extends TinkerPage
{
    public static final transient String ID = "armormodifier";
    private transient IModifier modifier;
    private transient List<Item> armor;
    public TextData[] text;
    public String[] effects;
    @SerializedName("armormodifier")
    public String modifierName;
    public String[] demoArmor;
    
    public ContentArmorModifier() {
        this.demoArmor = new String[] { ConstructUtils.getResource("chestplate").toString() };
    }
    
    public ContentArmorModifier(final IModifier modifier) {
        this.demoArmor = new String[] { ConstructUtils.getResource("chestplate").toString() };
        this.modifier = modifier;
        this.modifierName = modifier.getIdentifier();
    }
    
    public void load() {
        if (this.modifierName == null) {
            this.modifierName = this.parent.name;
        }
        if (this.modifier == null) {
            this.modifier = TinkerRegistry.getModifier(this.modifierName);
        }
        if (this.armor == null) {
            this.armor = Lists.newArrayList();
            for (final String entry : this.demoArmor) {
                final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(entry));
                if (item != null) {
                    this.armor.add(item);
                }
            }
        }
    }
    
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        if (this.modifier == null) {
            TinkerModifiers.log.error("Modifier " + this.modifierName + " not found");
            return;
        }
        int color = 14540253;
        int inCount = 1;
        ItemStack[][] inputItems = null;
        if (this.modifier instanceof IModifierDisplay) {
            final IModifierDisplay modifierDisplay = (IModifierDisplay)this.modifier;
            color = modifierDisplay.getColor();
            final List<List<ItemStack>> inputList = modifierDisplay.getItems();
            inputItems = new ItemStack[5][];
            for (int i = 0; i < 5; ++i) {
                inputItems[i] = new ItemStack[inputList.size()];
                for (int j = 0; j < inputItems[i].length; ++j) {
                    inputItems[i][j] = ItemStack.field_190927_a;
                }
            }
            for (int i = 0; i < inputList.size(); ++i) {
                final List<ItemStack> inputs = new ArrayList<ItemStack>(inputList.get(i));
                if (inputs.size() > inCount) {
                    inCount = inputs.size();
                }
                for (int k = 0; k < inputs.size() && k < 5; ++k) {
                    ItemStack stack = inputs.get(k);
                    if (!stack.func_190926_b() && stack.func_77960_j() == 32767) {
                        stack = stack.func_77946_l();
                        stack.func_77964_b(0);
                    }
                    inputItems[k][i] = stack;
                }
            }
        }
        this.addTitle((ArrayList)list, CustomFontColor.encodeColor(color) + this.modifier.getLocalizedName(), true);
        final int h = GuiBook.PAGE_WIDTH / 3 - 10;
        list.add((BookElement)new ElementText(10, 20, GuiBook.PAGE_WIDTH - 20, h, this.text));
        if (this.effects.length > 0) {
            final TextData head = new TextData(this.parent.translate("modifier.effect"));
            head.underlined = true;
            list.add((BookElement)new ElementText(10, 20 + h, GuiBook.PAGE_WIDTH / 2 - 5, GuiBook.PAGE_HEIGHT - h - 20, new TextData[] { head }));
            final List<TextData> effectData = Lists.newArrayList();
            for (final String e : this.effects) {
                effectData.add(new TextData("\u25cf "));
                effectData.add(new TextData(e));
                effectData.add(new TextData("\n"));
            }
            list.add((BookElement)new ElementText(10, 30 + h, GuiBook.PAGE_WIDTH / 2 + 5, GuiBook.PAGE_HEIGHT - h - 20, (Collection)effectData));
        }
        ImageData img = null;
        switch (inCount) {
            case 1: {
                img = ContentModifier.IMG_SLOT_1;
                break;
            }
            case 2: {
                img = ContentModifier.IMG_SLOT_2;
                break;
            }
            case 3: {
                img = ContentModifier.IMG_SLOT_3;
                break;
            }
            default: {
                img = ContentModifier.IMG_SLOT_5;
                break;
            }
        }
        int imgX = GuiBook.PAGE_WIDTH / 2 + 20;
        int imgY = GuiBook.PAGE_HEIGHT / 2 + 30;
        imgX = imgX + 29 - img.width / 2;
        imgY = imgY + 20 - img.height / 2;
        final int[] slotX = { 3, 21, 39, 12, 30 };
        final int[] slotY = { 3, 3, 3, 22, 22 };
        list.add((BookElement)new ElementImage(imgX + (img.width - ContentModifier.IMG_TABLE.width) / 2, imgY - 24, -1, -1, ContentModifier.IMG_TABLE));
        list.add((BookElement)new ElementImage(imgX, imgY, -1, -1, img, book.appearance.slotColor));
        final ItemStackList demo = this.getDemoArmor(inputItems);
        final ElementTinkerItem toolItem = new ElementTinkerItem(imgX + (img.width - 16) / 2, imgY - 24, 1.0f, (Collection)demo);
        toolItem.noTooltip = true;
        list.add((BookElement)toolItem);
        list.add((BookElement)new ElementImage(imgX + (img.width - 22) / 2, imgY - 27, -1, -1, ContentModifier.IMG_SLOT_1, 16777215));
        if (inputItems != null) {
            for (int l = 0; l < inCount && l < 5; ++l) {
                list.add((BookElement)new ElementTinkerItem(imgX + slotX[l], imgY + slotY[l], 1.0f, inputItems[l]));
            }
        }
    }
    
    protected ItemStackList getDemoArmor(final ItemStack[][] inputItems) {
        final ItemStackList demo = ItemStackList.withSize(this.armor.size());
        for (int i = 0; i < this.armor.size(); ++i) {
            if (this.armor.get(i) instanceof ArmorCore) {
                final ArmorCore core = (ArmorCore)this.armor.get(i);
                List<Material> mats = (List<Material>)ImmutableList.of((Object)TinkerMaterials.wood, (Object)TinkerMaterials.cobalt, (Object)TinkerMaterials.ardite, (Object)TinkerMaterials.manyullyn);
                mats = mats.subList(0, core.getRequiredComponents().size());
                demo.set(i, (Object)((ArmorCore)this.armor.get(i)).buildItemForRendering(mats));
            }
            else if (this.armor != null) {
                demo.set(i, (Object)new ItemStack((Item)this.armor.get(i)));
            }
            if (!((ItemStack)demo.get(i)).func_190926_b()) {
                this.modifier.apply((ItemStack)demo.get(i));
            }
        }
        return demo;
    }
}
