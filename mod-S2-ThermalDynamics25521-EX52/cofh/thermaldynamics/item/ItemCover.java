// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.item;

import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.LinkedList;
import java.util.function.Function;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.StringHelper;
import cofh.thermaldynamics.duct.attachments.cover.Cover;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermaldynamics.duct.attachments.cover.CoverHelper;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.util.EnumFacing;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermaldynamics.ThermalDynamics;
import net.minecraft.item.ItemStack;
import java.util.List;

public class ItemCover extends ItemAttachment
{
    private static List<ItemStack> coverList;
    
    public ItemCover() {
        this.func_77637_a(ThermalDynamics.tabCovers);
        this.func_77655_b("thermaldynamics.cover");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.addAll((Collection)getCoverList());
        }
    }
    
    @Override
    public Attachment getAttachment(final EnumFacing side, final ItemStack stack, final TileGrid tile) {
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null || !nbt.func_150297_b("Meta", 1) || !nbt.func_150297_b("Block", 8)) {
            return null;
        }
        final int meta = nbt.func_74771_c("Meta");
        final Block block = Block.func_149684_b(nbt.func_74779_i("Block"));
        if (block == Blocks.field_150350_a || meta < 0 || meta >= 16 || !CoverHelper.isValid(block, meta)) {
            nbt.func_82580_o("Meta");
            nbt.func_82580_o("Block");
            if (nbt.func_82582_d()) {
                stack.func_77982_d((NBTTagCompound)null);
            }
            return null;
        }
        return new Cover(tile, (byte)(side.ordinal() ^ 0x1), block.func_176203_a(meta));
    }
    
    public String func_77653_i(final ItemStack item) {
        final ItemStack b = CoverHelper.getCoverItemStack(item, true);
        String name;
        if (!b.func_190926_b()) {
            final String unloc = this.func_77657_g(item) + ".";
            final String unloc2 = b.func_77973_b().func_77657_g(b);
            if (StringHelper.canLocalize(unloc + unloc2 + ".name")) {
                return StringHelper.localize(unloc + unloc2 + ".name");
            }
            name = b.func_82833_r();
        }
        else {
            name = StringHelper.localize("info.thermaldynamics.info.invalid");
        }
        return StringHelper.localizeFormat(this.func_77657_g(item) + ".name", new Object[] { name });
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final ItemStack b = CoverHelper.getCoverItemStack(stack, false);
        if (b.func_190926_b()) {
            tooltip.add(StringHelper.getNoticeText("info.thermaldynamics.info.invalidCover"));
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("cover"));
        return true;
    }
    
    public static List<ItemStack> getCoverList() {
        if (ItemCover.coverList == null || ItemCover.coverList.size() <= 0) {
            ItemCover.coverList = CoverHelper.getStateLookup().values().stream().map((Function<? super ItemStack, ?>)CoverHelper::getCoverStack).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toCollection((Supplier<R>)LinkedList::new));
        }
        return ItemCover.coverList;
    }
}
