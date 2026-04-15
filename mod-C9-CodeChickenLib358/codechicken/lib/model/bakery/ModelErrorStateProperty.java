// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery;

import org.apache.commons.lang3.exception.ExceptionUtils;
import codechicken.lib.block.property.unlisted.UnlistedPropertyBase;

public final class ModelErrorStateProperty extends UnlistedPropertyBase<ErrorState>
{
    public static final ModelErrorStateProperty ERROR_STATE;
    
    private ModelErrorStateProperty() {
        super("ccl_model_error_state");
    }
    
    public Class<ErrorState> getType() {
        return ErrorState.class;
    }
    
    public String valueToString(final ErrorState value) {
        return value.toString();
    }
    
    static {
        ERROR_STATE = new ModelErrorStateProperty();
    }
    
    public static class ErrorState
    {
        public static final ErrorState OK;
        private final boolean errored;
        private String reason;
        
        public ErrorState(final boolean errored) {
            this.reason = "OK";
            this.errored = errored;
        }
        
        public ErrorState setReason(final String reason) {
            this.reason = reason;
            return this;
        }
        
        public ErrorState setReason(final Throwable e) {
            return this.setReason(ExceptionUtils.getStackTrace(e));
        }
        
        public boolean hasErrored() {
            return this.errored;
        }
        
        public String getReason() {
            return this.reason;
        }
        
        public static ErrorState of(final String string) {
            return new ErrorState(true).setReason(string);
        }
        
        public static ErrorState of(final String string, final Object... data) {
            return of(String.format(string, data));
        }
        
        public static ErrorState of(final Throwable e) {
            return new ErrorState(true).setReason(e);
        }
        
        @Override
        public String toString() {
            if (this.hasErrored()) {
                return this.getReason();
            }
            return "No Error: OK";
        }
        
        static {
            OK = new ErrorState(false);
        }
    }
}
