// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.item;

import io.github.phantamanta44.libnine.InitMe;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ThrEngItems
{
    @GameRegistry.ObjectHolder("threng:material")
    public static ItemMaterial MATERIAL;
    
    @InitMe("threng")
    public static void init() {
        new ItemMaterial();
    }
}
