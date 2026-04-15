// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.registry;

import com.google.common.collect.Multimap;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.altar.AltarTier;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import WayofTime.bloodmagic.orb.BloodOrb;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.google.common.collect.ArrayListMultimap;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

@Deprecated
public class OrbRegistry
{
    @GameRegistry.ObjectHolder("bloodmagic:blood_orb")
    private static final Item ORB_ITEM;
    public static ArrayListMultimap<Integer, ItemStack> tierMap;
    private static List<BloodOrb> orbs;
    
    public static List<ItemStack> getOrbsForTier(final int tier) {
        if (getTierMap().containsKey((Object)tier)) {
            return getTierMap().get((Object)tier);
        }
        return Collections.emptyList();
    }
    
    public static List<ItemStack> getOrbsUpToTier(final int tier) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        for (int i = 1; i <= tier; ++i) {
            ret.addAll(getOrbsForTier(i));
        }
        return ret;
    }
    
    public static List<ItemStack> getOrbsDownToTier(final int tier) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        for (int i = AltarTier.MAXTIERS; i >= tier; --i) {
            ret.addAll(getOrbsForTier(i));
        }
        return ret;
    }
    
    public static ItemStack getOrbStack(final BloodOrb orb) {
        final ItemStack ret = new ItemStack(OrbRegistry.ORB_ITEM);
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("orb", orb.getRegistryName().toString());
        ret.func_77982_d(tag);
        return ret;
    }
    
    public static ArrayListMultimap<Integer, ItemStack> getTierMap() {
        return (ArrayListMultimap<Integer, ItemStack>)ArrayListMultimap.create((Multimap)OrbRegistry.tierMap);
    }
    
    static {
        ORB_ITEM = null;
        OrbRegistry.tierMap = (ArrayListMultimap<Integer, ItemStack>)ArrayListMultimap.create();
        OrbRegistry.orbs = new ArrayList<BloodOrb>();
    }
}
