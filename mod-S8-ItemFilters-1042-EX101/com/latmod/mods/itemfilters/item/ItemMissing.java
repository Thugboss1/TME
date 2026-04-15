// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemMissing extends Item
{
    public ItemMissing() {
        this.func_77625_d(1);
    }
    
    private static ItemStack getContainedStack(final ItemStack stack) {
        return stack.func_77942_o() ? ItemStackSerializer.read(stack.func_77978_p().func_74781_a("item")) : ItemStack.field_190927_a;
    }
    
    public static ItemStack read(@Nullable final NBTBase nbt) {
        if (nbt == null || nbt.func_82582_d()) {
            return ItemStack.field_190927_a;
        }
        if (nbt instanceof NBTTagCompound && ((NBTTagCompound)nbt).func_186856_d() == 1 && ((NBTTagCompound)nbt).func_150297_b("item", 10)) {
            return read((NBTBase)((NBTTagCompound)nbt).func_74775_l("item"));
        }
        final ItemStack stack = ItemStackSerializer.read(nbt);
        if (stack.func_77973_b() == ItemFiltersItems.MISSING) {
            final ItemStack stack2 = getContainedStack(stack);
            if (!stack2.func_190926_b()) {
                return stack2;
            }
        }
        else if (stack.func_190926_b()) {
            final ItemStack stack2 = new ItemStack(ItemFiltersItems.MISSING);
            stack2.func_77983_a("item", nbt.func_74737_b());
            return stack2;
        }
        return stack;
    }
    
    public static NBTBase write(final ItemStack stack, final boolean forceCompound) {
        if (stack.func_77973_b() != ItemFiltersItems.MISSING) {
            return ItemStackSerializer.write(stack, forceCompound);
        }
        final NBTBase base = stack.func_77942_o() ? stack.func_77978_p().func_74781_a("item") : null;
        if (!forceCompound) {
            return (NBTBase)((base == null || base.func_82582_d()) ? new NBTTagString("") : base);
        }
        if (base instanceof NBTTagCompound) {
            return base;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        if (base != null && !base.func_82582_d()) {
            nbt.func_74782_a("item", base);
        }
        return (NBTBase)nbt;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean isSelected) {
        if (!(entity instanceof EntityPlayer) || world.func_82737_E() % 100L != 65L) {
            return;
        }
        final ItemStack stack2 = getContainedStack(stack);
        if (!stack2.func_190926_b()) {
            if (!world.field_72995_K) {
                ItemHandlerHelper.giveItemToPlayer((EntityPlayer)entity, stack2, slot);
            }
            stack.func_190918_g(1);
        }
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return !getContainedStack(stack).func_190926_b();
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.EPIC;
    }
    
    public String func_77653_i(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return super.func_77653_i(stack);
        }
        final NBTBase nbt = stack.func_77978_p().func_74781_a("item");
        if (nbt == null || nbt.func_82582_d()) {
            return super.func_77653_i(stack);
        }
        final ItemStack stack2 = ItemStackSerializer.read(nbt);
        int meta = 0;
        int count = 1;
        ResourceLocation name;
        if (!stack2.func_190926_b()) {
            name = stack2.func_77973_b().getRegistryName();
            count = stack2.func_190916_E();
            meta = stack2.func_77960_j();
        }
        else {
            NBTTagCompound nbt2;
            if (nbt instanceof NBTTagString) {
                nbt2 = new NBTTagCompound();
                nbt2.func_74782_a("item", nbt);
            }
            else {
                nbt2 = (NBTTagCompound)nbt;
            }
            if (nbt2.func_150297_b("item", 8)) {
                final String[] sa = nbt2.func_74779_i("item").split(" ", 4);
                name = new ResourceLocation(sa[0]);
                if (sa.length >= 2) {
                    count = MathHelper.func_82715_a(sa[1], 1);
                }
                if (sa.length >= 3) {
                    meta = ((sa[2].charAt(0) == '*') ? 32767 : MathHelper.func_82715_a(sa[2], 0));
                }
            }
            else {
                name = new ResourceLocation(nbt2.func_74779_i("id"));
                count = nbt2.func_74771_c("Count");
                meta = nbt2.func_74765_d("Damage");
            }
        }
        final StringBuilder out = new StringBuilder();
        if (count > 1) {
            out.append(TextFormatting.YELLOW);
            out.append(count);
            out.append(TextFormatting.DARK_GRAY);
            out.append('x');
        }
        out.append(TextFormatting.AQUA);
        out.append(name.func_110624_b());
        out.append(TextFormatting.DARK_GRAY);
        out.append(':');
        out.append(TextFormatting.GOLD);
        out.append(name.func_110623_a());
        if (meta > 0) {
            out.append(TextFormatting.DARK_GRAY);
            out.append('@');
            out.append(TextFormatting.GRAY);
            out.append(meta);
        }
        return out.toString();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (stack.func_77942_o() && stack.func_77978_p().func_74781_a("item") != null) {
            tooltip.add(TextFormatting.LIGHT_PURPLE + super.func_77653_i(stack));
        }
    }
}
