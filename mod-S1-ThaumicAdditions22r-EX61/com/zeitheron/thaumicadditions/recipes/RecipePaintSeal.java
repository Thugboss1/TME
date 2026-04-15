// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.recipes;

import com.google.common.collect.Maps;
import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.EnumDyeColor;
import java.util.Map;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipePaintSeal extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private static final Map<EnumDyeColor, float[]> DYE_TO_RGB;
    
    public RecipePaintSeal() {
        this.setRegistryName(new ResourceLocation("thaumadditions", "seal_paint"));
    }
    
    private static float[] createSheepColor(final EnumDyeColor p_192020_0_) {
        final float[] afloat = p_192020_0_.func_193349_f();
        final float f = 0.75f;
        return new float[] { afloat[0] * 0.75f, afloat[1] * 0.75f, afloat[2] * 0.75f };
    }
    
    public static float[] getDyeRgb(final EnumDyeColor dyeColor) {
        return RecipePaintSeal.DYE_TO_RGB.get(dyeColor);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height > 1;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final int[] aint = new int[3];
        int i = 0;
        int j = 0;
        Item itemseal = null;
        for (int k = 0; k < inv.func_70302_i_(); ++k) {
            final ItemStack itemstack2 = inv.func_70301_a(k);
            if (!itemstack2.func_190926_b()) {
                if (itemstack2.func_77973_b() == Item.func_150898_a((Block)BlocksTAR.SEAL)) {
                    itemseal = Item.func_150898_a((Block)BlocksTAR.SEAL);
                    itemstack = itemstack2.func_77946_l();
                    itemstack.func_190920_e(1);
                    if (itemstack2.func_77942_o() && itemstack2.func_77978_p().func_150297_b("RGB", 11)) {
                        final int[] rgb = itemstack2.func_77978_p().func_74759_k("RGB");
                        final int l = rgb[0] << 16 | rgb[1] << 8 | rgb[2] << 0;
                        final float f = (l >> 16 & 0xFF) / 255.0f;
                        final float f2 = (l >> 8 & 0xFF) / 255.0f;
                        final float f3 = (l & 0xFF) / 255.0f;
                        i += (int)(Math.max(f, Math.max(f2, f3)) * 255.0f);
                        aint[0] += (int)(f * 255.0f);
                        aint[1] += (int)(f2 * 255.0f);
                        aint[2] += (int)(f3 * 255.0f);
                        ++j;
                    }
                }
                else {
                    if (itemstack2.func_77973_b() != Items.field_151100_aR) {
                        return ItemStack.field_190927_a;
                    }
                    final float[] afloat = getDyeRgb(EnumDyeColor.func_176766_a(itemstack2.func_77960_j()));
                    final int l2 = (int)(afloat[0] * 255.0f);
                    final int i2 = (int)(afloat[1] * 255.0f);
                    final int j2 = (int)(afloat[2] * 255.0f);
                    i += Math.max(l2, Math.max(i2, j2));
                    final int[] array = aint;
                    final int n = 0;
                    array[n] += l2;
                    final int[] array2 = aint;
                    final int n2 = 1;
                    array2[n2] += i2;
                    final int[] array3 = aint;
                    final int n3 = 2;
                    array3[n3] += j2;
                    ++j;
                }
            }
        }
        if (itemseal == null) {
            return ItemStack.field_190927_a;
        }
        int i3 = aint[0] / j;
        int j3 = aint[1] / j;
        int k2 = aint[2] / j;
        final float f4 = i / (float)j;
        final float f5 = (float)Math.max(i3, Math.max(j3, k2));
        i3 = (int)(i3 * f4 / f5);
        j3 = (int)(j3 * f4 / f5);
        k2 = (int)(k2 * f4 / f5);
        int col = (i3 << 8) + j3;
        col = (col << 8) + k2;
        NBTTagCompound nbt = itemstack.func_77978_p();
        if (nbt == null) {
            nbt = new NBTTagCompound();
        }
        nbt.func_74783_a("RGB", new int[] { col >> 16 & 0xFF, col >> 8 & 0xFF, col >> 0 & 0xFF });
        itemstack.func_77982_d(nbt);
        return itemstack;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> nonnulllist = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < nonnulllist.size(); ++i) {
            final ItemStack itemstack = inv.func_70301_a(i);
            nonnulllist.set(i, (Object)ForgeHooks.getContainerItem(itemstack));
        }
        return nonnulllist;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final List<ItemStack> list = Lists.newArrayList();
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack itemstack2 = inv.func_70301_a(i);
            if (!itemstack2.func_190926_b()) {
                if (itemstack2.func_77973_b() == Item.func_150898_a((Block)BlocksTAR.SEAL)) {
                    if (!itemstack.func_190926_b()) {
                        return false;
                    }
                    itemstack = itemstack2;
                }
                else {
                    if (itemstack2.func_77973_b() != Items.field_151100_aR) {
                        return false;
                    }
                    list.add(itemstack2);
                }
            }
        }
        return !itemstack.func_190926_b() && !list.isEmpty();
    }
    
    static {
        DYE_TO_RGB = Maps.newEnumMap((Class)EnumDyeColor.class);
        for (final EnumDyeColor enumdyecolor : EnumDyeColor.values()) {
            RecipePaintSeal.DYE_TO_RGB.put(enumdyecolor, createSheepColor(enumdyecolor));
        }
        RecipePaintSeal.DYE_TO_RGB.put(EnumDyeColor.WHITE, new float[] { 0.9019608f, 0.9019608f, 0.9019608f });
    }
}
