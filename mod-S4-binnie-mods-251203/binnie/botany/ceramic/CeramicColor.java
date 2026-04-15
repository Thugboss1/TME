// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.ceramic;

import java.util.LinkedHashMap;
import net.minecraft.block.Block;
import binnie.core.block.TileEntityMetadata;
import binnie.botany.modules.ModuleCeramic;
import net.minecraft.item.ItemStack;
import binnie.botany.api.genetics.EnumFlowerColor;
import java.util.Map;
import binnie.design.api.IDesignMaterial;

public class CeramicColor implements IDesignMaterial
{
    private static final Map<EnumFlowerColor, CeramicColor> map;
    private final EnumFlowerColor color;
    
    CeramicColor(final EnumFlowerColor color) {
        this.color = color;
    }
    
    public static CeramicColor get(final EnumFlowerColor c) {
        return CeramicColor.map.get(c);
    }
    
    @Override
    public ItemStack getStack() {
        return TileEntityMetadata.getItemStack(ModuleCeramic.ceramic, this.color.ordinal());
    }
    
    @Override
    public ItemStack getStack(final boolean fireproof) {
        return this.getStack();
    }
    
    @Override
    public String getDesignMaterialName() {
        return this.color.func_176610_l();
    }
    
    @Override
    public int getColour() {
        return this.color.getFlowerColorAllele().getColor(false);
    }
    
    public int getMaterialIndex() {
        return this.color.ordinal();
    }
    
    static {
        map = new LinkedHashMap<EnumFlowerColor, CeramicColor>();
        for (final EnumFlowerColor c : EnumFlowerColor.values()) {
            CeramicColor.map.put(c, new CeramicColor(c));
        }
    }
}
