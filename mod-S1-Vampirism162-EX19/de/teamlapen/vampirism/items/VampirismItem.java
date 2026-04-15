// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.item.Item;

public class VampirismItem extends Item
{
    protected final String regName;
    
    public VampirismItem(final String regName) {
        this.regName = regName;
        this.func_77637_a(VampirismMod.creativeTab);
        this.setRegistryName("vampirism", regName);
        this.func_77655_b("vampirism." + regName);
    }
    
    public String getLocalizedName() {
        return UtilLib.translate(this.func_77658_a() + ".name");
    }
    
    public String getRegisteredName() {
        return this.regName;
    }
}
