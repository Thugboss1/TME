// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.item;

import net.minecraft.item.ItemStack;
import net.minecraftforge.registries.IForgeRegistryEntry;
import vazkii.arl.util.ProxyRegistry;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import java.util.Set;
import net.minecraft.item.Item;
import vazkii.arl.interf.IVariantHolder;
import net.minecraft.item.ItemTool;

public abstract class ItemModTool extends ItemTool implements IVariantHolder
{
    private final String[] variants;
    private final String bareName;
    
    protected ItemModTool(final String name, final float attackDamage, final float speed, final Item.ToolMaterial material, final Set<Block> effectiveBlocks, String... variants) {
        super(attackDamage, speed, material, (Set)effectiveBlocks);
        this.func_77655_b(name);
        if (variants.length > 1) {
            this.func_77627_a(true);
        }
        if (variants.length == 0) {
            variants = new String[] { name };
        }
        this.bareName = name;
        this.variants = variants;
    }
    
    @Nonnull
    public Item func_77655_b(@Nonnull final String name) {
        super.func_77655_b(name);
        this.setRegistryName(new ResourceLocation(this.getPrefix() + name));
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this);
        return (Item)this;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        final int dmg = par1ItemStack.func_77952_i();
        final String[] variants = this.getVariants();
        String name;
        if (dmg >= variants.length) {
            name = this.bareName;
        }
        else {
            name = variants[dmg];
        }
        return "item." + this.getPrefix() + name;
    }
    
    public String[] getVariants() {
        return this.variants;
    }
}
