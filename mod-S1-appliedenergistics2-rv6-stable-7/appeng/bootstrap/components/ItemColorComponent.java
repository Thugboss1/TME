// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.item.Item;

public class ItemColorComponent implements IInitComponent
{
    private final Item item;
    private final IItemColor itemColor;
    
    public ItemColorComponent(final Item item, final IItemColor itemColor) {
        this.item = item;
        this.itemColor = itemColor;
    }
    
    @Override
    public void initialize(final Side side) {
        Minecraft.func_71410_x().getItemColors().func_186730_a(this.itemColor, new Item[] { this.item });
    }
}
