// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib;

import java.util.LinkedHashSet;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.FTBLib;
import net.minecraft.util.text.TextFormatting;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.command.ICommandSender;
import java.util.function.BiFunction;
import net.minecraft.util.IStringSerializable;

public enum EnumTeamStatus implements IStringSerializable
{
    ENEMY(-10, "enemy", TextFormatting.RED, true), 
    NONE(0, "none", TextFormatting.WHITE, true), 
    INVITED(10, "invited", TextFormatting.DARK_AQUA, true), 
    ALLY(30, "ally", TextFormatting.DARK_GREEN, true), 
    MEMBER(50, "member", TextFormatting.BLUE, false), 
    MOD(80, "mod", TextFormatting.BLUE, true), 
    OWNER(100, "owner", TextFormatting.GOLD, false);
    
    public static final EnumTeamStatus[] VALUES;
    public static final BiFunction<ICommandSender, EnumTeamStatus, ITextComponent> NAME_GETTER;
    public static final NameMap<EnumTeamStatus> NAME_MAP;
    public static final NameMap<EnumTeamStatus> NAME_MAP_PERMS;
    public static final Collection<EnumTeamStatus> VALID_VALUES;
    private final String name;
    private final int status;
    private final TextFormatting color;
    private final String langKey;
    private final boolean canBeSet;
    
    private EnumTeamStatus(final int s, final String n, final TextFormatting c, final boolean cs) {
        this.name = n;
        this.status = s;
        this.color = c;
        this.langKey = "ftblib.lang.team_status." + this.name;
        this.canBeSet = cs;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public int getStatus() {
        return this.status;
    }
    
    public TextFormatting getColor() {
        return this.color;
    }
    
    public String getLangKey() {
        return this.langKey;
    }
    
    public boolean canBeSet() {
        return this.canBeSet;
    }
    
    public boolean isNone() {
        return this == EnumTeamStatus.NONE;
    }
    
    public boolean isEqualOrGreaterThan(final EnumTeamStatus s) {
        return this.status >= s.status;
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    static {
        VALUES = values();
        NAME_GETTER = ((sender, value) -> StringUtils.color(FTBLib.lang(sender, value.getLangKey(), new Object[0]), value.getColor()));
        NAME_MAP = NameMap.createWithName(EnumTeamStatus.NONE, EnumTeamStatus.NAME_GETTER, EnumTeamStatus.VALUES);
        NAME_MAP_PERMS = NameMap.createWithName(EnumTeamStatus.ALLY, EnumTeamStatus.NAME_GETTER, EnumTeamStatus.NONE, EnumTeamStatus.ALLY, EnumTeamStatus.MEMBER);
        VALID_VALUES = new LinkedHashSet<EnumTeamStatus>();
        for (final EnumTeamStatus s : EnumTeamStatus.VALUES) {
            if (s.canBeSet) {
                EnumTeamStatus.VALID_VALUES.add(s);
            }
        }
    }
}
