// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import java.util.Iterator;
import java.util.Set;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTBase;

public class NBTJsonSerializer
{
    public static String serializeNBT(final NBTBase nbtBase) {
        final StringBuilder sb = new StringBuilder();
        switch (nbtBase.func_74732_a()) {
            case 1: {
                sb.append(NBTTagString.func_193588_a(nbtBase.toString()));
                break;
            }
            case 2: {
                sb.append(NBTTagString.func_193588_a(nbtBase.toString()));
                break;
            }
            case 3: {
                sb.append(NBTTagString.func_193588_a(nbtBase.toString()));
                break;
            }
            case 4: {
                sb.append(NBTTagString.func_193588_a(nbtBase.toString()));
                break;
            }
            case 5: {
                sb.append(NBTTagString.func_193588_a(nbtBase.toString()));
                break;
            }
            case 6: {
                sb.append(NBTTagString.func_193588_a(nbtBase.toString()));
                break;
            }
            case 8: {
                sb.append(nbtBase.toString());
                break;
            }
            case 9: {
                final StringBuilder stringbuilder = new StringBuilder("[");
                final NBTTagList listTag = (NBTTagList)nbtBase;
                for (int i = 0; i < listTag.func_74745_c(); ++i) {
                    if (i != 0) {
                        stringbuilder.append(',');
                    }
                    stringbuilder.append(serializeNBT(listTag.func_179238_g(i)));
                }
                sb.append((CharSequence)stringbuilder.append(']'));
                break;
            }
            case 10: {
                final StringBuilder stringbuilder = new StringBuilder("{");
                final NBTTagCompound cmpTag = (NBTTagCompound)nbtBase;
                final Set<String> collection = cmpTag.func_150296_c();
                for (final String s : collection) {
                    if (stringbuilder.length() != 1) {
                        stringbuilder.append(',');
                    }
                    stringbuilder.append(NBTTagString.func_193588_a(s)).append(':').append(serializeNBT(cmpTag.func_74781_a(s)));
                }
                sb.append((CharSequence)stringbuilder.append('}'));
                break;
            }
        }
        return sb.toString();
    }
}
