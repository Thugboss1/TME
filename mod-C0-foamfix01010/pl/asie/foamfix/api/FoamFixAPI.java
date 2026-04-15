// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.api;

public class FoamFixAPI
{
    public static IFoamFixHelper HELPER;
    
    static {
        FoamFixAPI.HELPER = new IFoamFixHelper.Default();
    }
}
