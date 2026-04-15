// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import net.minecraft.item.Item;
import java.util.Optional;
import net.minecraft.init.Blocks;
import appeng.items.parts.ItemFacade;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public final class CreativeTabFacade extends CreativeTabs
{
    public static CreativeTabFacade instance;
    
    public CreativeTabFacade() {
        super("appliedenergistics2.facades");
    }
    
    static void init() {
        CreativeTabFacade.instance = new CreativeTabFacade();
    }
    
    public ItemStack func_78016_d() {
        return this.func_151244_d();
    }
    
    public ItemStack func_151244_d() {
        final Optional<Item> maybeFacade = AEApi.instance().definitions().items().facade().maybeItem();
        if (maybeFacade.isPresent()) {
            return maybeFacade.get().getCreativeTabIcon();
        }
        return new ItemStack(Blocks.field_150344_f);
    }
    
    static {
        CreativeTabFacade.instance = null;
    }
}
