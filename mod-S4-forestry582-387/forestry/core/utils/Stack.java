// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import java.text.ParseException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

public class Stack
{
    private final String name;
    private final int meta;
    
    public Stack(final String name, final int meta) {
        this.name = name;
        this.meta = meta;
    }
    
    public static List<Stack> parseStackStrings(final String itemStackStrings, final int missingMetaValue) {
        final String[] parts = itemStackStrings.split("(\\s*;\\s*)+");
        return parseStackStrings(parts, missingMetaValue);
    }
    
    public static List<Stack> parseStackStrings(final String[] parts, final int missingMetaValue) {
        final List<Stack> stacks = new ArrayList<Stack>();
        for (final String itemStackString : parts) {
            final Stack stack = parseStackString(itemStackString, missingMetaValue);
            if (stack != null) {
                stacks.add(stack);
            }
        }
        return stacks;
    }
    
    @Nullable
    public static Stack parseStackString(String stackString, final int missingMetaValue) {
        stackString = stackString.trim();
        if (stackString.isEmpty()) {
            return null;
        }
        final String[] parts = stackString.split(":+");
        if (parts.length != 2 && parts.length != 3) {
            Log.warning("Stack string (" + stackString + ") isn't formatted properly. Suitable formats are <modId>:<name>, <modId>:<name>:<meta> or <modId>:<name>:*, e.g. IC2:blockWall:*", new Object[0]);
            return null;
        }
        final String name = parts[0] + ':' + parts[1];
        int meta;
        if (parts.length == 2) {
            meta = missingMetaValue;
        }
        else {
            try {
                meta = (parts[2].equals("*") ? 32767 : NumberFormat.getIntegerInstance().parse(parts[2]).intValue());
            }
            catch (final ParseException e) {
                Log.warning("ItemStack string (" + stackString + ") has improperly formatted metadata. Suitable metadata are integer values or *.", new Object[0]);
                return null;
            }
        }
        return new Stack(name, meta);
    }
    
    @Nullable
    public Item getItem() {
        final Item item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(this.name));
        if (item == null) {
            Log.warning("Failed to find item for (" + this.name + ") in the Forge registry.", new Object[0]);
        }
        return item;
    }
    
    @Nullable
    public Block getBlock() {
        final Block block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(this.name));
        if (block == null) {
            Log.warning("Failed to find block for (" + this.name + ") in the Forge registry.", new Object[0]);
        }
        return block;
    }
    
    public int getMeta() {
        return this.meta;
    }
}
