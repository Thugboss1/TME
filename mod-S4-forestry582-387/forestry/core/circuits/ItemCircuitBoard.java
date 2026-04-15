// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import net.minecraft.nbt.NBTTagCompound;
import forestry.core.ModuleCore;
import forestry.api.circuits.ICircuitBoard;
import forestry.api.circuits.ChipsetManager;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.Locale;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.circuits.ICircuitLayout;
import forestry.api.circuits.ICircuit;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import forestry.core.items.IColoredItem;
import forestry.core.items.ItemForestry;

public class ItemCircuitBoard extends ItemForestry implements IColoredItem
{
    public ItemCircuitBoard() {
        this.func_77627_a(true);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)createCircuitboard(EnumCircuitBoardType.BASIC, null, new ICircuit[0]));
            subItems.add((Object)createCircuitboard(EnumCircuitBoardType.ENHANCED, null, new ICircuit[0]));
            subItems.add((Object)createCircuitboard(EnumCircuitBoardType.REFINED, null, new ICircuit[0]));
            subItems.add((Object)createCircuitboard(EnumCircuitBoardType.INTRICATE, null, new ICircuit[0]));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < 4; ++i) {
            manager.registerItemModel(item, i, "chipsets");
        }
    }
    
    public boolean func_77651_p() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getColorFromItemstack(final ItemStack itemstack, final int tintIndex) {
        final EnumCircuitBoardType type = EnumCircuitBoardType.values()[itemstack.func_77952_i()];
        if (tintIndex == 0) {
            return type.getPrimaryColor();
        }
        return type.getSecondaryColor();
    }
    
    public String func_77667_c(final ItemStack stack) {
        final EnumCircuitBoardType type = EnumCircuitBoardType.values()[stack.func_77952_i()];
        return "item.for.circuitboard." + type.toString().toLowerCase(Locale.ENGLISH);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        final ICircuitBoard circuitboard = ChipsetManager.circuitRegistry.getCircuitBoard(itemstack);
        if (circuitboard != null) {
            circuitboard.addTooltip(list);
        }
    }
    
    public static ItemStack createCircuitboard(final EnumCircuitBoardType type, @Nullable final ICircuitLayout layout, final ICircuit[] circuits) {
        final ItemStack chipset = ModuleCore.getItems().circuitboards.get(type);
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        new CircuitBoard(type, layout, circuits).writeToNBT(nbttagcompound);
        chipset.func_77982_d(nbttagcompound);
        return chipset;
    }
    
    public ItemStack get(final EnumCircuitBoardType type) {
        return new ItemStack((Item)this, 1, type.ordinal());
    }
}
