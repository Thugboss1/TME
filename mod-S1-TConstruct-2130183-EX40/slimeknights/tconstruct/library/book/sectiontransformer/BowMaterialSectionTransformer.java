// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.sectiontransformer;

import slimeknights.mantle.client.gui.book.element.SizedBookElement;
import java.util.Iterator;
import java.util.ListIterator;
import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.mantle.client.book.data.element.ImageData;
import slimeknights.mantle.client.gui.book.element.ElementItem;
import java.util.function.Function;
import slimeknights.tconstruct.library.book.content.ContentSingleStatMultMaterial;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.book.content.ContentPageIconList;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.mantle.client.book.data.PageData;
import net.minecraftforge.fml.common.LoaderState;
import net.minecraftforge.fml.common.Loader;
import slimeknights.mantle.client.book.data.content.PageContent;
import slimeknights.tconstruct.library.book.content.ContentListing;
import slimeknights.mantle.client.book.data.SectionData;
import slimeknights.mantle.client.book.data.BookData;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class BowMaterialSectionTransformer extends SectionTransformer
{
    private static final List<String> MATERIAL_TYPES_ON_DISPLAY;
    
    public BowMaterialSectionTransformer() {
        super("bowmaterials");
    }
    
    @Override
    public void transform(final BookData book, final SectionData data) {
        final ContentListing listing = new ContentListing();
        listing.title = book.translate(this.sectionName);
        this.addPage(data, this.sectionName, "", listing);
        if (!Loader.instance().hasReachedState(LoaderState.POSTINITIALIZATION)) {
            return;
        }
        BowMaterialSectionTransformer.MATERIAL_TYPES_ON_DISPLAY.forEach(type -> {
            final int pageIndex = data.pages.size();
            this.generateContent(type, data);
            if (pageIndex < data.pages.size()) {
                listing.addEntry(this.getStatName(type), data.pages.get(pageIndex));
            }
        });
    }
    
    protected String getStatName(final String type) {
        return Material.UNKNOWN.getStats(type).getLocalizedName();
    }
    
    protected List<ContentPageIconList> generateContent(final String materialType, final SectionData data) {
        Material material = null;
        final List<Material> materialList = TinkerRegistry.getAllMaterials().stream().filter(m -> !m.isHidden()).filter(Material::hasItems).filter(material -> material.hasStats(materialType)).collect((Collector<? super Material, ?, List<Material>>)Collectors.toList());
        if (materialList.size() == 0) {
            return (List<ContentPageIconList>)ImmutableList.of();
        }
        final List<ContentPageIconList> contentPages = ContentPageIconList.getPagesNeededForItemCount(materialList.size(), data, this.getStatName(materialType));
        final ListIterator<ContentPageIconList> iter = contentPages.listIterator();
        ContentPageIconList currentOverview = iter.next();
        contentPages.forEach(p -> p.maxScale = 1.0f);
        for (final List<Material> materials : Lists.partition((List)materialList, 3)) {
            final ContentSingleStatMultMaterial content = new ContentSingleStatMultMaterial(materials, materialType);
            final String id = materialType + "_" + materials.stream().map((Function<? super Object, ?>)Material::getIdentifier).collect((Collector<? super Object, ?, String>)Collectors.joining("_"));
            final PageData page = this.addPage(data, id, "single_stat_material", content);
            final Iterator<Material> iterator2 = materials.iterator();
            while (iterator2.hasNext()) {
                material = iterator2.next();
                SizedBookElement icon;
                if (material.getRepresentativeItem() != null) {
                    icon = (SizedBookElement)new ElementItem(0, 0, 1.0f, material.getRepresentativeItem());
                }
                else {
                    icon = (SizedBookElement)new ElementImage(ImageData.MISSING);
                }
                if (!currentOverview.addLink(icon, material.getLocalizedNameColored(), page)) {
                    currentOverview = iter.next();
                }
            }
        }
        return contentPages;
    }
    
    static {
        MATERIAL_TYPES_ON_DISPLAY = (List)ImmutableList.of((Object)"bow", (Object)"bowstring", (Object)"shaft", (Object)"fletching");
    }
}
