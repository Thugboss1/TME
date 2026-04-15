// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.lang.reflect.Field;
import java.util.UUID;
import net.minecraft.nbt.NBTBase;
import java.lang.reflect.Modifier;
import net.minecraft.nbt.NBTTagCompound;

public class FieldUtil
{
    public static void writeFieldsToNBT(final Object obj, final NBTTagCompound to, final boolean privates) {
        try {
            final Class<?> c = obj.getClass();
            final Field[] declaredFields;
            final Field[] fs = declaredFields = c.getDeclaredFields();
            for (final Field f : declaredFields) {
                if (f.isAccessible() || privates) {
                    final int mod = f.getModifiers();
                    if (!Modifier.isStatic(mod)) {
                        if (!Modifier.isFinal(mod)) {
                            f.setAccessible(true);
                            final Object oj = f.get(obj);
                            final Class<?> o = oj.getClass();
                            if (Boolean.TYPE.isAssignableFrom(o)) {
                                to.func_74757_a(f.getName(), (boolean)oj);
                            }
                            else if (Byte.TYPE.isAssignableFrom(o)) {
                                to.func_74774_a(f.getName(), (byte)oj);
                            }
                            else if (byte[].class.isAssignableFrom(o)) {
                                to.func_74773_a(f.getName(), (byte[])oj);
                            }
                            else if (Double.TYPE.isAssignableFrom(o)) {
                                to.func_74780_a(f.getName(), (double)oj);
                            }
                            else if (Float.TYPE.isAssignableFrom(o)) {
                                to.func_74776_a(f.getName(), (float)oj);
                            }
                            else if (int[].class.isAssignableFrom(o)) {
                                to.func_74783_a(f.getName(), (int[])oj);
                            }
                            else if (Integer.TYPE.isAssignableFrom(o)) {
                                to.func_74768_a(f.getName(), (int)oj);
                            }
                            else if (Long.TYPE.isAssignableFrom(o)) {
                                to.func_74772_a(f.getName(), (long)oj);
                            }
                            else if (Short.TYPE.isAssignableFrom(o)) {
                                to.func_74777_a(f.getName(), (short)oj);
                            }
                            else if (String.class.isAssignableFrom(o)) {
                                to.func_74778_a(f.getName(), (String)oj);
                            }
                            else if (NBTBase.class.isAssignableFrom(o)) {
                                to.func_74782_a(f.getName(), (NBTBase)oj);
                            }
                            else if (UUID.class.isAssignableFrom(o)) {
                                to.func_186854_a(f.getName(), (UUID)oj);
                            }
                        }
                    }
                }
            }
        }
        catch (final Throwable t) {}
    }
    
    public static void readFieldsFromNBT(final Object to, final NBTTagCompound from) {
        try {
            final Class<?> c = to.getClass();
            final Field[] fields;
            final Field[] fs = fields = c.getFields();
            for (final Field f : fields) {
                f.setAccessible(true);
                final int mod = f.getModifiers();
                if (!Modifier.isStatic(mod)) {
                    if (!Modifier.isFinal(mod)) {
                        final Class<?> o = f.getType();
                        if (Boolean.TYPE.isAssignableFrom(o)) {
                            f.setBoolean(to, from.func_74767_n(f.getName()));
                        }
                        else if (Byte.TYPE.isAssignableFrom(o)) {
                            f.setByte(to, from.func_74771_c(f.getName()));
                        }
                        else if (byte[].class.isAssignableFrom(o)) {
                            f.set(to, from.func_74770_j(f.getName()));
                        }
                        else if (Double.TYPE.isAssignableFrom(o)) {
                            f.setDouble(to, from.func_74769_h(f.getName()));
                        }
                        else if (Float.TYPE.isAssignableFrom(o)) {
                            f.setFloat(to, from.func_74760_g(f.getName()));
                        }
                        else if (int[].class.isAssignableFrom(o)) {
                            f.set(to, from.func_74759_k(f.getName()));
                        }
                        else if (Integer.TYPE.isAssignableFrom(o)) {
                            f.setInt(to, from.func_74762_e(f.getName()));
                        }
                        else if (Long.TYPE.isAssignableFrom(o)) {
                            f.setLong(to, from.func_74763_f(f.getName()));
                        }
                        else if (Short.TYPE.isAssignableFrom(o)) {
                            f.setShort(to, from.func_74765_d(f.getName()));
                        }
                        else if (String.class.isAssignableFrom(o)) {
                            f.set(to, from.func_74779_i(f.getName()));
                        }
                        else if (NBTBase.class.isAssignableFrom(o)) {
                            f.set(to, from.func_74781_a(f.getName()));
                        }
                        else if (UUID.class.isAssignableFrom(o)) {
                            f.set(to, from.func_186857_a(f.getName()));
                        }
                    }
                }
            }
        }
        catch (final Throwable t) {}
    }
}
