// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import java.util.Iterator;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class ItemSealSymbol extends Item
{
    public static final ResourceLocation[] TEXTURES;
    
    public ItemSealSymbol() {
        this.func_77625_d(16);
        this.func_77655_b("seal_symbol");
        ItemSealSymbol.TEXTURES[0] = new ResourceLocation("thaumadditions", "textures/misc/seal_0.png");
        ItemSealSymbol.TEXTURES[1] = new ResourceLocation("thaumadditions", "textures/misc/seal_1.png");
        ItemSealSymbol.TEXTURES[2] = new ResourceLocation("thaumadditions", "textures/misc/seal_2.png");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final Aspect a : Aspect.aspects.values()) {
                items.add((Object)AspectUtil.sealSymbol(a));
            }
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        return super.func_77653_i(stack).replace("@ASPECT", AspectUtil.getAspectFromCrystalBlockStack(stack).getName());
    }
    
    public static Aspect getAspect(final ItemStack stack) {
        return AspectUtil.getAspectFromCrystalBlockStack(stack);
    }
    
    public static ItemStack createItem(final Aspect aspect, final int quantity) {
        final ItemStack s = new ItemStack((Item)ItemsTAR.SEAL_SYMBOL, quantity);
        s.func_77982_d(new NBTTagCompound());
        s.func_77978_p().func_74778_a("Aspect", aspect.getTag());
        return s;
    }
    
    public static boolean doesRotate(final Aspect a, final TileSeal seal, final int index) {
        return index == 2;
    }
    
    public static int getColorMultiplier(final Aspect a, final TileSeal seal, final int index) {
        return seal.getSymbol(index).getColor();
    }
    
    public static ResourceLocation getTexture(final Aspect a, final TileSeal seal, final int index) {
        return ItemSealSymbol.TEXTURES[index];
    }
    
    public static String getRender(final Aspect a, final TileSeal seal, final int index) {
        return "com.zeitheron.thaumicadditions.client.seal.TARSealRenders.renderStandart";
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean renderSymbol(final Aspect a, final TileSeal seal, final double x, final double y, final double z, final float partialTicks, final int index) {
        Method render = null;
        try {
            final String patz = getRender(a, seal, index);
            final int i = patz.lastIndexOf(".");
            final String claz = patz.substring(0, i);
            final String meth = patz.substring(i + 1, patz.length());
            render = Class.forName(claz).getDeclaredMethod(meth, TileSeal.class, Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Integer.TYPE);
            render.setAccessible(true);
            if (!Modifier.isStatic(render.getModifiers())) {
                return false;
            }
        }
        catch (final Throwable err) {
            err.printStackTrace();
            return false;
        }
        try {
            render.invoke(null, seal, x, y, z, partialTicks, index);
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    static {
        TEXTURES = new ResourceLocation[3];
    }
}
