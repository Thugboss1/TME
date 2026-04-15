// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator.base;

import cofh.cofhworld.parser.IGeneratorParser;

public abstract class AbstractGenParserClusterCount implements IGeneratorParser
{
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return AbstractGenParserClusterCount.FIELDS;
    }
    
    static {
        AbstractGenParserClusterCount.FIELDS = new String[] { "block", "cluster-size" };
    }
}
