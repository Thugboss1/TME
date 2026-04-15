// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

public class OptionCycled extends OptionButton
{
    public final int count;
    public final boolean prefixed;
    
    public OptionCycled(final String name, final int count, final boolean prefixed) {
        super(name);
        this.count = count;
        this.prefixed = prefixed;
    }
    
    public OptionCycled(final String name, final int count) {
        this(name, count, false);
    }
    
    public int value() {
        return this.renderTag().getIntValue();
    }
    
    @Override
    public String getButtonText() {
        return this.translateN(this.name + "." + this.value(), new Object[0]);
    }
    
    @Override
    public String getPrefix() {
        return this.prefixed ? this.translateN(this.name, new Object[0]) : null;
    }
    
    @Override
    public boolean onClick(final int button) {
        return this.cycle();
    }
    
    public boolean cycle() {
        int next = this.value();
        do {
            next = (next + 1) % this.count;
        } while (!this.optionValid(next));
        if (next == this.value()) {
            return false;
        }
        this.getTag().setIntValue(next);
        return true;
    }
    
    public boolean optionValid(final int index) {
        return true;
    }
}
