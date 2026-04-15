// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book;

import slimeknights.tconstruct.library.book.sectiontransformer.BowMaterialSectionTransformer;
import slimeknights.tconstruct.library.book.sectiontransformer.ModifierSectionTransformer;
import slimeknights.tconstruct.library.book.sectiontransformer.MaterialSectionTransformer;
import slimeknights.mantle.client.book.BookTransformer;
import slimeknights.tconstruct.library.book.sectiontransformer.ToolSectionTransformer;
import slimeknights.mantle.client.book.repository.ModuleFileRepository;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.TConstruct;
import slimeknights.tconstruct.library.book.content.ContentImageText2;
import slimeknights.tconstruct.library.book.content.ContentSingleStatMultMaterial;
import slimeknights.tconstruct.library.book.content.ContentTool;
import slimeknights.tconstruct.library.book.content.ContentModifierFortify;
import slimeknights.tconstruct.library.book.content.ContentModifier;
import slimeknights.mantle.client.book.BookLoader;
import slimeknights.tconstruct.library.book.content.ContentMaterial;
import slimeknights.mantle.client.book.repository.BookRepository;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.mantle.client.book.data.BookData;

@SideOnly(Side.CLIENT)
public class TinkerBook extends BookData
{
    public static final BookData INSTANCE;
    
    public TinkerBook() {
        super(new BookRepository[0]);
    }
    
    public static void init() {
        BookLoader.registerPageType("toolmaterial", (Class)ContentMaterial.class);
        BookLoader.registerPageType("modifier", (Class)ContentModifier.class);
        BookLoader.registerPageType("modifier_fortify", (Class)ContentModifierFortify.class);
        BookLoader.registerPageType("tool", (Class)ContentTool.class);
        BookLoader.registerPageType("single_stat_material", (Class)ContentSingleStatMultMaterial.class);
        BookLoader.registerPageType("imageText2", (Class)ContentImageText2.class);
        TinkerBook.INSTANCE.addRepository((BookRepository)new ModuleFileRepository(TConstruct.pulseManager, Util.resource("book")));
        TinkerBook.INSTANCE.addTransformer((BookTransformer)new ToolSectionTransformer());
        TinkerBook.INSTANCE.addTransformer((BookTransformer)new MaterialSectionTransformer());
        TinkerBook.INSTANCE.addTransformer((BookTransformer)new ModifierSectionTransformer());
        TinkerBook.INSTANCE.addTransformer((BookTransformer)new BowMaterialSectionTransformer());
        TinkerBook.INSTANCE.addTransformer(BookTransformer.IndexTranformer());
    }
    
    static {
        INSTANCE = BookLoader.registerBook(Util.RESOURCE, false, false, new BookRepository[0]);
    }
}
