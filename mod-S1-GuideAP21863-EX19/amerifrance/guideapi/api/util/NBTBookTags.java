// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.util;

public class NBTBookTags
{
    public static String BOOK_TAG;
    public static String CATEGORY_TAG;
    public static String CATEGORY_PAGE_TAG;
    public static String ENTRY_TAG;
    public static String ENTRY_PAGE_TAG;
    public static String PAGE_TAG;
    public static String KEY_TAG;
    
    static {
        NBTBookTags.BOOK_TAG = "G-API_Book";
        NBTBookTags.CATEGORY_TAG = "G-API_Category";
        NBTBookTags.CATEGORY_PAGE_TAG = NBTBookTags.CATEGORY_TAG + "_Page";
        NBTBookTags.ENTRY_TAG = "G-API_Entry";
        NBTBookTags.ENTRY_PAGE_TAG = NBTBookTags.ENTRY_TAG + "_Page";
        NBTBookTags.PAGE_TAG = "G-API_Page";
        NBTBookTags.KEY_TAG = "G-API_Key";
    }
}
