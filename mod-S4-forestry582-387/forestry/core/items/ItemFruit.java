// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import forestry.core.ModuleCore;
import java.util.Locale;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;

public class ItemFruit extends ItemForestryFood
{
    public ItemFruit() {
        super(1, 0.2f);
        this.func_77656_e(0);
        this.func_77627_a(true);
    }
    
    public boolean func_77645_m() {
        return false;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        EnumFruit.registerModel(item, manager);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < EnumFruit.values().length; ++i) {
                subItems.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (stack.func_77952_i() < 0 || stack.func_77952_i() >= EnumFruit.VALUES.length) {
            return super.func_77667_c(stack);
        }
        return super.func_77667_c(stack) + "." + EnumFruit.VALUES[stack.func_77952_i()].name().toLowerCase(Locale.ENGLISH);
    }
    
    public enum EnumFruit
    {
        CHERRY("cropCherry"), 
        WALNUT("cropWalnut"), 
        CHESTNUT("cropChestnut"), 
        LEMON("cropLemon"), 
        PLUM("cropPlum"), 
        DATES("cropDate"), 
        PAPAYA("cropPapaya");
        
        public static final EnumFruit[] VALUES;
        private final String oreDict;
        
        private EnumFruit(final String oreDict) {
            this.oreDict = oreDict;
        }
        
        @SideOnly(Side.CLIENT)
        public static void registerModel(final Item item, final IModelManager manager) {
            for (int i = 0; i < EnumFruit.VALUES.length; ++i) {
                final EnumFruit fruit = EnumFruit.VALUES[i];
                manager.registerItemModel(item, i, "fruits/" + fruit.name().toLowerCase(Locale.ENGLISH));
            }
        }
        
        public ItemStack getStack() {
            return this.getStack(1);
        }
        
        public ItemStack getStack(final int qty) {
            return new ItemStack((Item)ModuleCore.getItems().fruits, qty, this.ordinal());
        }
        
        public String getOreDict() {
            return this.oreDict;
        }
        
        static {
            VALUES = values();
        }
    }
}
