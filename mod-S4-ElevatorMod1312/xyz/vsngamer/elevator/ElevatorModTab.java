// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.EnumDyeColor;
import xyz.vsngamer.elevator.init.Registry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class ElevatorModTab extends CreativeTabs
{
    public static final CreativeTabs TAB;
    
    private ElevatorModTab() {
        super("tabElevators");
        this.func_78025_a("item_search.png");
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_78016_d() {
        return new ItemStack((Item)Registry.ELEVATOR_ITEMBLOCKS.get(EnumDyeColor.WHITE));
    }
    
    public boolean hasSearchBar() {
        return true;
    }
    
    static {
        TAB = new ElevatorModTab();
    }
}
