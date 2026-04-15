// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import java.net.URI;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import org.apache.commons.lang3.StringUtils;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.DataFlavor;
import java.awt.Toolkit;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.lib.Vec3D;
import java.text.DecimalFormat;

public class Utils
{
    public static final String SELECT = "§";
    private static DecimalFormat energyValue;
    
    public static String formatNumber(final double value) {
        if (value < 1000.0) {
            return String.valueOf(value);
        }
        if (value < 1000000.0) {
            return String.valueOf(Math.round(value) / 1000.0) + "K";
        }
        if (value < 1.0E9) {
            return String.valueOf(Math.round(value / 1000.0) / 1000.0) + "M";
        }
        if (value < 1.0E12) {
            return String.valueOf(Math.round(value / 1000000.0) / 1000.0) + "B";
        }
        return String.valueOf(Math.round(value / 1.0E9) / 1000.0) + "T";
    }
    
    public static String formatNumber(final long value) {
        if (value < 1000L) {
            return String.valueOf(value);
        }
        if (value < 1000000L) {
            return String.valueOf(Math.round((float)value) / 1000.0) + "K";
        }
        if (value < 1000000000L) {
            return String.valueOf(Math.round((float)(value / 1000L)) / 1000.0) + "M";
        }
        if (value < 1000000000000L) {
            return String.valueOf(Math.round((float)(value / 1000000L)) / 1000.0) + "G";
        }
        if (value < 1000000000000000L) {
            return String.valueOf(Math.round((float)(value / 1000000000L)) / 1000.0) + "T";
        }
        if (value < 1000000000000000000L) {
            return String.valueOf(Math.round((float)(value / 1000000000000L)) / 1000.0) + "P";
        }
        if (value <= Long.MAX_VALUE) {
            return String.valueOf(Math.round((float)(value / 1000000000000000L)) / 1000.0) + "E";
        }
        return "Something is very broken!!!!";
    }
    
    public static String addCommas(final int value) {
        return Utils.energyValue.format(value);
    }
    
    public static String addCommas(final long value) {
        return Utils.energyValue.format(value);
    }
    
