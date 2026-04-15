// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.reflect;

import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.lang.reflect.Field;

public class FieldLocatorActionKeyF3 implements IFieldLocator
{
    @Override
    public Field getField() {
        final Class mcClass = bib.class;
        final Field fieldRenderChunksMany = this.getFieldRenderChunksMany();
        if (fieldRenderChunksMany == null) {
            Config.log("(Reflector) Field not present: " + mcClass.getName() + ".actionKeyF3 (field renderChunksMany not found)");
            return null;
        }
        final Field fieldActionkeyF3 = ReflectorRaw.getFieldAfter(bib.class, fieldRenderChunksMany, Boolean.TYPE, 0);
        if (fieldActionkeyF3 == null) {
            Config.log("(Reflector) Field not present: " + mcClass.getName() + ".actionKeyF3");
            return null;
        }
        return fieldActionkeyF3;
    }
    
    private Field getFieldRenderChunksMany() {
        final bib mc = bib.z();
        final boolean oldRenderChunksMany = mc.H;
        final Field[] fields = bib.class.getDeclaredFields();
        mc.H = true;
        final Field[] fieldsTrue = ReflectorRaw.getFields(mc, fields, Boolean.TYPE, Boolean.TRUE);
        mc.H = false;
        final Field[] fieldsFalse = ReflectorRaw.getFields(mc, fields, Boolean.TYPE, Boolean.FALSE);
        mc.H = oldRenderChunksMany;
        final Set<Field> setTrue = new HashSet<Field>(Arrays.asList(fieldsTrue));
        final Set<Field> setFalse = new HashSet<Field>(Arrays.asList(fieldsFalse));
        final Set<Field> setFields = new HashSet<Field>(setTrue);
        setFields.retainAll(setFalse);
        final Field[] fs = setFields.toArray(new Field[setFields.size()]);
        if (fs.length != 1) {
            return null;
        }
        return fs[0];
    }
}
