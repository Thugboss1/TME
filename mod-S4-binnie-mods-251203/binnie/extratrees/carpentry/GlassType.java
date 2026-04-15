// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.carpentry;

import net.minecraftforge.fml.common.registry.GameRegistry;
import binnie.botany.api.genetics.EnumFlowerColor;
import java.util.LinkedHashMap;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.Map;
import binnie.design.api.IDesignMaterial;

public class GlassType implements IDesignMaterial
{
    private static Map<Integer, GlassType> types;
    private final String name;
    private final int colour;
    private final int id;
    
    private GlassType(final int id, final String name, final int colour) {
        this.id = id;
        this.name = name;
        this.colour = colour;
    }
    
    public static int getIndex(final IDesignMaterial id) {
        for (final Map.Entry<Integer, GlassType> entry : GlassType.types.entrySet()) {
            if (entry.getValue() == id) {
                return entry.getKey();
            }
        }
        return 0;
    }
    
    public static IDesignMaterial get(final int id) {
        return GlassType.types.get(id);
    }
    
    @Nullable
    public static IDesignMaterial get(final ItemStack stack) {
        for (final Map.Entry<Integer, GlassType> entry : GlassType.types.entrySet()) {
            if (stack.func_77969_a(entry.getValue().getStack())) {
                return entry.getValue();
            }
        }
        return null;
    }
    
    @Override
    public ItemStack getStack() {
        if (this.id < 128) {
            return new ItemStack((Block)Blocks.field_150399_cn, 1, this.id);
        }
        final Block stained = Botany.stained;
        if (stained != null) {
            return TileEntityMetadata.getItemStack(stained, this.id - 128);
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack getStack(final boolean fireproof) {
        return this.getStack();
    }
    
    @Override
    public String getDesignMaterialName() {
        return this.name;
    }
    
    @Override
    public int getColour() {
        return this.colour;
    }
    
    static {
        GlassType.types = new LinkedHashMap<Integer, GlassType>();
        for (final StandardColor c : StandardColor.values()) {
            GlassType.types.put(c.ordinal(), new GlassType(c.ordinal(), c.name, c.colour));
        }
        for (final EnumFlowerColor c2 : EnumFlowerColor.values()) {
            GlassType.types.put(128 + c2.ordinal(), new GlassType(128 + c2.ordinal(), c2.getFlowerColorAllele().getColorName(), c2.getFlowerColorAllele().getColor(false)));
        }
    }
    
    @GameRegistry.ObjectHolder("botany")
    public static final class Botany
    {
        @GameRegistry.ObjectHolder("stained")
        @Nullable
        public static final Block stained;
        
        static {
            stained = Blocks.field_150350_a;
        }
    }
    
    private enum StandardColor
    {
        White("White", 16777215), 
        Orange("Orange", 14188339), 
        Magenta("Magenta", 11685080), 
        LightBlue("Light Blue", 6724056), 
        Yellow("Yellow", 15066419), 
        Lime("Lime", 8375321), 
        Pink("Pink", 15892389), 
        Gray("Gray", 5000268), 
        LightGray("Light Gray", 10066329), 
        Cyan("Cyan", 5013401), 
        Purple("Purple", 8339378), 
        Blue("Blue", 3361970), 
        Brown("Brown", 6704179), 
        Green("Green", 6717235), 
        Red("Red", 10040115), 
        Black("Black", 1644825);
        
        private final String name;
        private final int colour;
        
        private StandardColor(final String name, final int colour) {
            this.name = name;
            this.colour = colour;
        }
    }
}
