// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.util;

import java.util.Objects;
import java.util.Arrays;
import gnu.trove.strategy.IdentityHashingStrategy;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import gnu.trove.strategy.HashingStrategy;
import it.unimi.dsi.fastutil.Hash;

public final class HashingStrategies
{
    public static final Hash.Strategy<Object> FASTUTIL_IDENTITY;
    public static final HashingStrategy<byte[]> BYTE_ARRAY;
    public static final HashingStrategy<float[]> FLOAT_ARRAY;
    public static final HashingStrategy<float[][]> FLOAT_ARRAY_ARRAY;
    public static final HashingStrategy<int[]> INT_ARRAY;
    public static final HashingStrategy<Object> GENERIC;
    public static final HashingStrategy<Object> IDENTITY;
    public static final HashingStrategy<ItemCameraTransforms> ITEM_CAMERA_TRANSFORMS;
    public static final HashingStrategy<ItemTransformVec3f> ITEM_TRANSFORM_VEC3F;
    public static final HashingStrategy<Object[]> OBJECT_ARRAY;
    
    private static int hashCode(final Vector3f vector) {
        return (Float.floatToIntBits(vector.getX()) * 31 + Float.floatToIntBits(vector.getY())) * 31 + Float.floatToIntBits(vector.getZ());
    }
    
    private static int hashCode(final ItemTransformVec3f transform) {
        int hash = hashCode(transform.field_178364_b);
        hash = hash * 31 + hashCode(transform.field_178363_d);
        hash = hash * 31 + hashCode(transform.field_178365_c);
        return hash;
    }
    
    static {
        FASTUTIL_IDENTITY = (Hash.Strategy)new Hash.Strategy<Object>() {
            public int hashCode(final Object o) {
                return System.identityHashCode(o);
            }
            
            public boolean equals(final Object a, final Object b) {
                return a == b;
            }
        };
        BYTE_ARRAY = (HashingStrategy)new ByteArray();
        FLOAT_ARRAY = (HashingStrategy)new FloatArray();
        FLOAT_ARRAY_ARRAY = (HashingStrategy)new FloatArrayArray();
        INT_ARRAY = (HashingStrategy)new IntArray();
        GENERIC = (HashingStrategy)new ObjectStrategy();
        IDENTITY = (HashingStrategy)new IdentityHashingStrategy();
        ITEM_CAMERA_TRANSFORMS = (HashingStrategy)new ItemCameraTransformsStrategy();
        ITEM_TRANSFORM_VEC3F = (HashingStrategy)new ItemTransformVecStrategy();
        OBJECT_ARRAY = (HashingStrategy)new ObjectArrayStrategy();
    }
    
    private static final class ObjectArrayStrategy implements HashingStrategy<Object[]>
    {
        public int computeHashCode(final Object[] object) {
            return Arrays.hashCode(object);
        }
        
        public boolean equals(final Object[] o1, final Object[] o2) {
            return Arrays.equals(o1, o2);
        }
    }
    
    private static final class ItemCameraTransformsStrategy implements HashingStrategy<ItemCameraTransforms>
    {
        public int computeHashCode(final ItemCameraTransforms object) {
            int hash = hashCode(object.field_188038_m);
            hash = hash * 31 + hashCode(object.field_188039_n);
            hash = hash * 31 + hashCode(object.field_181700_p);
            hash = hash * 31 + hashCode(object.field_181699_o);
            hash = hash * 31 + hashCode(object.field_178354_e);
            hash = hash * 31 + hashCode(object.field_178353_d);
            hash = hash * 31 + hashCode(object.field_188036_k);
            hash = hash * 31 + hashCode(object.field_188037_l);
            return hash;
        }
        
        public boolean equals(final ItemCameraTransforms o1, final ItemCameraTransforms o2) {
            if (o1 == null) {
                return o2 == null;
            }
            return Objects.equals(o1.field_188038_m, o2.field_188038_m) && Objects.equals(o1.field_188039_n, o2.field_188039_n) && Objects.equals(o1.field_181700_p, o2.field_181700_p) && Objects.equals(o1.field_181699_o, o2.field_181699_o) && Objects.equals(o1.field_178354_e, o2.field_178354_e) && Objects.equals(o1.field_178353_d, o2.field_178353_d) && Objects.equals(o1.field_188036_k, o2.field_188036_k) && Objects.equals(o1.field_188037_l, o2.field_188037_l);
        }
    }
    
    private static final class ItemTransformVecStrategy implements HashingStrategy<ItemTransformVec3f>
    {
        public int computeHashCode(final ItemTransformVec3f transform) {
            return hashCode(transform);
        }
        
        public boolean equals(final ItemTransformVec3f o1, final ItemTransformVec3f o2) {
            return Objects.equals(o1, o2);
        }
    }
    
    private static final class ObjectStrategy implements HashingStrategy<Object>
    {
        public int computeHashCode(final Object object) {
            return Objects.hashCode(object);
        }
        
        public boolean equals(final Object o1, final Object o2) {
            return Objects.equals(o1, o2);
        }
    }
    
    private static final class ByteArray implements HashingStrategy<byte[]>
    {
        public int computeHashCode(final byte[] object) {
            return Arrays.hashCode(object);
        }
        
        public boolean equals(final byte[] o1, final byte[] o2) {
            return Arrays.equals(o1, o2);
        }
    }
    
    private static final class IntArray implements HashingStrategy<int[]>
    {
        public int computeHashCode(final int[] object) {
            return Arrays.hashCode(object);
        }
        
        public boolean equals(final int[] o1, final int[] o2) {
            return Arrays.equals(o1, o2);
        }
    }
    
    private static final class FloatArray implements HashingStrategy<float[]>
    {
        public int computeHashCode(final float[] object) {
            return Arrays.hashCode(object);
        }
        
        public boolean equals(final float[] o1, final float[] o2) {
            return Arrays.equals(o1, o2);
        }
    }
    
    private static final class FloatArrayArray implements HashingStrategy<float[][]>
    {
        public int computeHashCode(final float[][] object) {
            int hash = 1;
            for (final float[] anObject : object) {
                hash = hash * 31 + Arrays.hashCode(anObject);
            }
            return hash;
        }
        
        public boolean equals(final float[][] o1, final float[][] o2) {
            if (o1 == null) {
                return o2 == null;
            }
            if (o1.length != o2.length) {
                return false;
            }
            for (int i = 0; i < o1.length; ++i) {
                if (!Arrays.equals(o1[i], o2[i])) {
                    return false;
                }
            }
            return true;
        }
    }
}
