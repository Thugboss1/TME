// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.command.ICommandSender;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import net.minecraft.util.IStringSerializable;

public enum EnumTristate implements IStringSerializable
{
    TRUE("true", Event.Result.ALLOW, ConfigBoolean.COLOR_TRUE, 1), 
    FALSE("false", Event.Result.DENY, ConfigBoolean.COLOR_FALSE, 0), 
    DEFAULT("default", Event.Result.DEFAULT, ConfigEnum.COLOR, 2);
    
    public static final NameMap<EnumTristate> NAME_MAP;
    private final String name;
    private final Event.Result result;
    private final Color4I color;
    private final int opposite;
    
    public static EnumTristate read(final NBTTagCompound nbt, final String key) {
        return nbt.func_74764_b(key) ? (nbt.func_74767_n(key) ? EnumTristate.TRUE : EnumTristate.FALSE) : EnumTristate.DEFAULT;
    }
    
    private EnumTristate(final String s, final Event.Result r, final Color4I c, final int o) {
        this.name = s;
        this.result = r;
        this.color = c;
        this.opposite = o;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public Event.Result getResult() {
        return this.result;
    }
    
    public Color4I getColor() {
        return this.color;
    }
    
    public boolean isTrue() {
        return this == EnumTristate.TRUE;
    }
    
    public boolean isFalse() {
        return this == EnumTristate.FALSE;
    }
    
    public boolean isDefault() {
        return this == EnumTristate.DEFAULT;
    }
    
    public boolean get(final boolean def) {
        return this.isDefault() ? def : this.isTrue();
    }
    
    public EnumTristate getOpposite() {
        return EnumTristate.NAME_MAP.get(this.opposite);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public void write(final NBTTagCompound nbt, final String key) {
        if (!this.isDefault()) {
            nbt.func_74757_a(key, this.isTrue());
        }
    }
    
    static {
        NAME_MAP = NameMap.createWithNameAndColor(EnumTristate.DEFAULT, (sender, value) -> new TextComponentTranslation(value.func_176610_l(), new Object[0]), EnumTristate::getColor, values());
    }
}
