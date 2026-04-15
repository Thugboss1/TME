// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate;

public class Types
{
    private Types() {
    }
    
    public static String asString(final Object value) {
        return (value == null) ? null : value.toString();
    }
    
    public static String strictAsString(final Object value) {
        return (value instanceof String) ? ((String)value) : null;
    }
    
    public static Float asFloat(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Float) {
            return (Float)value;
        }
        if (value instanceof Integer) {
            return ((Number)value).floatValue();
        }
        try {
            return Float.parseFloat(value.toString());
        }
        catch (final IllegalArgumentException ex) {
            return null;
        }
    }
    
    public static Float strictAsFloat(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Float || value instanceof Integer) {
            return ((Number)value).floatValue();
        }
        return null;
    }
    
    public static Double asDouble(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Double) {
            return (Double)value;
        }
        if (value instanceof Integer || value instanceof Long || value instanceof Float) {
            return ((Number)value).doubleValue();
        }
        try {
            return Double.parseDouble(value.toString());
        }
        catch (final IllegalArgumentException ex) {
            return null;
        }
    }
    
    public static Double strictAsDouble(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Double || value instanceof Float || value instanceof Integer || value instanceof Long) {
            return ((Number)value).doubleValue();
        }
        return null;
    }
    
    public static Integer asInt(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer)value;
        }
        if (value instanceof Float || value instanceof Double) {
            final double val = ((Number)value).doubleValue();
            if (val == Math.floor(val)) {
                return (int)val;
            }
        }
        try {
            return Integer.parseInt(value.toString());
        }
        catch (final IllegalArgumentException ex) {
            return null;
        }
    }
    
    public static Integer strictAsInt(final Object value) {
        if (value == null) {
            return null;
        }
        return (value instanceof Integer) ? ((Integer)value) : null;
    }
    
    public static Long asLong(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Long) {
            return (Long)value;
        }
        if (value instanceof Integer) {
            return ((Number)value).longValue();
        }
        if (value instanceof Float || value instanceof Double) {
            final double val = ((Number)value).doubleValue();
            if (val == Math.floor(val)) {
                return (long)val;
            }
        }
        try {
            return Long.parseLong(value.toString());
        }
        catch (final IllegalArgumentException ex) {
            return null;
        }
    }
    
    public static Long strictAsLong(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Long) {
            return (Long)value;
        }
        if (value instanceof Integer) {
            return ((Number)value).longValue();
        }
        return null;
    }
    
    public static Boolean asBoolean(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Boolean) {
            return (Boolean)value;
        }
        if (value instanceof Number) {
            return !value.equals(0);
        }
        final String potential = value.toString();
        if (potential.equals("true") || potential.equals("t") || potential.equals("yes") || potential.equals("y") || potential.equals("1")) {
            return true;
        }
        if (potential.equals("false") || potential.equals("f") || potential.equals("no") || potential.equals("n") || potential.equals("0")) {
            return false;
        }
        return null;
    }
    
    public static Boolean strictAsBoolean(final Object value) {
        if (value == null) {
            return null;
        }
        return (value instanceof Boolean) ? ((Boolean)value) : null;
    }
}
