// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import binnie.extrabees.blocks.type.EnumHiveType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBeeHive extends ItemBlock implements IItemModelProvider
{
    public ItemBeeHive(@Nonnull final Block block) {
        super(block);
        this.setRegistryName(block.getRegistryName());
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.func_77637_a(CreativeTabs.field_78030_b);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final EnumHiveType type : EnumHiveType.values()) {
                items.add((Object)new ItemStack((Item)this, 1, type.getMeta()));
            }
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        final EnumHiveType type = EnumHiveType.getHiveTypeForMeta(stack.func_77952_i());
        return "extrabees.block.hive." + type.func_176610_l();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item) {
        for (final EnumHiveType type : EnumHiveType.values()) {
            ModelLoader.setCustomModelResourceLocation(item, type.getMeta(), new ModelResourceLocation("extrabees:hive", "type=" + type.func_176610_l()));
        }
    }
}
