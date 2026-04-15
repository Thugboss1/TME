// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability;

import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;

public class MorphicTool implements IMorphicTool, INBTSerializable<NBTTagCompound>
{
    protected ItemStack functional;
    protected ItemStack display;
    
    public MorphicTool() {
        this.functional = ItemStack.field_190927_a;
        this.display = ItemStack.field_190927_a;
    }
    
    @Override
    public void setFunctionalStack(final ItemStack stack) {
        this.functional = stack.func_77946_l();
    }
    
    @Override
    public ItemStack getFunctionalStack() {
        return this.functional;
    }
    
    public void setDisplayStack(final ItemStack stack) {
        this.display = stack.func_77946_l();
    }
    
    public ItemStack getDisplayStack() {
        return this.display;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        if (nbt.func_150297_b("functional", 10)) {
            this.functional = new ItemStack(nbt.func_74775_l("functional"));
        }
        if (nbt.func_150297_b("display", 10)) {
            this.display = new ItemStack(nbt.func_74775_l("display"));
        }
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        if (!this.functional.func_190926_b()) {
            tag.func_74782_a("functional", (NBTBase)this.functional.serializeNBT());
        }
        if (!this.display.func_190926_b()) {
            tag.func_74782_a("display", (NBTBase)this.display.serializeNBT());
        }
        return tag;
    }
}
