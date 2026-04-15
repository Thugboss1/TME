// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.data.serialization;

public interface IDatum<T>
{
    default <T> IDatum<T> of(final T value) {
        return new NonPrim<T>(value);
    }
    
    default OfInt ofInt(final int value) {
        return new OfInt(value);
    }
    
    default OfFloat ofFloat(final float value) {
        return new OfFloat(value);
    }
    
    default OfDouble ofDouble(final double value) {
        return new OfDouble(value);
    }
    
    default OfByte ofByte(final byte value) {
        return new OfByte(value);
    }
    
    default OfShort ofShort(final short value) {
        return new OfShort(value);
    }
    
    default OfLong ofLong(final long value) {
        return new OfLong(value);
    }
    
    default OfBool ofBool(final boolean value) {
        return new OfBool(value);
    }
    
    void set(final T p0);
    
    T get();
    
    public static class NonPrim<T> implements IDatum<T>
    {
        private T value;
        
        NonPrim(final T value) {
            this.value = value;
        }
        
        @Override
        public void set(final T value) {
            this.value = value;
        }
        
        @Override
        public T get() {
            return this.value;
        }
    }
    
    public static class OfInt implements IDatum<Integer>
    {
        private int value;
        
        OfInt(final int value) {
            this.value = value;
        }
        
        @Override
        public void set(final Integer value) {
            this.setInt(value);
        }
        
        public void setInt(final int value) {
            this.value = value;
        }
        
        @Override
        public Integer get() {
            return this.getInt();
        }
        
        public int getInt() {
            return this.value;
        }
        
        public int preincrement(final int offset) {
            return (this.value += offset) - offset;
        }
        
        public int preincrement() {
            return this.preincrement(1);
        }
        
        public int postincrement(final int offset) {
            return this.value += offset;
        }
        
        public int postincrement() {
            return this.postincrement(1);
        }
    }
    
    public static class OfFloat implements IDatum<Float>
    {
        private float value;
        
        OfFloat(final float value) {
            this.value = value;
        }
        
        @Override
        public void set(final Float value) {
            this.setFloat(value);
        }
        
        public void setFloat(final float value) {
            this.value = value;
        }
        
        @Override
        public Float get() {
            return this.getFloat();
        }
        
        public float getFloat() {
            return this.value;
        }
        
        public float preincrement(final float offset) {
            return (this.value += offset) - offset;
        }
        
        public float postincrement(final float offset) {
            return this.value += offset;
        }
    }
    
    public static class OfDouble implements IDatum<Double>
    {
        private double value;
        
        OfDouble(final double value) {
            this.value = value;
        }
        
        @Override
        public void set(final Double value) {
            this.setDouble(value);
        }
        
        public void setDouble(final double value) {
            this.value = value;
        }
        
        @Override
        public Double get() {
            return this.getDouble();
        }
        
        public double getDouble() {
            return this.value;
        }
        
        public double preincrement(final double offset) {
            return (this.value += offset) - offset;
        }
        
        public double postincrement(final double offset) {
            return this.value += offset;
        }
    }
    
    public static class OfByte implements IDatum<Byte>
    {
        private byte value;
        
        OfByte(final byte value) {
            this.value = value;
        }
        
        @Override
        public void set(final Byte value) {
            this.setByte(value);
        }
        
        public void setByte(final byte value) {
            this.value = value;
        }
        
        @Override
        public Byte get() {
            return this.getByte();
        }
        
        public byte getByte() {
            return this.value;
        }
    }
    
    public static class OfShort implements IDatum<Short>
    {
        private short value;
        
        OfShort(final short value) {
            this.value = value;
        }
        
        @Override
        public void set(final Short value) {
            this.setShort(value);
        }
        
        public void setShort(final short value) {
            this.value = value;
        }
        
        @Override
        public Short get() {
            return this.getShort();
        }
        
        public short getShort() {
            return this.value;
        }
        
        public short preincrement(final short offset) {
            final short value = (short)(this.value + offset);
            this.value = value;
            return (short)(value - offset);
        }
        
        public short preincrement() {
            return this.preincrement((short)1);
        }
        
        public short postincrement(final short offset) {
            return this.value += offset;
        }
        
        public short postincrement() {
            return this.postincrement((short)1);
        }
    }
    
    public static class OfLong implements IDatum<Long>
    {
        private long value;
        
        OfLong(final long value) {
            this.value = value;
        }
        
        @Override
        public void set(final Long value) {
            this.setLong(value);
        }
        
        public void setLong(final long value) {
            this.value = value;
        }
        
        @Override
        public Long get() {
            return this.getLong();
        }
        
        public long getLong() {
            return this.value;
        }
        
        public long preincrement(final long offset) {
            return (this.value += offset) - offset;
        }
        
        public long preincrement() {
            return this.preincrement(1L);
        }
        
        public long postincrement(final long offset) {
            return this.value += offset;
        }
        
        public long postincrement() {
            return this.postincrement(1L);
        }
    }
    
    public static class OfBool implements IDatum<Boolean>
    {
        private boolean value;
        
        OfBool(final boolean value) {
            this.value = value;
        }
        
        @Override
        public void set(final Boolean value) {
            this.setBool(value);
        }
        
        public void setBool(final boolean value) {
            this.value = value;
        }
        
        @Override
        public Boolean get() {
            return this.isTrue();
        }
        
        public boolean isTrue() {
            return this.value;
        }
    }
}