    public static double getDistanceAtoB(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final double dx = x1 - x2;
        final double dy = y1 - y2;
        final double dz = z1 - z2;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
    
    public static double getDistanceAtoB(final Vec3D pos1, final Vec3D pos2) {
        return getDistanceAtoB(pos1.x, pos1.y, pos1.z, pos2.x, pos2.y, pos2.z);
    }
    
    public static boolean inRangeSphere(final BlockPos posA, final BlockPos posB, final int range) {
        return Math.abs(posA.func_177958_n() - posB.func_177958_n()) <= range && Math.abs(posA.func_177956_o() - posB.func_177956_o()) <= range && Math.abs(posA.func_177952_p() - posB.func_177952_p()) <= range && getDistanceSq(posA.func_177958_n(), posA.func_177956_o(), posA.func_177952_p(), posB.func_177958_n(), posB.func_177956_o(), posB.func_177952_p()) <= range * range;
    }
    
    public static double getDistanceAtoB(final double x1, final double z1, final double x2, final double z2) {
        final double dx = x1 - x2;
        final double dz = z1 - z2;
        return Math.sqrt(dx * dx + dz * dz);
    }
    
    public static double getDistanceSq(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final double dx = x1 - x2;
        final double dy = y1 - y2;
        final double dz = z1 - z2;
        return dx * dx + dy * dy + dz * dz;
    }
    
    public static double getDistanceSq(final double x1, final double z1, final double x2, final double z2) {
        final double dx = x1 - x2;
        final double dz = z1 - z2;
        return dx * dx + dz * dz;
    }
    
    public static boolean isConnectedToDedicatedServer() {
        return FMLCommonHandler.instance().getMinecraftServerInstance() == null;
    }
    
    public static int determineOrientation(final int x, final int y, final int z, final EntityLivingBase entity) {
        if (MathHelper.func_76135_e((float)entity.field_70165_t - x) < 2.0f && MathHelper.func_76135_e((float)entity.field_70161_v - z) < 2.0f) {
            final double d0 = entity.field_70163_u + 1.82 - entity.func_70033_W();
            if (d0 - y > 2.0) {
                return 0;
            }
            if (y - d0 > 0.0) {
                return 1;
            }
        }
        final int l = MathHelper.func_76128_c(entity.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        return (l == 0) ? 3 : ((l == 1) ? 4 : ((l == 2) ? 2 : ((l == 3) ? 5 : 0)));
    }
    
    public static double round(final double number, final double multiplier) {
        return Math.round(number * multiplier) / multiplier;
    }
    
    public static int getNearestMultiple(final int number, final int multiple) {
        int result = number;
        if (number < 0) {
            result *= -1;
        }
        if (result % multiple == 0) {
            return number;
        }
        if (result % multiple < multiple / 2) {
            result -= result % multiple;
        }
        else {
            result += multiple - result % multiple;
        }
        if (number < 0) {
            result *= -1;
        }
        return result;
    }
    
    public static int toInt(final double d) {
        return (int)d;
    }
    
    public static int parseInt(final String s) {
        return parseInt(s, true);
    }
    
    public static int parseInt(final String s, final boolean catchException) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        try {
            return Integer.parseInt(s);
        }
        catch (final Exception e) {
            if (catchException) {
                return 0;
            }
            throw e;
        }
    }
    
    public static double parseDouble(final String s, final boolean catchException) {
        if (s == null || s.length() == 0) {
            return 0.0;
        }
        try {
            return Double.parseDouble(s);
        }
        catch (final Exception e) {
            if (catchException) {
                return 0.0;
            }
            throw e;
        }
    }
    
    public static double parseDouble(final String s) {
        return parseDouble(s, true);
    }
    
    public static int parseHex(final String s) {
        return parseHex(s, true);
    }
    
    public static int parseHex(final String s, final boolean catchException) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        if (catchException) {
            try {
                return (int)Long.parseLong(s, 16);
            }
            catch (final Exception e) {
                return 0;
            }
        }
        return (int)Long.parseLong(s, 16);
    }
    
    public static double map(final double valueIn, final double inMin, final double inMax, final double outMin, final double outMax) {
        return (valueIn - inMin) * (outMax - outMin) / (inMax - inMin) + outMin;
    }
    
    public static boolean validInteger(final String value) {
        try {
            Long.parseLong(value);
        }
        catch (final NumberFormatException e) {
            return false;
        }
        return true;
    }
    
    public static boolean validDouble(final String value) {
        try {
            Double.parseDouble(value);
        }
        catch (final NumberFormatException e) {
            return false;
        }
        return true;
    }
    
    @Nullable
    public static EntityPlayer getClosestPlayer(final World world, final double posX, final double posY, final double posZ, final double distance) {
        return getClosestPlayer(world, posX, posY, posZ, distance, true);
    }
    
    @Nullable
    public static EntityPlayer getClosestPlayer(final World world, final double posX, final double posY, final double posZ, final double distance, final boolean includeCreative) {
        return getClosestPlayer(world, posX, posY, posZ, distance, includeCreative, false);
    }
    
    @Nullable
    public static EntityPlayer getClosestPlayer(final World world, final double posX, final double posY, final double posZ, final double distance, final boolean includeCreative, final boolean includeSpectators) {
        double d0 = -1.0;
        EntityPlayer closestPlayer = null;
        for (int i = 0; i < world.field_73010_i.size(); ++i) {
            final EntityPlayer player = world.field_73010_i.get(i);
            if ((!player.func_184812_l_() || includeCreative) && (!player.func_175149_v() || includeSpectators)) {
                final double d2 = player.func_70092_e(posX, posY, posZ);
                if ((distance < 0.0 || d2 < distance * distance) && (d0 == -1.0 || d2 < d0)) {
                    d0 = d2;
                    closestPlayer = player;
                }
            }
        }
        return closestPlayer;
    }
    
