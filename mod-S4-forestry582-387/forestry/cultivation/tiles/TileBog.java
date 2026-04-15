// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraft.item.Item;
import net.minecraft.block.Block;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TileBog extends TilePlanter
{
    public TileBog() {
        super("farmPeat");
    }
    
    @Override
    public NonNullList<ItemStack> createGermlingStacks() {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public NonNullList<ItemStack> createResourceStacks() {
        return this.createList(new ItemStack((Block)ModuleCore.getBlocks().bogEarth), new ItemStack((Block)ModuleCore.getBlocks().bogEarth), new ItemStack((Block)ModuleCore.getBlocks().bogEarth), new ItemStack((Block)ModuleCore.getBlocks().bogEarth));
    }
    
    @Override
    public NonNullList<ItemStack> createProductionStacks() {
        return this.createList(new ItemStack((Item)ModuleCore.getItems().peat), new ItemStack((Item)ModuleCore.getItems().peat), new ItemStack((Item)ModuleCore.getItems().peat), new ItemStack((Item)ModuleCore.getItems().peat));
    }
}
