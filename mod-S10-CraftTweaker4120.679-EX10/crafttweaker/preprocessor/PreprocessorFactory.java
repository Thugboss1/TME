// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

@FunctionalInterface
public interface PreprocessorFactory<R extends IPreprocessor>
{
    R createPreprocessor(final String p0, final String p1, final int p2);
}
