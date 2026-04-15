// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import net.minecraft.util.text.TextFormatting;
import appeng.util.Platform;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;

public class InvalidPatternHelper
{
    private final List<PatternIngredient> outputs;
    private final List<PatternIngredient> inputs;
    private final boolean isCrafting;
    private final boolean canSubstitute;
    
    public InvalidPatternHelper(final ItemStack is) {
        this.outputs = new ArrayList<PatternIngredient>();
        this.inputs = new ArrayList<PatternIngredient>();
        final NBTTagCompound encodedValue = is.func_77978_p();
        if (encodedValue == null) {
            throw new IllegalArgumentException("No pattern here!");
        }
        final NBTTagList inTag = encodedValue.func_150295_c("in", 10);
        final NBTTagList outTag = encodedValue.func_150295_c("out", 10);
        this.isCrafting = encodedValue.func_74767_n("crafting");
        this.canSubstitute = (this.isCrafting && encodedValue.func_74767_n("substitute"));
        for (int i = 0; i < outTag.func_74745_c(); ++i) {
            this.outputs.add(new PatternIngredient(outTag.func_150305_b(i)));
        }
        for (int i = 0; i < inTag.func_74745_c(); ++i) {
            final NBTTagCompound in = inTag.func_150305_b(i);
            if (!in.func_82582_d()) {
                this.inputs.add(new PatternIngredient(in));
            }
        }
    }
    
    public List<PatternIngredient> getOutputs() {
        return this.outputs;
    }
    
    public List<PatternIngredient> getInputs() {
        return this.inputs;
    }
    
    public boolean isCraftable() {
        return this.isCrafting;
    }
    
    public boolean canSubstitute() {
        return this.canSubstitute;
    }
    
    public class PatternIngredient
    {
        private String id;
        private int count;
        private int damage;
        private ItemStack stack;
        
        public PatternIngredient(final NBTTagCompound tag) {
            this.stack = new ItemStack(tag);
            if (this.stack.func_190926_b()) {
                this.id = tag.func_74779_i("id");
                this.count = tag.func_74771_c("Count");
                this.damage = Math.max(0, tag.func_74765_d("Damage"));
            }
        }
        
        public boolean isValid() {
            return !this.stack.func_190926_b();
        }
        
        public String getName() {
            return this.isValid() ? Platform.getItemDisplayName(this.stack) : (this.id + '@' + String.valueOf(this.getDamage()));
        }
        
        public int getDamage() {
            return this.isValid() ? this.stack.func_77952_i() : this.damage;
        }
        
        public int getCount() {
            return this.isValid() ? this.stack.func_190916_E() : this.count;
        }
        
        public ItemStack getItem() {
            if (!this.isValid()) {
                throw new IllegalArgumentException("There is no valid ItemStack for this PatternIngredient");
            }
            return this.stack;
        }
        
        public String getFormattedToolTip() {
            String result = String.valueOf(this.getCount()) + ' ' + this.getName();
            if (!this.isValid()) {
                result = new StringBuilder().append(TextFormatting.RED).append(' ').append(result).toString();
            }
            return result;
        }
    }
}
