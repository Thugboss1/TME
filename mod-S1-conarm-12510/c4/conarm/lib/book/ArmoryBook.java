// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.book;

import c4.conarm.lib.book.sectiontransformers.ArmorAccessorySectionTransformer;
import c4.conarm.lib.book.sectiontransformers.ArmorModifierSectionTransformer;
import slimeknights.mantle.client.book.BookTransformer;
import c4.conarm.lib.book.sectiontransformers.ArmorMaterialSectionTransformer;
import slimeknights.mantle.client.book.repository.FileRepository;
import c4.conarm.lib.utils.ConstructUtils;
import c4.conarm.lib.book.content.ContentArmor;
import c4.conarm.lib.book.content.ContentArmorModifierPolished;
import c4.conarm.lib.book.content.ContentArmorModifier;
import slimeknights.mantle.client.book.BookLoader;
import c4.conarm.lib.book.content.ContentArmorMaterial;
import slimeknights.mantle.client.book.repository.BookRepository;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.mantle.client.book.data.BookData;

@SideOnly(Side.CLIENT)
public class ArmoryBook extends BookData
{
    public static final BookData INSTANCE;
    
    public ArmoryBook() {
        super(new BookRepository[0]);
    }
    
    public static void init() {
        BookLoader.registerPageType("armormaterial", (Class)ContentArmorMaterial.class);
        BookLoader.registerPageType("armormodifier", (Class)ContentArmorModifier.class);
        BookLoader.registerPageType("armormodifier_polished", (Class)ContentArmorModifierPolished.class);
        BookLoader.registerPageType("armor", (Class)ContentArmor.class);
        ArmoryBook.INSTANCE.addRepository((BookRepository)new FileRepository(ConstructUtils.getResource("book").toString()));
        ArmoryBook.INSTANCE.addTransformer((BookTransformer)new ArmorMaterialSectionTransformer());
        ArmoryBook.INSTANCE.addTransformer((BookTransformer)new ArmorModifierSectionTransformer());
        ArmoryBook.INSTANCE.addTransformer((BookTransformer)new ArmorAccessorySectionTransformer());
        ArmoryBook.INSTANCE.addTransformer(BookTransformer.IndexTranformer());
    }
    
    static {
        INSTANCE = BookLoader.registerBook("conarm", false, false, new BookRepository[0]);
    }
}
