// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.variables;

import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.data.numbers.operation.BoundedProvider;
import cofh.cofhworld.data.numbers.operation.MathProvider;
import cofh.cofhworld.data.numbers.random.UniformRandomProvider;
import cofh.cofhworld.data.numbers.world.WorldValueProvider;
import cofh.cofhworld.data.numbers.random.SkellamRandomProvider;
import cofh.shade.com.typesafe.config.ConfigObject;
import cofh.cofhworld.data.numbers.ConstantProvider;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.shade.com.typesafe.config.ConfigValue;

public class NumberData
{
    public static INumberProvider parseNumberValue(final ConfigValue numberEntry) {
        switch (numberEntry.valueType()) {
            case NUMBER: {
                return new ConstantProvider((Number)numberEntry.unwrapped());
            }
            case OBJECT: {
                final ConfigObject numberProps = (ConfigObject)numberEntry;
                final Config numberObject = ((ConfigObject)numberEntry).toConfig();
                switch (numberProps.size()) {
                    case 1: {
                        if (numberProps.containsKey("value")) {
                            return new ConstantProvider(numberObject.getNumber("value"));
                        }
                        if (numberProps.containsKey("variance")) {
                            return new SkellamRandomProvider(parseNumberValue(numberObject.getValue("variance")));
                        }
                        if (numberProps.containsKey("world-data")) {
                            return new WorldValueProvider(numberObject.getString("world-data"));
                        }
                        throw new Error(String.format("Unknown properties on object at line %s", numberEntry.origin().lineNumber()));
                    }
                    case 2: {
                        if (numberProps.containsKey("min") && numberProps.containsKey("max")) {
                            return new UniformRandomProvider(parseNumberValue(numberObject.getValue("min")), parseNumberValue(numberObject.getValue("max")));
                        }
                        throw new Error(String.format("Unknown properties on object at line %s", numberEntry.origin().lineNumber()));
                    }
                    case 3: {
                        if (numberProps.containsKey("operation") && numberProps.containsKey("value-a") && numberProps.containsKey("value-b")) {
                            final INumberProvider a = parseNumberValue(numberObject.getValue("value-a"));
                            final INumberProvider b = parseNumberValue(numberObject.getValue("value-b"));
                            return new MathProvider(a, b, numberObject.getString("operation"));
                        }
                        if (numberProps.containsKey("value") && numberProps.containsKey("min") && numberProps.containsKey("max")) {
                            final INumberProvider v = parseNumberValue(numberObject.getValue("value"));
                            final INumberProvider a = parseNumberValue(numberObject.getValue("min"));
                            final INumberProvider b = parseNumberValue(numberObject.getValue("max"));
                            return new BoundedProvider(v, a, b);
                        }
                        throw new Error(String.format("Unknown properties on object at line %s", numberEntry.origin().lineNumber()));
                    }
                    default: {
                        throw new Error(String.format("Too many properties on object at line %s", numberEntry.origin().lineNumber()));
                    }
                    case 0: {
                        throw new Error(String.format("Unknown properties on object at line %s", numberEntry.origin().lineNumber()));
                    }
                }
                break;
            }
            default: {
                throw new Error(String.format("Unsupported data type at line %s", numberEntry.origin().lineNumber()));
            }
        }
    }
    
    public static INumberProvider parseNumberValue(final ConfigValue numberEntry, final Number min, final Number max) {
        return new BoundedProvider(parseNumberValue(numberEntry), new ConstantProvider(min), new ConstantProvider(max));
    }
}
