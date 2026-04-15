// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.compat.crafttweaker;

import net.minecraftforge.fml.common.Loader;
import tk.zeitheron.botanicadds.compat.crafttweaker.core.ICTCompat;

public class CraftTweakerCompat implements ICTCompat
{
    private static ICTCompat ct;
    
    public static ICTCompat compat() {
        if (CraftTweakerCompat.ct == null) {
            if (Loader.isModLoaded("crafttweaker")) {
                CraftTweakerCompat.ct = new CTCompatImpl();
            }
            else {
                CraftTweakerCompat.ct = new CraftTweakerCompat();
            }
        }
        return CraftTweakerCompat.ct;
    }
    
    @Override
    public void onLoadComplete() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void addLateAction(final Object action) {
    }
    
    static {
        CraftTweakerCompat.ct = null;
    }
}
