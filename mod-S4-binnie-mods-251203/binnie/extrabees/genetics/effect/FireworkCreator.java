// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics.effect;

import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import java.util.List;

public class FireworkCreator
{
    public enum Shape
    {
        Ball, 
        LargeBall, 
        Star, 
        Creeper, 
        Burst;
    }
    
    public static class Firework
    {
        private boolean flicker;
        private boolean trail;
        private final List<Integer> colors;
        private byte shape;
        
        public Firework() {
            this.flicker = false;
            this.trail = false;
            this.colors = new ArrayList<Integer>();
            this.shape = 0;
        }
        
        public void setFlicker() {
            this.flicker = true;
        }
        
        public void setTrail() {
            this.trail = true;
        }
        
        public void setShape(final Shape shape) {
            this.shape = (byte)shape.ordinal();
        }
        
        public void addColor(final int color) {
            this.colors.add(color);
        }
        
        NBTTagCompound getNBT() {
            final NBTTagCompound nbt = new NBTTagCompound();
            if (this.flicker) {
                nbt.func_74757_a("Flicker", true);
            }
            if (this.trail) {
                nbt.func_74757_a("Trail", true);
            }
            if (this.colors.size() == 0) {
                this.addColor(16777215);
            }
            final int[] array = new int[this.colors.size()];
            for (int i = 0; i < this.colors.size(); ++i) {
                array[i] = this.colors.get(i);
            }
            nbt.func_74783_a("Colors", array);
            nbt.func_74774_a("Type", this.shape);
            return nbt;
        }
        
        public ItemStack getFirework() {
            final NBTTagCompound var15 = new NBTTagCompound();
            final NBTTagCompound var16 = new NBTTagCompound();
            final NBTTagList var17 = new NBTTagList();
            var17.func_74742_a((NBTBase)this.getNBT());
            var16.func_74782_a("Explosions", (NBTBase)var17);
            var16.func_74774_a("Flight", (byte)0);
            var15.func_74782_a("Fireworks", (NBTBase)var16);
            final ItemStack item = new ItemStack(Items.field_151152_bP);
            item.func_77982_d(var15);
            return item;
        }
    }
}
