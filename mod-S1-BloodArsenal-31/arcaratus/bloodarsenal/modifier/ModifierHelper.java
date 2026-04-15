// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier;

import WayofTime.bloodmagic.util.helper.NBTHelper;
import arcaratus.bloodarsenal.item.ItemModifierTome;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.item.ItemStack;

public class ModifierHelper
{
    public static Pair<Modifier, ModifierTracker> getModifierAndTracker(final ItemStack itemStack) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemModifierTome) {
            return (Pair<Modifier, ModifierTracker>)Pair.of((Object)ModifierHandler.getModifierFromKey(getKey(itemStack)), (Object)ModifierHandler.getTrackerFromKey(getKey(itemStack), getLevel(itemStack)));
        }
        return (Pair<Modifier, ModifierTracker>)Pair.of((Object)Modifier.EMPTY_MODIFIER, (Object)null);
    }
    
    public static Pair<Modifier, ModifierTracker> getModifierAndTracker(final String modifierKey, final int level) {
        return (Pair<Modifier, ModifierTracker>)Pair.of((Object)ModifierHandler.getModifierFromKey(modifierKey), (Object)ModifierHandler.getTrackerFromKey(modifierKey, level));
    }
    
    public static String getKey(final ItemStack itemStack) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemModifierTome) {
            NBTHelper.checkNBT(itemStack);
            return itemStack.func_77978_p().func_74779_i("Key");
        }
        return "";
    }
    
    public static int getLevel(final ItemStack itemStack) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemModifierTome) {
            NBTHelper.checkNBT(itemStack);
            return itemStack.func_77978_p().func_74762_e("Level");
        }
        return 0;
    }
    
    public static boolean getReady(final ItemStack itemStack) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemModifierTome) {
            NBTHelper.checkNBT(itemStack);
            return itemStack.func_77978_p().func_74767_n("ReadyToUpgrade");
        }
        return false;
    }
    
    public static void setKey(final ItemStack itemStack, final String key) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemModifierTome) {
            NBTHelper.checkNBT(itemStack);
            itemStack.func_77978_p().func_74778_a("Key", key);
        }
    }
    
    public static void setLevel(final ItemStack itemStack, final int level) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemModifierTome) {
            NBTHelper.checkNBT(itemStack);
            itemStack.func_77978_p().func_74768_a("Level", level);
        }
    }
    
    public static void setReady(final ItemStack itemStack, final boolean ready) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemModifierTome) {
            NBTHelper.checkNBT(itemStack);
            itemStack.func_77978_p().func_74757_a("ReadyToUpgrade", ready);
        }
    }
}