    public static boolean checkClassInstanceOf(final Class clazz, final Class instanceOfThis) {
        if (clazz == null || instanceOfThis == null) {
            return clazz == null && instanceOfThis == null;
        }
        return instanceOfThis.isAssignableFrom(clazz);
    }
    
    public static String trimString(final String input, final int length, final String trimExtension) {
        if (input.length() <= length) {
            return input;
        }
        return input.substring(0, length) + trimExtension;
    }
    
    public static String getClipboardString() {
        try {
            final Transferable transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
            if (transferable != null && transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String)transferable.getTransferData(DataFlavor.stringFlavor);
            }
        }
        catch (final Exception ex) {}
        return "";
    }
    
    public static void setClipboardString(final String copyText) {
        if (!StringUtils.isEmpty((CharSequence)copyText)) {
            try {
                final StringSelection stringselection = new StringSelection(copyText);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection, null);
            }
            catch (final Exception ex) {}
        }
    }
    
    public static void openWebLink(final URI url) {
        try {
            final Class<?> oclass = Class.forName("java.awt.Desktop");
            final Object object = oclass.getMethod("getDesktop", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            oclass.getMethod("browse", URI.class).invoke(object, url);
        }
        catch (final Throwable throwable1) {
            final Throwable throwable2 = throwable1.getCause();
            LogHelperBC.error("Couldn't open link: {}", (throwable2 == null) ? "<UNKNOWN>" : throwable2.getMessage());
        }
    }
    
    public static int parseColourRGB(String value) {
        if (value.startsWith("0x") || value.startsWith("#")) {
            value = value.replace("0x", "").replace("#", "");
            return parseHex(value, false);
        }
        if (!value.contains(",")) {
            throw new NumberFormatException("Number must be a hex using the format 0xRRGGBB or #RRGGBB");
        }
        final String[] vals = value.split(",");
        if (vals.length != 3) {
            throw new NumberFormatException("Number must be a hex using the format 0xRRGGBB or #RRGGBB");
        }
        final int r = vals[0].contains(".") ? ((int)(Double.parseDouble(vals[0]) * 255.0)) : Integer.parseInt(vals[0]);
        final int g = vals[1].contains(".") ? ((int)(Double.parseDouble(vals[1]) * 255.0)) : Integer.parseInt(vals[1]);
        final int b = vals[2].contains(".") ? ((int)(Double.parseDouble(vals[2]) * 255.0)) : Integer.parseInt(vals[2]);
        return r << 16 | g << 8 | b;
    }
    
    public static int parseColourARGB(String value) {
        if (value.startsWith("0x") || value.startsWith("#")) {
            value = value.replace("0x", "").replace("#", "");
            return parseHex(value, false);
        }
        if (!value.contains(",")) {
            throw new NumberFormatException("Number must be a hex using the format 0xRRGGBB or #RRGGBB");
        }
        final String[] vals = value.split(",");
        if (vals.length < 3 || vals.length > 4) {
            throw new NumberFormatException("Number must be a hex using the format 0xAARRGGBB or #AARRGGBB");
        }
        final int r = vals[0].contains(".") ? ((int)(Double.parseDouble(vals[0]) * 255.0)) : Integer.parseInt(vals[0]);
        final int g = vals[1].contains(".") ? ((int)(Double.parseDouble(vals[1]) * 255.0)) : Integer.parseInt(vals[1]);
        final int b = vals[2].contains(".") ? ((int)(Double.parseDouble(vals[2]) * 255.0)) : Integer.parseInt(vals[2]);
        final int a = (vals.length == 4) ? (vals[3].contains(".") ? ((int)(Double.parseDouble(vals[3]) * 255.0)) : Integer.parseInt(vals[3])) : 255;
        return a << 24 | r << 16 | g << 8 | b;
    }
    
    static {
        Utils.energyValue = new DecimalFormat("###,###,###,###,###");
    }
}
