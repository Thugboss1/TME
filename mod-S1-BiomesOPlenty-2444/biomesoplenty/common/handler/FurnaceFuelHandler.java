// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import net.minecraft.item.Item;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Map;
import net.minecraftforge.fml.common.IFuelHandler;

public class FurnaceFuelHandler implements IFuelHandler
{
    private Map<Pair<Item, Integer>, Integer> itemMetaFuelList;
    private Map<Item, Integer> itemFuelList;
    
    public FurnaceFuelHandler() {
        this.itemMetaFuelList = new HashMap<Pair<Item, Integer>, Integer>();
        this.itemFuelList = new HashMap<Item, Integer>();
    }
    
    public int getBurnTime(final ItemStack fuel) {
        return this.getFuelValue(fuel);
    }
    
    public void addFuel(final Item item, final int metadata, final int value) {
        this.itemMetaFuelList.put((Pair<Item, Integer>)Pair.of((Object)item, (Object)metadata), value);
    }
    
    public void addFuel(final Item item, final int value) {
        this.itemFuelList.put(item, value);
    }
    
    public void addFuel(final Block block, final int metadata, final int value) {
        this.addFuel(Item.func_150898_a(block), metadata, value);
    }
    
    public void addFuel(final Block block, final int value) {
        this.addFuel(Item.func_150898_a(block), value);
    }
    
    public int getFuelValue(final ItemStack stack) {
        if (stack == null) {
            return 0;
        }
        final Item item = stack.func_77973_b();
        if (item == null) {
            return 0;
        }
        final Pair<Item, Integer> pair = (Pair<Item, Integer>)Pair.of((Object)item, (Object)stack.func_77952_i());
        if (this.itemMetaFuelList.containsKey(pair)) {
            return this.itemMetaFuelList.get(pair);
        }
        if (this.itemFuelList.containsKey(item)) {
            return this.itemFuelList.get(item);
        }
        return 0;
    }
}
