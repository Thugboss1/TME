// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.blueprint;

import java.util.Objects;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraft.block.Block;
import net.minecraft.util.NonNullList;
import thaumcraft.api.ThaumcraftApi;
import net.minecraft.item.ItemStack;
import thaumcraft.api.crafting.Part;

public class BlueprintBuilder
{
    public final Part[][][] parts;
    public int cx;
    public int cy;
    public int cz;
    
    public BlueprintBuilder(final int xSize, final int ySize, final int zSize) {
        this.parts = new Part[ySize][][];
        for (int i = 0; i < ySize; ++i) {
            this.parts[i] = new Part[xSize][];
            for (int j = 0; j < xSize; ++j) {
                this.parts[i][j] = new Part[zSize];
            }
        }
    }
    
    public BlueprintBuilder center(final int x, final int y, final int z) {
        this.cx = x;
        this.cy = y;
        this.cz = z;
        return this;
    }
    
    public BlueprintBuilder part(final int x, final int y, final int z, final Object in, final Object out) {
        this.parts[this.parts.length - (y + this.cy) - 1][x + this.cx][z + this.cz] = new Part(in, out);
        return this;
    }
    
    public ThaumcraftApi.BluePrint build(final String research, final ItemStack display) {
        final NonNullList<ItemStack> ings = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Part[][] array : this.parts) {
            final Part[][] p1 = array;
            for (final Part[] array2 : array) {
                final Part[] p2 = array2;
                for (final Part p3 : array2) {
                    if (p3 != null) {
                        final Object o = p3.getSource();
                        if (o instanceof ItemStack) {
                            ings.add((Object)o);
                        }
                        else if (o instanceof Block) {
                            if (o instanceof BlockFluidBase) {
                                ings.add((Object)FluidUtil.getFilledBucket(new FluidStack(((BlockFluidBase)o).getFluid(), 1000)));
                            }
                            else {
                                ings.add((Object)new ItemStack((Block)o));
                            }
                        }
                        else if (o instanceof IBlockState) {
                            ((IBlockState)o).func_177230_c().func_180660_a((IBlockState)o, new Random(), 0);
                        }
                    }
                }
            }
        }
        stackTogether(ings);
        return new ThaumcraftApi.BluePrint(research, display, this.parts, (ItemStack[])ings.toArray((Object[])new ItemStack[ings.size()]));
    }
    
    public static void stackTogether(final NonNullList<ItemStack> stacks) {
        for (int i = 0; i < stacks.size(); ++i) {
            final ItemStack given = (ItemStack)stacks.get(i);
            if (given.func_190926_b()) {
                stacks.remove(0);
                i = 0;
            }
            else {
                for (int j = 0; j < i; ++j) {
                    final ItemStack loc = (ItemStack)stacks.get(j);
                    if (loc.func_77969_a(given) && Objects.equals(loc.func_77978_p(), given.func_77978_p())) {
                        given.func_190917_f(loc.func_190916_E());
                        stacks.remove(j);
                        i = 0;
                        break;
                    }
                }
            }
        }
    }
}
