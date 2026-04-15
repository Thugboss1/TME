// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

public class BooleanResult<T>
{
    private final boolean result;
    private final T value;
    
    private BooleanResult(final boolean result, final T value) {
        this.result = result;
        this.value = value;
    }
    
    public boolean isSuccess() {
        return this.result;
    }
    
    public T getValue() {
        return this.value;
    }
    
    public static <T> BooleanResult<T> newResult(final boolean success, final T value) {
        return new BooleanResult<T>(success, value);
    }
}
