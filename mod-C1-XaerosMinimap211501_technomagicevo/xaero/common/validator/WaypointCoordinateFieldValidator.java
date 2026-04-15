// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.validator;

public class WaypointCoordinateFieldValidator extends NumericFieldValidator
{
    @Override
    protected boolean charIsValid(final char c, final int index) {
        return (c == '~' && index == 0) || (!this.stringBuilder.toString().equals("~") && super.charIsValid(c, index));
    }
    
    @Override
    protected boolean checkNumberFormat(final boolean validated) {
        if (this.stringBuilder.toString().equals("~")) {
            return validated;
        }
        return super.checkNumberFormat(validated);
    }
}
