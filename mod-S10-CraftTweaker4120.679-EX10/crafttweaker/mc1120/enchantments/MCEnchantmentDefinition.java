// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.enchantments;

import java.util.Objects;
import crafttweaker.api.enchantments.IEnchantment;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.Enchantment;
import crafttweaker.api.enchantments.IEnchantmentDefinition;

public class MCEnchantmentDefinition implements IEnchantmentDefinition
{
    public final Enchantment enchantment;
    
    public MCEnchantmentDefinition(final Enchantment enchantment) {
        this.enchantment = enchantment;
    }
    
    public MCEnchantmentDefinition(final int id) {
        this(Enchantment.func_185262_c(id));
    }
    
    @Override
    public int getID() {
        return Enchantment.func_185258_b(this.enchantment);
    }
    
    @Override
    public String getRegistryName() {
        final ResourceLocation registryName = this.enchantment.getRegistryName();
        return (registryName != null) ? registryName.toString() : null;
    }
    
    @Override
    public String getName() {
        return this.enchantment.func_77320_a();
    }
    
    @Override
    public void setName(final String name) {
        this.enchantment.func_77322_b(name);
    }
    
    @Override
    public boolean canApply(final IItemStack itemStack) {
        return this.enchantment.func_92089_a((ItemStack)itemStack.getInternal());
    }
    
    @Override
    public boolean canApplyAtEnchantmentTable(final IItemStack itemStack) {
        return this.enchantment.canApplyAtEnchantingTable((ItemStack)itemStack.getInternal());
    }
    
    @Override
    public int getMaxLevel() {
        return this.enchantment.func_77325_b();
    }
    
    @Override
    public int getMinLevel() {
        return this.enchantment.func_77319_d();
    }
    
    @Override
    public int getMaxEnchantability(final int enchantmentLevel) {
        return this.enchantment.func_77317_b(enchantmentLevel);
    }
    
    @Override
    public int getMinEnchantability(final int enchantmentLevel) {
        return this.enchantment.func_77321_a(enchantmentLevel);
    }
    
    @Override
    public String getTranslatedName(final int enchantmentLevel) {
        return this.enchantment.func_77316_c(enchantmentLevel);
    }
    
    @Override
    public boolean isAllowedOnBooks() {
        return this.enchantment.isAllowedOnBooks();
    }
    
    @Override
    public boolean isCompatibleWith(final IEnchantmentDefinition other) {
        return this.enchantment.func_191560_c((Enchantment)other.getInternal());
    }
    
    @Override
    public boolean isCurse() {
        return this.enchantment.func_190936_d();
    }
    
    @Override
    public boolean isTreasureEnchantment() {
        return this.enchantment.func_185261_e();
    }
    
    @Override
    public IEnchantment makeEnchantment(final int level) {
        return new MCEnchantment(this.enchantment, level);
    }
    
    @Override
    public int compare(final IEnchantmentDefinition other) {
        return Integer.compare(this.getID(), other.getID());
    }
    
    @Override
    public Object getInternal() {
        return this.enchantment;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCEnchantmentDefinition that = (MCEnchantmentDefinition)o;
        return Objects.equals(this.enchantment, that.enchantment);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.enchantment);
    }
}
