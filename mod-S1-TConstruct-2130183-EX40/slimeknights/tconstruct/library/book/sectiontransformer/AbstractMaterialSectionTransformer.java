// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.sectiontransformer;

import slimeknights.mantle.client.gui.book.element.SizedBookElement;
import slimeknights.mantle.client.book.data.PageData;
import java.util.Iterator;
import java.util.ListIterator;
import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.mantle.client.book.data.element.ImageData;
import slimeknights.mantle.client.gui.book.element.ElementItem;
import slimeknights.tconstruct.library.book.content.ContentPageIconList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import slimeknights.tconstruct.library.TinkerRegistry;
import java.util.List;
import slimeknights.mantle.client.book.repository.BookRepository;
import slimeknights.mantle.client.book.data.SectionData;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.content.PageContent;
import slimeknights.tconstruct.library.materials.Material;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class AbstractMaterialSectionTransformer extends SectionTransformer
{
    public AbstractMaterialSectionTransformer(final String sectionName) {
        super(sectionName);
    }
    
    protected abstract boolean isValidMaterial(final Material p0);
    
    protected abstract PageContent getPageContent(final Material p0);
    
    @Override
    public void transform(final BookData book, final SectionData data) {
        data.source = BookRepository.DUMMY;
        data.parent = book;
        final List<Material> materialList = TinkerRegistry.getAllMaterials().stream().filter(m -> !m.isHidden()).filter(Material::hasItems).filter(this::isValidMaterial).collect((Collector<? super Material, ?, List<Material>>)Collectors.toList());
        if (materialList.isEmpty()) {
            return;
        }
        final List<ContentPageIconList> listPages = ContentPageIconList.getPagesNeededForItemCount(materialList.size(), data, book.translate(this.sectionName));
        final ListIterator<ContentPageIconList> iter = listPages.listIterator();
        ContentPageIconList overview = iter.next();
        for (final Material material : materialList) {
            final PageData page = this.addPage(data, material.getIdentifier(), "toolmaterial", this.getPageContent(material));
            SizedBookElement icon;
            if (material.getRepresentativeItem() != null) {
                icon = (SizedBookElement)new ElementItem(0, 0, 1.0f, material.getRepresentativeItem());
            }
            else {
                icon = (SizedBookElement)new ElementImage(ImageData.MISSING);
            }
            while (!overview.addLink(icon, material.getLocalizedNameColored(), page)) {
                overview = iter.next();
            }
        }
    }
}
