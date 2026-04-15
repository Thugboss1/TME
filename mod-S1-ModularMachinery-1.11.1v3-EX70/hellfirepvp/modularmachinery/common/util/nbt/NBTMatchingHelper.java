// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import java.util.List;
import com.google.common.collect.Lists;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagIntArray;
import java.util.Arrays;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;

public class NBTMatchingHelper
{
    public static boolean matchNBTCompound(@Nullable final NBTTagCompound matchNBT, @Nullable final NBTTagCompound itemStackNBTToCheck) {
        if (matchNBT == null) {
            return true;
        }
        if (itemStackNBTToCheck == null) {
            return matchNBT.func_150296_c().isEmpty();
        }
        return matchCompound(matchNBT, itemStackNBTToCheck);
    }
    
    private static boolean matchBase(final NBTBase matchBase, final NBTBase matchStack) {
        if (matchBase instanceof NBTComparableNumber) {
            return matchStack instanceof NBTPrimitive && ((NBTComparableNumber)matchBase).test((NBTPrimitive)matchStack);
        }
        if (matchBase instanceof NBTPatternString) {
            return matchStack instanceof NBTTagString && ((NBTPatternString)matchBase).testString(((NBTTagString)matchStack).func_150285_a_());
        }
        if (matchBase instanceof NBTTagCompound) {
            return matchStack instanceof NBTTagCompound && matchCompound((NBTTagCompound)matchBase, (NBTTagCompound)matchStack);
        }
        if (matchBase instanceof NBTTagList) {
            return matchStack instanceof NBTTagList && matchList((NBTTagList)matchBase, (NBTTagList)matchStack);
        }
        if (matchBase instanceof NBTTagByteArray) {
            return matchStack instanceof NBTTagByteArray && Arrays.equals(((NBTTagByteArray)matchBase).func_150292_c(), ((NBTTagByteArray)matchStack).func_150292_c());
        }
        if (matchBase instanceof NBTTagIntArray) {
            return matchStack instanceof NBTTagIntArray && Arrays.equals(((NBTTagIntArray)matchBase).func_150302_c(), ((NBTTagIntArray)matchStack).func_150302_c());
        }
        return matchBase.equals((Object)matchStack);
    }
    
    private static boolean matchCompound(final NBTTagCompound matchNBT, final NBTTagCompound itemStackNBTToCheck) {
        for (final String keyMatch : matchNBT.func_150296_c()) {
            if (!itemStackNBTToCheck.func_74764_b(keyMatch)) {
                return false;
            }
            final NBTBase baseOriginal = matchNBT.func_74781_a(keyMatch);
            final NBTBase baseStack = itemStackNBTToCheck.func_74781_a(keyMatch);
            if (!matchBase(baseOriginal, baseStack)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean matchList(final NBTTagList baseOriginal, final NBTTagList baseStack) {
        if (baseOriginal.func_74745_c() == 0) {
            return true;
        }
        if (baseStack.func_74745_c() == 0) {
            return false;
        }
        if (baseOriginal.func_150303_d() != baseStack.func_150303_d()) {
            return false;
        }
        final List<NBTBase> copyConsumeTags = Lists.newArrayList((Iterable)baseStack);
    Label_0041:
        for (final NBTBase entryBase : baseOriginal) {
            for (final NBTBase stackBase : copyConsumeTags) {
                if (matchBase(entryBase, stackBase)) {
                    copyConsumeTags.remove(stackBase);
                    continue Label_0041;
                }
            }
            return false;
        }
        return true;
    }
}
