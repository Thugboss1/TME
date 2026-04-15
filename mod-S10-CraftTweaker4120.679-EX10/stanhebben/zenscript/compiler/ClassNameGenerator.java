// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

public class ClassNameGenerator
{
    private String prefix;
    private int counter;
    
    public ClassNameGenerator() {
        this("ZenClass");
    }
    
    public ClassNameGenerator(final String prefix) {
        this.counter = 0;
        this.prefix = prefix;
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public void setPrefix(final String prefix) {
        this.prefix = prefix;
    }
    
    public String generate() {
        return this.prefix + this.counter++;
    }
    
    public String generate(final String customPrefix) {
        return customPrefix + this.counter++;
    }
    
    public String generateWithMiddleName(final String customMiddleName) {
        return this.prefix + customMiddleName + this.counter++;
    }
}
