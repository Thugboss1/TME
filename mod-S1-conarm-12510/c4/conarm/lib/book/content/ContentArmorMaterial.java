// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.book.content;

import c4.conarm.common.ConstructsRegistry;
import c4.conarm.lib.armor.ArmorCore;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.smeltery.block.BlockCasting;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.Block;
import slimeknights.tconstruct.tools.common.block.BlockToolTable;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.mantle.util.LocUtils;
import slimeknights.mantle.client.gui.book.element.ElementItem;
import c4.conarm.lib.armor.ArmorPart;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import java.util.List;
import slimeknights.tconstruct.library.book.elements.ElementTinkerItem;
import slimeknights.tconstruct.library.tools.IToolPart;
import c4.conarm.lib.ArmoryRegistry;
import com.google.common.collect.Lists;
import java.util.Collection;
import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.mantle.client.book.data.element.TextData;
import c4.conarm.lib.materials.ArmorMaterialType;
import slimeknights.tconstruct.library.traits.ITrait;
import java.util.LinkedHashSet;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.book.content.ContentMaterial;

public class ContentArmorMaterial extends ContentMaterial
{
    public static final String ID = "armormaterial";
    private transient Material material;
    
    public ContentArmorMaterial(final Material material) {
        super(material);
        this.material = material;
    }
    
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        this.addTitle((ArrayList)list, this.material.getLocalizedNameColored(), true);
        this.addDisplayItems(list, rightSide ? (GuiBook.PAGE_WIDTH - 18) : 0);
        final int col_margin = 22;
        final int top = 15;
        final int left = rightSide ? 0 : col_margin;
        int y = top + 10;
        final int x = left + 10;
        final int w = GuiBook.PAGE_WIDTH / 2 - 10;
        final LinkedHashSet<ITrait> allTraits = new LinkedHashSet<ITrait>();
        this.addStatsDisplay(x, y, w, list, allTraits, ArmorMaterialType.CORE);
        this.addStatsDisplay(x + w, y, w - 10, list, allTraits, ArmorMaterialType.PLATES);
        y += 55 + 10 * this.material.getAllTraitsForStats(ArmorMaterialType.CORE).size();
        this.addStatsDisplay(x, y, w - 10, list, allTraits, ArmorMaterialType.TRIM);
        final String flavour = this.parent.parent.parent.strings.get(String.format("%s.flavour", this.material.getIdentifier()));
        if (flavour != null) {
            final TextData flavourData = new TextData("\"" + flavour + "\"");
            flavourData.italic = true;
            list.add((BookElement)new ElementText(x + w, y, w - 16, 60, new TextData[] { flavourData }));
        }
    }
    
    private void addStatsDisplay(final int x, int y, final int w, final ArrayList<BookElement> list, final LinkedHashSet<ITrait> allTraits, final String stattype) {
        final IMaterialStats stats = this.material.getStats(stattype);
        if (stats == null) {
            return;
        }
        final List<ITrait> traits = this.material.getAllTraitsForStats(stats.getIdentifier());
        allTraits.addAll((Collection<?>)traits);
        final List<ItemStack> parts = Lists.newLinkedList();
        for (final IToolPart part : ArmoryRegistry.armorParts) {
            if (part.hasUseForStat(stats.getIdentifier())) {
                parts.add(part.getItemstackWithMaterial(this.material));
            }
        }
        if (parts.size() > 0) {
            final ElementItem display = (ElementItem)new ElementTinkerItem(x, y + 1, 0.5f, (Collection)parts);
            list.add((BookElement)display);
        }
        final ElementText name = new ElementText(x + 10, y, w - 10, 10, stats.getLocalizedName());
        name.text[0].underlined = true;
        list.add((BookElement)name);
        y += 12;
        final List<TextData> lineData = Lists.newArrayList();
        lineData.addAll(getStatLines(stats));
        lineData.addAll(getTraitLines((List)traits, this.material));
        list.add((BookElement)new ElementText(x, y, w, GuiBook.PAGE_HEIGHT, (Collection)lineData));
    }
    
    public static List<TextData> getStatLines(final IMaterialStats stats) {
        final List<TextData> lineData = new ArrayList<TextData>();
        for (int i = 0; i < stats.getLocalizedInfo().size(); ++i) {
            final TextData text = new TextData((String)stats.getLocalizedInfo().get(i));
            final String line = stats.getLocalizedDesc().get(i);
            text.tooltip = LocUtils.convertNewlines(line).split("\n");
            lineData.add(text);
            lineData.add(new TextData("\n"));
        }
        return lineData;
    }
    
    private void addDisplayItems(final ArrayList<BookElement> list, final int x) {
        final List<ElementItem> displayArmor = Lists.newArrayList();
        int y = 10;
        if (!this.material.getRepresentativeItem().func_190926_b()) {
            displayArmor.add((ElementItem)new ElementTinkerItem(this.material.getRepresentativeItem()));
        }
        if (this.material.isCraftable()) {
            final ItemStack partbuilder = new ItemStack((Block)TinkerTools.toolTables, 1, BlockToolTable.TableTypes.PartBuilder.meta);
            final ElementItem elementItem = (ElementItem)new ElementTinkerItem(partbuilder);
            elementItem.tooltip = (List)ImmutableList.of((Object)this.parent.translate("material.craft_partbuilder"));
            displayArmor.add(elementItem);
        }
        if (this.material.isCastable()) {
            final ItemStack basin = new ItemStack((Block)TinkerSmeltery.castingBlock, 1, BlockCasting.CastingType.BASIN.getMeta());
            final ElementItem elementItem = (ElementItem)new ElementTinkerItem(basin);
            final String text = this.parent.translate("material.craft_casting");
            elementItem.tooltip = (List)ImmutableList.of((Object)String.format(text, this.material.getFluid().getLocalizedName(new FluidStack(this.material.getFluid(), 0))));
            displayArmor.add(elementItem);
        }
        final ArmorCore[] array;
        final ArmorCore[] armory = array = new ArmorCore[] { ConstructsRegistry.helmet, ConstructsRegistry.chestplate, ConstructsRegistry.leggings, ConstructsRegistry.boots };
        for (final ArmorCore armor : array) {
            if (armor != null) {
                final ImmutableList.Builder<Material> builder = (ImmutableList.Builder<Material>)ImmutableList.builder();
                for (int i = 0; i < armor.getRequiredComponents().size(); ++i) {
                    builder.add((Object)this.material);
                }
                final ItemStack builtArmor = armor.buildItem((List<Material>)builder.build());
                if (armor.hasValidMaterials(builtArmor)) {
                    displayArmor.add((ElementItem)new ElementTinkerItem(builtArmor));
                }
                if (displayArmor.size() == 9) {
                    break;
                }
            }
        }
        if (!displayArmor.isEmpty()) {
            for (final ElementItem element : displayArmor) {
                element.x = x;
                element.y = y;
                element.scale = 1.0f;
                y += 16;
                list.add((BookElement)element);
            }
        }
    }
}
