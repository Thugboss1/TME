// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator.base;

import cofh.cofhworld.parser.IGeneratorParser;

public abstract class AbstractGenParserBlock implements IGeneratorParser
{
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return AbstractGenParserBlock.FIELDS;
    }
    
    static {
        AbstractGenParserBlock.FIELDS = new String[] { "block" };
    }
}
