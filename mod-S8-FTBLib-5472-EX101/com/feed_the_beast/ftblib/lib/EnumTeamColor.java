// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.util.EnumDyeColorHelper;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.EnumDyeColor;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import net.minecraft.util.IStringSerializable;

public enum EnumTeamColor implements IStringSerializable
{
    BLUE("blue", EnumDyeColor.BLUE, TextFormatting.BLUE, 38143), 
    CYAN("cyan", EnumDyeColor.CYAN, TextFormatting.AQUA, 56831), 
    GREEN("green", EnumDyeColor.GREEN, TextFormatting.GREEN, 2347852), 
    YELLOW("yellow", EnumDyeColor.YELLOW, TextFormatting.YELLOW, 16764928), 
    ORANGE("orange", EnumDyeColor.ORANGE, TextFormatting.GOLD, 16749568), 
    RED("red", EnumDyeColor.RED, TextFormatting.RED, 15354699), 
    PINK("pink", EnumDyeColor.PINK, TextFormatting.LIGHT_PURPLE, 15239369), 
    MAGENTA("magenta", EnumDyeColor.MAGENTA, TextFormatting.LIGHT_PURPLE, 16711807), 
    PURPLE("purple", EnumDyeColor.PURPLE, TextFormatting.DARK_PURPLE, 11748095), 
    GRAY("gray", EnumDyeColor.GRAY, TextFormatting.GRAY, 12632256);
    
    public static final NameMap<EnumTeamColor> NAME_MAP;
    private final String name;
    private final EnumDyeColor dyeColor;
    private final TextFormatting textFormatting;
    private final Color4I color;
    private final String langKey;
    
    private EnumTeamColor(final String n, final EnumDyeColor d, final TextFormatting t, final int c) {
        this.name = n;
        this.dyeColor = d;
        this.textFormatting = t;
        this.color = Color4I.rgb(c);
        this.langKey = EnumDyeColorHelper.get(this.dyeColor).getLangKey();
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public TextFormatting getTextFormatting() {
        return this.textFormatting;
    }
    
    public Color4I getColor() {
        return this.color;
    }
    
    public EnumDyeColor getDyeColor() {
        return this.dyeColor;
    }
    
    public String getLangKey() {
        return this.langKey;
    }
    
    static {
        NAME_MAP = NameMap.createWithNameAndColor(EnumTeamColor.BLUE, (sender, value) -> new TextComponentTranslation(value.getLangKey(), new Object[0]), EnumTeamColor::getColor, values());
    }
}
