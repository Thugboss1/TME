// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.util;

import java.util.Iterator;
import com.google.common.collect.Lists;
import amerifrance.guideapi.api.GuideAPI;
import net.minecraftforge.fml.common.discovery.asm.ModAnnotation;
import amerifrance.guideapi.api.GuideBook;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import amerifrance.guideapi.api.IGuideBook;
import amerifrance.guideapi.api.impl.Book;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;

public class AnnotationHandler
{
    public static final List<Pair<Book, IGuideBook>> BOOK_CLASSES;
    
    public static void gatherBooks(final ASMDataTable dataTable) {
        for (final EventPriority priority : EventPriority.values()) {
            for (final ASMDataTable.ASMData data : dataTable.getAll(GuideBook.class.getCanonicalName())) {
                try {
                    final Class<?> genericClass = Class.forName(data.getClassName());
                    if (!IGuideBook.class.isAssignableFrom(genericClass)) {
                        continue;
                    }
                    final IGuideBook guideBook = (IGuideBook)genericClass.newInstance();
                    final ModAnnotation.EnumHolder holder = data.getAnnotationInfo().get("priority");
                    final EventPriority bookPriority = (holder == null) ? EventPriority.NORMAL : EventPriority.valueOf(holder.getValue());
                    if (priority != bookPriority) {
                        continue;
                    }
                    final Book book = guideBook.buildBook();
                    if (book == null) {
                        continue;
                    }
                    APISetter.registerBook(book);
                    AnnotationHandler.BOOK_CLASSES.add((Pair<Book, IGuideBook>)Pair.of((Object)book, (Object)guideBook));
                }
                catch (final Exception e) {
                    LogHelper.error("Error registering book for class " + data.getClassName());
                    e.printStackTrace();
                }
            }
        }
        APISetter.setIndexedBooks(Lists.newArrayList((Iterable)GuideAPI.getBooks().values()));
    }
    
    static {
        BOOK_CLASSES = Lists.newArrayList();
    }
}
