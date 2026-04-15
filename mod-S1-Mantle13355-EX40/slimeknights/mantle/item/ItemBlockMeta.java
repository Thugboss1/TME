// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.Collection;
import slimeknights.mantle.util.LocUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import java.util.Locale;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.ItemColored;

public class ItemBlockMeta extends ItemColored
{
    protected IProperty mappingProperty;
    
    public ItemBlockMeta(final Block block) {
        super(block, true);
    }
    
    @Nonnull
    public String func_77667_c(@Nonnull final ItemStack stack) {
        if (this.mappingProperty == null) {
            return super.func_77667_c(stack);
        }
        final IBlockState state = this.field_150939_a.func_176203_a(stack.func_77960_j());
        final String name = state.func_177229_b(this.mappingProperty).toString().toLowerCase(Locale.US);
        return super.func_77667_c(stack) + "." + name;
    }
    
    public static void setMappingProperty(final Block block, final IProperty<?> property) {
        ((ItemBlockMeta)Item.func_150898_a(block)).mappingProperty = property;
    }
    
    public void func_77624_a(@Nonnull final ItemStack stack, @Nullable final World worldIn, @Nonnull final List<String> tooltip, final ITooltipFlag flagIn) {
        if (I18n.func_94522_b(this.func_77667_c(stack) + ".tooltip")) {
            tooltip.addAll(LocUtils.getTooltips(TextFormatting.GRAY.toString() + LocUtils.translateRecursive(this.func_77667_c(stack) + ".tooltip", new Object[0])));
        }
        else if (I18n.func_94522_b(super.func_77667_c(stack) + ".tooltip")) {
            tooltip.addAll(LocUtils.getTooltips(TextFormatting.GRAY.toString() + LocUtils.translateRecursive(super.func_77667_c(stack) + ".tooltip", new Object[0])));
        }
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemModels() {
        final Item item = (Item)this;
        final ResourceLocation loc = ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)this.field_150939_a);
        for (final Comparable o : this.mappingProperty.func_177700_c()) {
            final int meta = this.field_150939_a.func_176201_c(this.field_150939_a.func_176223_P().func_177226_a(this.mappingProperty, o));
            final String name = this.mappingProperty.func_177702_a(o);
            ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(loc, this.mappingProperty.func_177701_a() + "=" + name));
        }
    }
}
