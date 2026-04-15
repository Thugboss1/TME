// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import java.util.ArrayList;
import mekanism.api.EnumColor;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.Mekanism;
import mekanism.common.config.MekanismConfig;
import java.util.List;
import net.minecraft.client.Minecraft;
import java.util.Calendar;

public final class HolidayManager
{
    private static Calendar calendar;
    private static Minecraft mc;
    private static List<Holiday> holidays;
    private static List<Holiday> holidaysNotified;
    
    public static void init() {
        if (MekanismConfig.current().client.holidays.val()) {
            HolidayManager.holidays.add(new Christmas());
            HolidayManager.holidays.add(new NewYear());
        }
        Mekanism.logger.info("Initialized HolidayManager.");
    }
    
    public static void check() {
        try {
            final YearlyDate date = getDate();
            for (final Holiday holiday : HolidayManager.holidays) {
                if (!HolidayManager.holidaysNotified.contains(holiday) && holiday.getDate().equals(date)) {
                    holiday.onEvent((EntityPlayer)HolidayManager.mc.field_71439_g);
                    HolidayManager.holidaysNotified.add(holiday);
                }
            }
        }
        catch (final Exception ex) {}
    }
    
    public static ResourceLocation filterSound(final ResourceLocation sound) {
        if (!MekanismConfig.current().client.holidays.val()) {
            return sound;
        }
        try {
            final YearlyDate date = getDate();
            for (final Holiday holiday : HolidayManager.holidays) {
                if (holiday.getDate().equals(date)) {
                    return holiday.filterSound(sound);
                }
            }
        }
        catch (final Exception ex) {}
        return sound;
    }
    
    private static YearlyDate getDate() {
        return new YearlyDate(HolidayManager.calendar.get(2) + 1, HolidayManager.calendar.get(5));
    }
    
    private static String getThemedLines(final EnumColor[] colors, final int amount) {
        final StringBuilder builder = new StringBuilder();
        for (int i = 0; i < amount; ++i) {
            builder.append(colors[i % colors.length]).append("-");
        }
        return builder.toString();
    }
    
    static {
        HolidayManager.calendar = Calendar.getInstance();
        HolidayManager.mc = Minecraft.func_71410_x();
        HolidayManager.holidays = new ArrayList<Holiday>();
        HolidayManager.holidaysNotified = new ArrayList<Holiday>();
    }
    
    public enum Month
    {
        JANUARY("January"), 
        FEBRUARY("February"), 
        MARCH("March"), 
        APRIL("April"), 
        MAY("May"), 
        JUNE("June"), 
        JULY("July"), 
        AUGUST("August"), 
        SEPTEMBER("September"), 
        OCTOBER("October"), 
        NOVEMBER("November"), 
        DECEMBER("December");
        
        private final String name;
        
        private Month(final String n) {
            this.name = n;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int month() {
            return this.ordinal() + 1;
        }
    }
    
    public abstract static class Holiday
    {
        public abstract YearlyDate getDate();
        
        public abstract void onEvent(final EntityPlayer p0);
        
        public ResourceLocation filterSound(final ResourceLocation sound) {
            return sound;
        }
    }
    
    private static class Christmas extends Holiday
    {
        private String[] nutcracker;
        
        private Christmas() {
            this.nutcracker = new String[] { "christmas.1", "christmas.2", "christmas.3", "christmas.4", "christmas.5" };
        }
        
        @Override
        public YearlyDate getDate() {
            return new YearlyDate(12, 25);
        }
        
        @Override
        public void onEvent(final EntityPlayer player) {
            final String themedLines = getThemedLines(new EnumColor[] { EnumColor.DARK_GREEN, EnumColor.DARK_RED }, 13);
            player.func_145747_a((ITextComponent)new TextComponentString(themedLines + EnumColor.DARK_BLUE + "[Mekanism]" + themedLines));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.RED + "Merry Christmas, " + EnumColor.DARK_BLUE + player.func_70005_c_() + EnumColor.RED + "!"));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.RED + "May you have plenty of Christmas cheer"));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.RED + "and have a relaxing holiday with your"));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.RED + "family :)"));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_GREY + "-aidancbrady"));
            player.func_145747_a((ITextComponent)new TextComponentString(themedLines + EnumColor.DARK_BLUE + "[=======]" + themedLines));
        }
        
        @Override
        public ResourceLocation filterSound(final ResourceLocation sound) {
            final String soundLocation = sound.toString();
            if (soundLocation.contains("machine.enrichment")) {
                return new ResourceLocation(soundLocation.replace("machine.enrichment", this.nutcracker[0]));
            }
            if (soundLocation.contains("machine.metalinfuser")) {
                return new ResourceLocation(soundLocation.replace("machine.metalinfuser", this.nutcracker[1]));
            }
            if (soundLocation.contains("machine.purification")) {
                return new ResourceLocation(soundLocation.replace("machine.purification", this.nutcracker[2]));
            }
            if (soundLocation.contains("machine.smelter")) {
                return new ResourceLocation(soundLocation.replace("machine.smelter", this.nutcracker[3]));
            }
            if (soundLocation.contains("machine.dissolution")) {
                return new ResourceLocation(soundLocation.replace("machine.dissolution", this.nutcracker[4]));
            }
            return sound;
        }
    }
    
    private static class NewYear extends Holiday
    {
        @Override
        public YearlyDate getDate() {
            return new YearlyDate(1, 1);
        }
        
        @Override
        public void onEvent(final EntityPlayer player) {
            final String themedLines = getThemedLines(new EnumColor[] { EnumColor.WHITE, EnumColor.YELLOW }, 13);
            player.func_145747_a((ITextComponent)new TextComponentString(themedLines + EnumColor.DARK_BLUE + "[Mekanism]" + themedLines));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.AQUA + "Happy New Year, " + EnumColor.DARK_BLUE + player.func_70005_c_() + EnumColor.RED + "!"));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.AQUA + "Best wishes to you as we enter this"));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.AQUA + "new and exciting year of " + HolidayManager.calendar.get(1) + "! :)"));
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_GREY + "-aidancbrady"));
            player.func_145747_a((ITextComponent)new TextComponentString(themedLines + EnumColor.DARK_BLUE + "[=======]" + themedLines));
        }
    }
    
    public static class YearlyDate
    {
        public Month month;
        public int day;
        
        public YearlyDate(final Month m, final int d) {
            this.month = m;
            this.day = d;
        }
        
        public YearlyDate(final int m, final int d) {
            this(Month.values()[m - 1], d);
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof YearlyDate && ((YearlyDate)obj).month == this.month && ((YearlyDate)obj).day == this.day;
        }
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + this.month.ordinal();
            code = 31 * code + this.day;
            return code;
        }
    }
}
