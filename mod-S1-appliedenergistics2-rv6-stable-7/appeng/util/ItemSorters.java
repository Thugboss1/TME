// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import appeng.util.item.AEItemStack;
import appeng.integration.Integrations;
import appeng.integration.abstraction.IInvTweaks;
import appeng.api.storage.data.IAEItemStack;
import java.util.Comparator;
import appeng.api.config.SortDir;

public class ItemSorters
{
    private static SortDir Direction;
    public static final Comparator<IAEItemStack> CONFIG_BASED_SORT_BY_NAME;
    public static final Comparator<IAEItemStack> CONFIG_BASED_SORT_BY_MOD;
    public static final Comparator<IAEItemStack> CONFIG_BASED_SORT_BY_SIZE;
    private static IInvTweaks api;
    public static final Comparator<IAEItemStack> CONFIG_BASED_SORT_BY_INV_TWEAKS;
    
    public static void init() {
        if (ItemSorters.api != null) {
            return;
        }
        if (Integrations.invTweaks().isEnabled()) {
            ItemSorters.api = Integrations.invTweaks();
        }
        else {
            ItemSorters.api = null;
        }
    }
    
    private static SortDir getDirection() {
        return ItemSorters.Direction;
    }
    
    public static void setDirection(final SortDir direction) {
        ItemSorters.Direction = direction;
    }
    
    private static int applyDirection(final int cmp) {
        if (getDirection() == SortDir.ASCENDING) {
            return cmp;
        }
        return -cmp;
    }
    
    static {
        ItemSorters.Direction = SortDir.ASCENDING;
        CONFIG_BASED_SORT_BY_NAME = ((o1, o2) -> {
            final int cmp = Platform.getItemDisplayName(o1).compareToIgnoreCase(Platform.getItemDisplayName(o2));
            return applyDirection(cmp);
        });
        CONFIG_BASED_SORT_BY_MOD = ((o1, o2) -> {
            final AEItemStack op1 = (AEItemStack)o1;
            final AEItemStack op2 = (AEItemStack)o2;
            int cmp2 = op1.getModID().compareToIgnoreCase(op2.getModID());
            if (cmp2 == 0) {
                cmp2 = Platform.getItemDisplayName(o1).compareToIgnoreCase(Platform.getItemDisplayName(o2));
            }
            return applyDirection(cmp2);
        });
        CONFIG_BASED_SORT_BY_SIZE = ((o1, o2) -> {
            final int cmp3 = Long.compare(o2.getStackSize(), o1.getStackSize());
            return applyDirection(cmp3);
        });
        CONFIG_BASED_SORT_BY_INV_TWEAKS = ((o1, o2) -> {
            if (ItemSorters.api == null) {
                return ItemSorters.CONFIG_BASED_SORT_BY_NAME.compare(o1, o2);
            }
            else {
                final int cmp4 = ItemSorters.api.compareItems(o1.createItemStack(), o2.createItemStack());
                return applyDirection(cmp4);
            }
        });
    }
}
