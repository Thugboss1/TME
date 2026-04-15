// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

import java.util.Iterator;
import java.util.List;
import java.lang.reflect.Field;
import java.util.ArrayList;
import net.optifine.reflect.Reflector;
import net.optifine.reflect.ReflectorField;
import net.optifine.reflect.ReflectorClass;

public class ChunkUtils
{
    private static ReflectorClass chunkClass;
    private static ReflectorField fieldHasEntities;
    private static ReflectorField fieldPrecipitationHeightMap;
    
    public static boolean hasEntities(final axw chunk) {
        return Reflector.getFieldValueBoolean(chunk, ChunkUtils.fieldHasEntities, true);
    }
    
    public static int getPrecipitationHeight(final axw chunk, final et pos) {
        final int[] precipitationHeightMap = (int[])Reflector.getFieldValue(chunk, ChunkUtils.fieldPrecipitationHeightMap);
        if (precipitationHeightMap == null || precipitationHeightMap.length != 256) {
            return -1;
        }
        final int cx = pos.p() & 0xF;
        final int cz = pos.r() & 0xF;
        final int ix = cx | cz << 4;
        final int y = precipitationHeightMap[ix];
        if (y >= 0) {
            return y;
        }
        final et posPrep = chunk.f(pos);
        return posPrep.q();
    }
    
    private static ReflectorField findFieldHasEntities() {
        try {
            final axw chunk = new axw((amu)null, 0, 0);
            final List listBoolFields = new ArrayList();
            final List listBoolValuesPre = new ArrayList();
            final Field[] fields = axw.class.getDeclaredFields();
            for (int i = 0; i < fields.length; ++i) {
                final Field field = fields[i];
                if (field.getType() == Boolean.TYPE) {
                    field.setAccessible(true);
                    listBoolFields.add(field);
                    listBoolValuesPre.add(field.get(chunk));
                }
            }
            chunk.g(false);
            final List listBoolValuesFalse = new ArrayList();
            for (final Field field2 : listBoolFields) {
                listBoolValuesFalse.add(field2.get(chunk));
            }
            chunk.g(true);
            final List listBoolValuesTrue = new ArrayList();
            for (final Field field3 : listBoolFields) {
                listBoolValuesTrue.add(field3.get(chunk));
            }
            final List listMatchingFields = new ArrayList();
            for (int j = 0; j < listBoolFields.size(); ++j) {
                final Field field4 = listBoolFields.get(j);
                final Boolean valFalse = listBoolValuesFalse.get(j);
                final Boolean valTrue = listBoolValuesTrue.get(j);
                if (!valFalse && valTrue) {
                    listMatchingFields.add(field4);
                    final Boolean valPre = listBoolValuesPre.get(j);
                    field4.set(chunk, valPre);
                }
            }
            if (listMatchingFields.size() == 1) {
                final Field field3 = listMatchingFields.get(0);
                return new ReflectorField(field3);
            }
        }
        catch (final Exception e) {
            Config.warn(e.getClass().getName() + " " + e.getMessage());
        }
        Config.warn("Error finding Chunk.hasEntities");
        return new ReflectorField(new ReflectorClass(axw.class), "hasEntities");
    }
    
    static {
        ChunkUtils.chunkClass = new ReflectorClass(axw.class);
        ChunkUtils.fieldHasEntities = findFieldHasEntities();
        ChunkUtils.fieldPrecipitationHeightMap = new ReflectorField(ChunkUtils.chunkClass, int[].class, 0);
    }
}
