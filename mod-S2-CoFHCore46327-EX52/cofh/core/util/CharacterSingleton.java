// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

public class CharacterSingleton implements CharSequence
{
    public char character;
    
    @Override
    public int length() {
        return 1;
    }
    
    @Override
    public char charAt(final int index) {
        return this.character;
    }
    
    @Override
    public CharSequence subSequence(final int start, final int end) {
        if (start == end) {
            return "";
        }
        return this;
    }
}
