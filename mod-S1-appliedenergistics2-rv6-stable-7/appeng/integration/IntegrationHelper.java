// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration;

public class IntegrationHelper
{
    public static void testClassExistence(final Object o, final Class<?> clz) {
        clz.isInstance(o);
    }
}
