// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.config;

public class ParserEnchantmentId implements IParserInt
{
    @Override
    public int parse(final String str, final int defVal) {
        final alk en = alk.b(str);
        if (en == null) {
            return defVal;
        }
        return alk.b(en);
    }
}
