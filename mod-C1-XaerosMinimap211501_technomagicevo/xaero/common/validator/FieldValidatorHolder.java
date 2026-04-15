// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.validator;

public class FieldValidatorHolder
{
    private NumericFieldValidator numericFieldValidator;
    private WaypointCoordinateFieldValidator wpCoordFieldValidator;
    
    public FieldValidatorHolder(final NumericFieldValidator numericFieldValidator, final WaypointCoordinateFieldValidator wpCoordFieldValidator) {
        this.numericFieldValidator = numericFieldValidator;
        this.wpCoordFieldValidator = wpCoordFieldValidator;
    }
    
    public NumericFieldValidator getNumericFieldValidator() {
        return this.numericFieldValidator;
    }
    
    public WaypointCoordinateFieldValidator getWpCoordFieldValidator() {
        return this.wpCoordFieldValidator;
    }
}
