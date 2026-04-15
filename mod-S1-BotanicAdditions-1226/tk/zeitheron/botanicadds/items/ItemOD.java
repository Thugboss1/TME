// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.items;

import net.minecraftforge.oredict.OreDictionary;
import com.zeitheron.hammercore.utils.IRegisterListener;
import net.minecraft.item.Item;

public class ItemOD extends Item implements IRegisterListener
{
    public final String[] OD;
    
    public ItemOD(final String name, final String... OD) {
        this.func_77655_b(name);
        this.OD = OD;
    }
    
    public void onRegistered() {
        if (this.OD != null) {
            for (final String s : this.OD) {
                OreDictionary.registerOre(s, (Item)this);
            }
        }
    }
}
