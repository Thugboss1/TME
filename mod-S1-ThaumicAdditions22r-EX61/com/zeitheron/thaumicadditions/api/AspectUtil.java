// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import java.util.List;
import java.util.ArrayList;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import thaumcraft.common.items.resources.ItemCrystalEssence;
import thaumcraft.common.items.consumables.ItemPhial;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;

public class AspectUtil
{
    public static boolean containsAll(final AspectList list, final AspectList aspects) {
        return getMissing(list, aspects).visSize() == 0;
    }
    
    public static AspectList getMissing(final AspectList list, final AspectList required) {
        final AspectList al = new AspectList();
        for (final Aspect a : required.getAspects()) {
            if (list.getAmount(a) < required.getAmount(a)) {
                al.add(a, required.getAmount(a) - list.getAmount(a));
            }
        }
        return al;
    }
    
    public static int getColor(final AspectList al, final boolean calcCount) {
        if (al != null && al.visSize() > 0) {
            final Aspect[] all = al.getAspects();
            final int total = calcCount ? al.visSize() : all.length;
            float r = 0.0f;
            float g = 0.0f;
            float b = 0.0f;
            for (final Aspect a : all) {
                final float mult = calcCount ? ((float)al.getAmount(a)) : 1.0f;
                final int rgb = a.getColor();
                r += ColorHelper.getRed(rgb) * mult;
                g += ColorHelper.getGreen(rgb) * mult;
                b += ColorHelper.getBlue(rgb) * mult;
            }
            r /= total;
            g /= total;
            b /= total;
            return ColorHelper.packRGB(r, g, b);
        }
        return 16777215;
    }
    
    public static ItemStack salt(final Aspect a) {
        return salt(new AspectList().add(a, 1));
    }
    
    public static ItemStack salt(final AspectList list) {
        return salt(list, 1);
    }
    
    public static ItemStack crystalEssence(final Aspect a) {
        return crystalEssence(a, 1);
    }
    
    public static ItemStack phial(final Aspect a) {
        return phial(a, 1);
    }
    
    public static ItemStack phial(final Aspect a, final int count) {
        return phial(a, count, 10);
    }
    
    public static ItemStack salt(final Aspect a, final int count) {
        return salt(new AspectList().add(a, 1), count);
    }
    
    public static ItemStack salt(final AspectList list, final int count) {
        final ItemStack i = new ItemStack((Item)ItemsTAR.SALT_ESSENCE, count);
        ItemsTAR.SALT_ESSENCE.setAspects(i, list);
        return i;
    }
    
    public static ItemStack phial(final Aspect a, final int count, final int aspectPerPhial) {
        if (a == null) {
            return new ItemStack(ItemsTC.phial, count, 0);
        }
        final ItemStack i = new ItemStack(ItemsTC.phial, count, 1);
        ((ItemPhial)ItemsTC.phial).setAspects(i, new AspectList().add(a, aspectPerPhial));
        return i;
    }
    
    public static ItemStack crystalEssence(final Aspect a, final int count) {
        final ItemStack is = new ItemStack(ItemsTC.crystalEssence, count);
        ((ItemCrystalEssence)ItemsTC.crystalEssence).setAspects(is, new AspectList().add(a, 1));
        return is;
    }
    
    public static ItemStack crystalBlock(final Aspect a) {
        final ItemStack is = new ItemStack((Block)BlocksTAR.CRYSTAL_BLOCK);
        is.func_77982_d(new NBTTagCompound());
        is.func_77978_p().func_74778_a("Aspect", a.getTag());
        return is;
    }
    
    public static ItemStack sealSymbol(final Aspect a, final int count) {
        return ItemSealSymbol.createItem(a, count);
    }
    
    public static ItemStack sealSymbol(final Aspect a) {
        return sealSymbol(a, 1);
    }
    
    public static Aspect getAspectFromCrystalBlockStack(final ItemStack is) {
        if (is.func_77942_o() && is.func_77978_p().func_150297_b("Aspect", 8)) {
            final Aspect a = Aspect.getAspect(is.func_77978_p().func_74779_i("Aspect"));
            if (a != null) {
                return a;
            }
        }
        return cycleRandomAspect();
    }
    
    public static Aspect cycleRandomAspect() {
        final List<Aspect> al = new ArrayList<Aspect>(Aspect.aspects.values());
        return al.get((int)(System.currentTimeMillis() % (al.size() * 1000L) / 1000L));
    }
    
    public static NBTTagCompound writeALToNBT(final AspectList list, final NBTTagCompound nbt) {
        if (list != null) {
            list.writeToNBT(nbt);
        }
        return nbt;
    }
    
    public static AspectList primals(final int i) {
        return new AspectList().add(Aspect.AIR, i).add(Aspect.WATER, i).add(Aspect.ORDER, i).add(Aspect.ENTROPY, i).add(Aspect.FIRE, i).add(Aspect.EARTH, i);
    }
}
