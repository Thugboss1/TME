// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.ores;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import java.util.List;

public class OreDictionaryHandler
{
    public static final OreDictionaryHandler INSTANCE;
    private final List<IOreListener> oreListeners;
    
    public OreDictionaryHandler() {
        this.oreListeners = new ArrayList<IOreListener>();
    }
    
    @SubscribeEvent
    public void onOreDictionaryRegister(final OreDictionary.OreRegisterEvent event) {
        if (event.getName() == null || event.getOre().func_190926_b()) {
            return;
        }
        if (this.shouldCare(event.getName())) {
            for (final IOreListener v : this.oreListeners) {
                v.oreRegistered(event.getName(), event.getOre());
            }
        }
    }
    
    private boolean shouldCare(final String name) {
        return true;
    }
    
    public void observe(final IOreListener n) {
        this.oreListeners.add(n);
        for (final String name : OreDictionary.getOreNames()) {
            if (name != null && this.shouldCare(name)) {
                for (final ItemStack item : OreDictionary.getOres(name)) {
                    if (!item.func_190926_b()) {
                        n.oreRegistered(name, item);
                    }
                }
            }
        }
    }
    
    static {
        INSTANCE = new OreDictionaryHandler();
    }
}
