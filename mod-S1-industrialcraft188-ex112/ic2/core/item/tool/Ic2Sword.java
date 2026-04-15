// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import ic2.core.util.Util;
import ic2.core.init.Localization;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ic2.core.item.ItemIC2;
import ic2.core.init.BlocksItems;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import ic2.core.ref.ItemName;
import net.minecraft.item.Item;
import ic2.core.ref.IItemModelProvider;
import net.minecraft.item.ItemSword;

public class Ic2Sword extends ItemSword implements IItemModelProvider
{
    public int weaponDamage;
    private final Object repairMaterial;
    
    public Ic2Sword(final Item.ToolMaterial material) {
        super(material);
        this.weaponDamage = 7;
        this.repairMaterial = "ingotBronze";
        this.func_77655_b(ItemName.bronze_sword.name());
        this.func_77637_a((CreativeTabs)IC2.tabIC2);
        BlocksItems.registerItem(this, IC2.getIdentifier(ItemName.bronze_sword.name()));
        ItemName.bronze_sword.setInstance(this);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ItemIC2.registerModel((Item)this, 0, name, null);
    }
    
    public String func_77658_a() {
        return "ic2." + super.func_77658_a().substring(5);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.func_77658_a();
    }
    
    public String func_77657_g(final ItemStack stack) {
        return this.func_77667_c(stack);
    }
    
    public String func_77653_i(final ItemStack stack) {
        return Localization.translate(this.func_77667_c(stack));
    }
    
    public boolean func_82789_a(final ItemStack stack1, final ItemStack stack2) {
        return stack2 != null && Util.matchesOD(stack2, this.repairMaterial);
    }
}
