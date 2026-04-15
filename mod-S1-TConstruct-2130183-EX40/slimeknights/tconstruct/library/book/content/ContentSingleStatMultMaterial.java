// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.content;

import slimeknights.tconstruct.library.tools.IToolPart;
import slimeknights.mantle.client.book.data.element.TextData;
import slimeknights.mantle.client.gui.book.element.ElementItem;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.tconstruct.library.book.elements.ElementTinkerItem;
import net.minecraft.item.ItemStack;
import com.google.common.collect.Lists;
import slimeknights.tconstruct.library.traits.ITrait;
import java.util.LinkedHashSet;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import slimeknights.tconstruct.library.TinkerRegistry;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import com.google.gson.annotations.SerializedName;
import slimeknights.tconstruct.library.materials.Material;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.library.book.TinkerPage;

@SideOnly(Side.CLIENT)
public class ContentSingleStatMultMaterial extends TinkerPage
{
    public static final String ID = "single_stat_material";
    private transient List<Material> materials;
    @SerializedName("materials")
    public String[] materialNames;
    public String materialType;
    
    public ContentSingleStatMultMaterial(final List<Material> materials, final String materialType) {
        this.materials = (List<Material>)ImmutableList.copyOf((Collection)materials);
        this.materialNames = materials.stream().map((Function<? super Object, ?>)Material::getIdentifier).toArray(String[]::new);
        this.materialType = materialType;
    }
    
    public void load() {
        if (this.materials == null) {
            this.materials = Stream.of(this.materialNames).map((Function<? super String, ?>)TinkerRegistry::getMaterial).collect((Collector<? super Object, ?, List<Material>>)Collectors.toList());
        }
    }
    
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        final int yStep = GuiBook.PAGE_HEIGHT / 3;
        for (int i = 0; i < this.materials.size(); ++i) {
            final Material material = this.materials.get(i);
            int y = yStep * i;
            this.addTitle(list, material.getLocalizedNameColored(), true, y);
            final int col_margin = 22;
            final int top = 15;
            final int left = rightSide ? 0 : col_margin;
            y += 20;
            final int x = left + 10;
            final int w = GuiBook.PAGE_WIDTH / 2 - 10;
            final LinkedHashSet<ITrait> allTraits = new LinkedHashSet<ITrait>();
            this.addStatsDisplay(x, y, w, list, material, allTraits, this.materialType);
        }
    }
    
    private void addStatsDisplay(final int x, final int y, final int w, final ArrayList<BookElement> list, final Material material, final LinkedHashSet<ITrait> allTraits, final String stattype) {
        final IMaterialStats stats = material.getStats(stattype);
        if (stats == null) {
            return;
        }
        final int x2 = 10;
        final int x3 = 30;
        final int x4 = 120;
        final List<ITrait> traits = material.getAllTraitsForStats(stats.getIdentifier());
        final List<ItemStack> parts = Lists.newLinkedList();
        parts.addAll(TinkerRegistry.getToolParts().stream().filter(part -> part.hasUseForStat(stats.getIdentifier())).map(part -> part.getItemstackWithMaterial(material)).collect((Collector<? super Object, ?, Collection<? extends ItemStack>>)Collectors.toList()));
        if (parts.size() > 0) {
            final ElementItem display = new ElementTinkerItem(x2, y + 1, 1.0f, parts);
            list.add((BookElement)display);
        }
        final List<TextData> lineData = ContentMaterial.getStatLines(stats);
        final List<TextData> traitLineData = ContentMaterial.getTraitLines(traits, material);
        list.add((BookElement)new ElementText(x3, y, w, GuiBook.PAGE_HEIGHT, (Collection)lineData));
        if (!traitLineData.isEmpty()) {
            list.add((BookElement)new ElementText(x4, y, w, GuiBook.PAGE_HEIGHT, (Collection)traitLineData));
        }
    }
}
