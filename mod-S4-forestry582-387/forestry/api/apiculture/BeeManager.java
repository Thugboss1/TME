// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import java.util.HashMap;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.List;

public class BeeManager
{
    public static List<IBeeGenome> commonVillageBees;
    public static List<IBeeGenome> uncommonVillageBees;
    public static final Map<ItemStack, Integer> inducers;
    @Nullable
    public static IBeeRoot beeRoot;
    @Nullable
    public static IBeeFactory beeFactory;
    @Nullable
    public static IBeeMutationFactory beeMutationFactory;
    @Nullable
    public static IJubilanceFactory jubilanceFactory;
    @Nullable
    public static IArmorApiaristHelper armorApiaristHelper;
    
    static {
        inducers = new HashMap<ItemStack, Integer>();
    }
}
