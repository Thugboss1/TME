// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.jei;

import net.minecraftforge.fml.common.Loader;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;

public enum EnumItemBrowser
{
    NEI {
        @Override
        public boolean isValid() {
            return true;
        }
    }, 
    JEI {
        @Override
        public boolean isValid() {
            return Loader.isModLoaded("jei");
        }
    };
    
    public abstract boolean isValid();
    
    public static LinkedList<EnumItemBrowser> getValidBrowsers() {
        final LinkedList<EnumItemBrowser> validBrowsers = new LinkedList<EnumItemBrowser>();
        for (final EnumItemBrowser browser : values()) {
            if (browser.isValid()) {
                validBrowsers.add(browser);
            }
        }
        return validBrowsers;
    }
    
    public static ArrayList<EnumItemBrowser> toArray() {
        return Lists.newArrayList((Object[])values());
    }
    
    public static EnumItemBrowser getNext(final EnumItemBrowser current) {
        final LinkedList<EnumItemBrowser> validBrowsers = getValidBrowsers();
        EnumItemBrowser nextBrowser = validBrowsers.getFirst();
        final int index = validBrowsers.indexOf(current);
        if (index != -1) {
            try {
                nextBrowser = validBrowsers.get(index + 1);
            }
            catch (final IndexOutOfBoundsException e) {
                nextBrowser = validBrowsers.getFirst();
            }
        }
        return nextBrowser;
    }
}
