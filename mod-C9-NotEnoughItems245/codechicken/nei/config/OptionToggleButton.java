// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

public class OptionToggleButton extends OptionButton
{
    public final boolean prefixed;
    
    public OptionToggleButton(final String name, final boolean prefixed) {
        super(name);
        this.prefixed = prefixed;
    }
    
    public OptionToggleButton(final String name) {
        this(name, false);
    }
    
    public boolean state() {
        return this.renderTag().getBooleanValue();
    }
    
    @Override
    public String getButtonText() {
        return this.translateN(this.name + (this.state() ? ".true" : ".false"), new Object[0]);
    }
    
    @Override
    public String getPrefix() {
        return this.prefixed ? this.translateN(this.name, new Object[0]) : null;
    }
    
    @Override
    public boolean onClick(final int button) {
        this.getTag().setBooleanValue(!this.state());
        return true;
    }
}
