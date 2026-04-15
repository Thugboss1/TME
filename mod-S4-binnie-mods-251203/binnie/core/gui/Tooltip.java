// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;

public class Tooltip
{
    public static final String NBT_SEPARATOR = "~~~";
    public static final String NBT_TYPE_KEY = "nbt-type";
    public static final byte TYPE_ITEM = 105;
    public static final byte TYPE_FLUID = 102;
    private int maxWidth;
    private final List<String> tooltip;
    private ITooltipType type;
    private ItemStack itemStack;
    
    public Tooltip() {
        this.itemStack = ItemStack.field_190927_a;
        this.tooltip = new ArrayList<String>();
        this.type = Type.STANDARD;
        this.maxWidth = 256;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public void setItemStack(final ItemStack itemStack) {
        this.itemStack = itemStack;
    }
    
    public void add(final String string) {
        this.tooltip.add(string);
    }
    
    public void add(final List<String> list) {
        this.tooltip.addAll(list);
    }
    
    public List<String> getList() {
        return this.tooltip;
    }
    
    public boolean exists() {
        return this.tooltip.size() > 0;
    }
    
    public void setMaxWidth(final int w) {
        this.maxWidth = w;
    }
    
    public ITooltipType getType() {
        return this.type;
    }
    
    public void setType(final ITooltipType type) {
        this.type = type;
    }
    
    public void add(final ItemStack itemStack, final String string) {
        final NBTTagCompound nbt = new NBTTagCompound();
        itemStack.func_77955_b(nbt);
        nbt.func_74774_a("nbt-type", (byte)105);
        this.add("~~~" + nbt.toString() + "~~~" + string);
    }
    
    public void add(final FluidStack fluidStack, final String string) {
        final NBTTagCompound nbt = new NBTTagCompound();
        fluidStack.writeToNBT(nbt);
        nbt.func_74774_a("nbt-type", (byte)102);
        this.add("~~~" + nbt.toString() + "~~~" + string);
    }
    
    public int getMaxWidth() {
        return this.maxWidth;
    }
    
    public enum Type implements ITooltipType
    {
        STANDARD, 
        HELP, 
        INFORMATION, 
        USER, 
        POWER;
    }
    
    public interface ITooltipType
    {
    }
}
