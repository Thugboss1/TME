// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data;

import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class CraftingData
{
    public ResourceLocation[] locations;
    public ItemStack stack;
    public ItemStack[] stacks;
    
    public CraftingData() {
        this.locations = new ResourceLocation[0];
        this.stack = ItemStack.field_190927_a;
        this.stacks = new ItemStack[0];
    }
}
