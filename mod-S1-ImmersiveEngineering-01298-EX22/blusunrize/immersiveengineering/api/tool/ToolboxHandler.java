// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import java.util.ArrayList;
import net.minecraft.item.ItemTool;
import net.minecraft.item.ItemFood;
import blusunrize.immersiveengineering.api.energy.wires.IWireCoil;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraft.world.World;
import java.util.function.BiPredicate;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import java.util.List;

public class ToolboxHandler
{
    private static final List<Predicate<ItemStack>> tools;
    private static final List<Predicate<ItemStack>> foods;
    private static final List<BiPredicate<ItemStack, World>> wiring;
    
    public static boolean isTool(final ItemStack s) {
        for (final Predicate<ItemStack> p : ToolboxHandler.tools) {
            if (p.test(s)) {
                return true;
            }
        }
        return false;
    }
    
    public static void addToolType(final Predicate<ItemStack> in) {
        ToolboxHandler.tools.add(in);
    }
    
    public static boolean isFood(final ItemStack s) {
        for (final Predicate<ItemStack> p : ToolboxHandler.foods) {
            if (p.test(s)) {
                return true;
            }
        }
        return false;
    }
    
    public static void addFoodType(final Predicate<ItemStack> in) {
        ToolboxHandler.foods.add(in);
    }
    
    public static boolean isWiring(final ItemStack s, final World w) {
        for (final BiPredicate<ItemStack, World> p : ToolboxHandler.wiring) {
            if (p.test(s, w)) {
                return true;
            }
        }
        return false;
    }
    
    public static void addWiringType(final BiPredicate<ItemStack, World> in) {
        ToolboxHandler.wiring.add(in);
    }
    
    static {
        tools = new ArrayList<Predicate<ItemStack>>();
        foods = new ArrayList<Predicate<ItemStack>>();
        wiring = new ArrayList<BiPredicate<ItemStack, World>>();
        ToolboxHandler.tools.add(s -> s.func_77973_b() instanceof ITool && ((ITool)s.func_77973_b()).isTool(s));
        ToolboxHandler.tools.add(s -> s.func_77973_b() instanceof ItemTool);
        ToolboxHandler.foods.add(s -> s.func_77973_b() instanceof ItemFood);
        ToolboxHandler.wiring.add((s, w) -> s.func_77973_b() instanceof IWireCoil);
        ToolboxHandler.wiring.add((s, w) -> {
            final Block b = Block.func_149634_a(s.func_77973_b());
            final int meta = s.func_77952_i();
            final IBlockState defaultState = (b == null) ? null : b.func_176203_a(meta);
            return b != null && b.hasTileEntity(defaultState) && b.createTileEntity(w, defaultState) instanceof IImmersiveConnectable;
        });
    }
}
