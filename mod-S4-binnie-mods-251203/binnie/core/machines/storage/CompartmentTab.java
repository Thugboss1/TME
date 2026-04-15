// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.storage;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import binnie.core.gui.minecraft.EnumColor;
import net.minecraft.item.ItemStack;
import forestry.api.core.INbtWritable;

class CompartmentTab implements INbtWritable
{
    private String name;
    private ItemStack icon;
    private EnumColor color;
    private final int id;
    
    public CompartmentTab(final int id) {
        this.name = "";
        this.icon = new ItemStack(Items.field_151121_aF);
        this.color = EnumColor.WHITE;
        this.id = id;
    }
    
    public CompartmentTab(final NBTTagCompound nbt) {
        this.name = nbt.func_74779_i("name");
        this.icon = new ItemStack(nbt.func_74775_l("icon"));
        this.color = EnumColor.values()[nbt.func_74771_c("color")];
        this.id = nbt.func_74771_c("id");
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("name", this.name);
        final NBTTagCompound n = new NBTTagCompound();
        this.icon.func_77955_b(n);
        nbt.func_74782_a("icon", (NBTBase)n);
        nbt.func_74774_a("color", (byte)this.color.ordinal());
        nbt.func_74774_a("id", (byte)this.id);
        return nbt;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public ItemStack getIcon() {
        return this.icon;
    }
    
    public void setIcon(final ItemStack icon) {
        this.icon = icon;
    }
    
    public EnumColor getColor() {
        return this.color;
    }
    
    public void setColor(final EnumColor color) {
        this.color = color;
    }
    
    public int getId() {
        return this.id;
    }
}
