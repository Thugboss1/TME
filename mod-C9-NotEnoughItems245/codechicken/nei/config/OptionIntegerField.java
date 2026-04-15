// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

public class OptionIntegerField extends OptionTextField
{
    public int min;
    public int max;
    
    public OptionIntegerField(final String name, final int min, final int max) {
        super(name);
        this.min = min;
        this.max = max;
    }
    
    public OptionIntegerField(final String name) {
        this(name, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    
    @Override
    public boolean isValidInput(final String s) {
        if (s.length() == 0) {
            return true;
        }
        try {
            Integer.parseInt(s);
            return true;
        }
        catch (final NumberFormatException nfe) {
            return false;
        }
    }
    
    @Override
    public boolean isValidValue(final String s) {
        if (s.length() == 0 || !this.isValidInput(s)) {
            return false;
        }
        final int i = Integer.parseInt(s);
        return i >= this.min && i <= this.max;
    }
}
