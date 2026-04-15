// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.format;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import io.github.phantamanta44.libnine.util.math.MathUtils;

public class FormatUtils
{
    private static final String[] SI_PREFIXES;
    private static final String[] SI_PREFIXES_FP;
    
    public static String formatSI(final int num, final String unit) {
        if (num == 0) {
            return "0 " + unit;
        }
        final int magnitude = (int)Math.floor(Math.log10(Math.abs(num)) / 3.0);
        if (magnitude == 0) {
            return num + " " + unit;
        }
        return String.format("%.2f %s%s", num / Math.pow(10.0, magnitude * 3), FormatUtils.SI_PREFIXES[magnitude], unit);
    }
    
    public static String formatSI(final long num, final String unit) {
        if (num == 0L) {
            return "0 " + unit;
        }
        final int magnitude = (int)Math.floor(Math.log10((double)Math.abs(num)) / 3.0);
        if (magnitude == 0) {
            return num + " " + unit;
        }
        return String.format("%.2f %s%s", num / Math.pow(10.0, magnitude * 3), FormatUtils.SI_PREFIXES[magnitude], unit);
    }
    
    public static String formatSI(final double num, final String unit) {
        if (MathUtils.fpEquals(num, 0.0)) {
            return "0 " + unit;
        }
        final double val = num * 1.0E9;
        final int magnitude = Math.max((int)Math.floor(Math.log10(Math.abs(val)) / 3.0), 0);
        return String.format("%.2f %s%s", val / Math.pow(10.0, magnitude * 3), FormatUtils.SI_PREFIXES_FP[magnitude], unit);
    }
    
    public static String formatPercentage(final float percent) {
        return String.format("%.1f%%", percent * 100.0f);
    }
    
    public static String formatPercentage(final double percent) {
        return String.format("%.1f%%", percent * 100.0);
    }
    
    public static String formatClassName(final Class<?> clazz) {
        return clazz.getName().substring(clazz.getName().lastIndexOf(".") + 1).replace('$', '_');
    }
    
    public static String toTitleCase(final String a) {
        return a.substring(0, 1).toUpperCase() + a.substring(1);
    }
    
    public static String formatNbt(final NBTBase tag) {
        final TabulatedStringBuffer buf = new TabulatedStringBuffer();
        formatNbt(buf, tag);
        return buf.toString();
    }
    
    public static void formatNbt(final TabulatedStringBuffer buf, final NBTBase tag) {
        switch (tag.func_74732_a()) {
            case 1: {
                buf.append(String.format("%2xb", ((NBTTagByte)tag).func_150290_f()));
                break;
            }
            case 2: {
                buf.append(((NBTTagShort)tag).func_150289_e() + "s");
                break;
            }
            case 3: {
                buf.append(((NBTTagInt)tag).func_150287_d() + "i");
                break;
            }
            case 4: {
                buf.append(((NBTTagLong)tag).func_150291_c() + "j");
                break;
            }
            case 5: {
                buf.append(String.format("%.4ff", ((NBTTagFloat)tag).func_150288_h()));
                break;
            }
            case 6: {
                buf.append(String.format("%.4fd", ((NBTTagDouble)tag).func_150286_g()));
                break;
            }
            case 7: {
                buf.append("[");
                for (final byte n : ((NBTTagByteArray)tag).func_150292_c()) {
                    buf.append(String.format("%2xb", n));
                }
                buf.append("]");
                break;
            }
            case 11: {
                buf.append("[");
                for (final int n2 : ((NBTTagIntArray)tag).func_150302_c()) {
                    buf.append(n2 + "i");
                }
                buf.append("]");
                break;
            }
            case 12: {
                buf.append(tag.toString());
                break;
            }
            case 8: {
                buf.append(((NBTTagString)tag).func_150285_a_());
                break;
            }
            case 9: {
                buf.append("[").indent();
                ((NBTTagList)tag).forEach(subTag -> {
                    buf.newLine();
                    formatNbt(buf, subTag);
                    return;
                });
                buf.outdent().appendLine("]");
                break;
            }
            case 10: {
                buf.append("{").indent();
                final NBTTagCompound compound = (NBTTagCompound)tag;
                compound.func_150296_c().forEach(key -> {
                    buf.appendLine(key).append(": ");
                    formatNbt(buf, compound.func_74781_a(key));
                    return;
                });
                buf.outdent().appendLine("}");
                break;
            }
        }
    }
    
    static {
        SI_PREFIXES = new String[] { null, "k", "M", "G", "T", "P", "E" };
        SI_PREFIXES_FP = new String[] { "n", "\u03bc", "m", "", "k", "M", "G", "T", "P", "E" };
    }
}
