// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import net.minecraft.nbt.NBTBase;
import java.util.LinkedHashMap;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import java.lang.reflect.Field;
import java.util.Optional;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;

public class SNBTTagCompound extends NBTTagCompound
{
    public static final NBTTagByte TRUE;
    public static final NBTTagByte FALSE;
    private static Optional<Field> tagMapField;
    
    public SNBTTagCompound() {
        if (SNBTTagCompound.tagMapField == null) {
            SNBTTagCompound.tagMapField = Optional.empty();
            try {
                final Field field = ObfuscationReflectionHelper.findField((Class)NBTTagCompound.class, "field_74784_a");
                field.setAccessible(true);
                final Field modifiersField = Field.class.getDeclaredField("modifiers");
                modifiersField.setAccessible(true);
                modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
                SNBTTagCompound.tagMapField = Optional.of(field);
            }
            catch (final Throwable t) {}
        }
        if (SNBTTagCompound.tagMapField.isPresent()) {
            try {
                SNBTTagCompound.tagMapField.get().set(this, new LinkedHashMap());
            }
            catch (final Throwable t2) {}
        }
    }
    
    public void func_74757_a(final String key, final boolean value) {
        super.func_74782_a(key, (NBTBase)(value ? SNBTTagCompound.TRUE : SNBTTagCompound.FALSE));
    }
    
    static {
        TRUE = new NBTTagByte((byte)1);
        FALSE = new NBTTagByte((byte)0);
    }
}
