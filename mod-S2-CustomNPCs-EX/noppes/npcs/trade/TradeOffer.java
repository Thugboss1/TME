// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.trade;

import noppes.npcs.util.item.matcher.ItemNBTMatcher;
import noppes.npcs.util.item.matcher.ItemMetaMatcher;
import noppes.npcs.util.item.matcher.ItemMatcher;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import noppes.npcs.util.item.ItemMaterial;

public class TradeOffer
{
    public interface Result
    {
        default Result success(final String text, final Runnable runnable) {
            return of(true, text, runnable);
        }
        
        default Result failure(final String text) {
            return of(false, text, null);
        }
        
        default Result of(final boolean state, final String text, final Runnable runnable) {
            return new Result() {
                @Override
                public boolean isSuccess() {
                    return state;
                }
                
                @Override
                public String getMessage() {
                    return text;
                }
                
                @Override
                public Runnable getRunnable() {
                    return runnable;
                }
            };
        }
        
        boolean isSuccess();
        
        default boolean isFailure() {
            return !this.isSuccess();
        }
        
        String getMessage();
        
        Runnable getRunnable();
        
        default void apply() {
            final Runnable runnable = this.getRunnable();
            if (runnable != null) {
                runnable.run();
            }
        }
    }
    
    public static class SimpleItemMaterial implements ItemMaterial
    {
        private final ItemStack icon;
        private final SimpleItemMatcher matcher;
        
        public static SimpleItemMaterial readFromNBT(final NBTTagCompound tagCompound) {
            return new SimpleItemMaterial(new ItemStack(tagCompound.func_74775_l("icon")), SimpleItemMatcher.readFromNBT(tagCompound.func_74775_l("matcher")));
        }
        
        public static NBTTagCompound writeToNBT(final SimpleItemMaterial material) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            tagCompound.func_74782_a("icon", (NBTBase)material.getIcon().func_77955_b(new NBTTagCompound()));
            tagCompound.func_74782_a("matcher", (NBTBase)SimpleItemMatcher.writeToNBT(material.getMatcher()));
            return tagCompound;
        }
        
        public SimpleItemMaterial(final ItemStack icon) {
            this(icon, false, false);
        }
        
        public SimpleItemMaterial(final ItemStack icon, final boolean ignoreDamage, final boolean ignoreNBT) {
            this(icon, new SimpleItemMatcher(ignoreDamage, ignoreNBT));
        }
        
        public SimpleItemMaterial(final ItemStack icon, final SimpleItemMatcher matcher) {
            this.icon = icon;
            this.matcher = matcher;
        }
        
        @Override
        public ItemStack getIcon() {
            return this.icon;
        }
        
        @Override
        public SimpleItemMatcher getMatcher() {
            return this.matcher;
        }
    }
    
    public static class SimpleItemMatcher implements ItemMatcher
    {
        private final boolean ignoreDamage;
        private final boolean ignoreNBT;
        
        public static SimpleItemMatcher readFromNBT(final NBTTagCompound tagCompound) {
            return new SimpleItemMatcher(tagCompound.func_74767_n("ignoreDamage"), tagCompound.func_74767_n("ignoreNBT"));
        }
        
        public static NBTTagCompound writeToNBT(final SimpleItemMatcher matcher) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            tagCompound.func_74757_a("ignoreDamage", matcher.isIgnoreDamage());
            tagCompound.func_74757_a("ignoreNBT", matcher.isIgnoreNBT());
            return tagCompound;
        }
        
        public SimpleItemMatcher(final boolean ignoreDamage, final boolean ignoreNBT) {
            this.ignoreDamage = ignoreDamage;
            this.ignoreNBT = ignoreNBT;
        }
        
        public boolean isIgnoreDamage() {
            return this.ignoreDamage;
        }
        
        public boolean isIgnoreNBT() {
            return this.ignoreNBT;
        }
        
        @Override
        public boolean match(final ItemStack stack1, final ItemStack stack2) {
            return (this.isIgnoreDamage() ? ItemMetaMatcher.IGNORE : ItemMetaMatcher.EQUAL).match(stack1, stack2) && (this.isIgnoreNBT() ? ItemNBTMatcher.IGNORE : ItemNBTMatcher.DEFAULT).match(stack1, stack2);
        }
    }
}
