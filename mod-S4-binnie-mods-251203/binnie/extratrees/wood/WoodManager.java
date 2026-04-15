// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.wood;

import java.util.Iterator;
import java.util.HashMap;
import binnie.extratrees.wood.planks.ForestryPlanks;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.init.Items;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.init.Blocks;
import binnie.extratrees.wood.planks.VanillaPlanks;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.extratrees.modules.ModuleWood;
import javax.annotation.Nullable;
import binnie.extratrees.blocks.decor.FenceDescription;
import binnie.extratrees.blocks.decor.FenceType;
import binnie.design.api.IDesignMaterial;
import binnie.extratrees.wood.planks.ExtraTreePlanks;
import binnie.extratrees.api.CarpentryManager;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.core.utils.Translator;
import forestry.api.arboriculture.IWoodType;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.item.ItemStack;
import java.util.Map;
import binnie.extratrees.wood.planks.IPlankType;
import java.util.List;

public class WoodManager
{
    private static List<IPlankType> PLANK_TYPES;
    private static Map<IPlankType, ItemStack> PLANKS_STACKS;
    
    public static String getDisplayName(final IWoodTyped wood, final IWoodType woodType) {
        final WoodBlockKind blockKind = wood.getBlockKind();
        if (woodType instanceof EnumETLog || woodType instanceof EnumShrubLog) {
            final String customUnlocalizedName = "tile.et." + blockKind + "." + woodType + ".name";
            String displayName;
            if (Translator.canTranslateToLocal(customUnlocalizedName)) {
                displayName = Translator.translateToLocal(customUnlocalizedName);
            }
            else {
                final String woodGrammar = Translator.translateToLocal("for." + blockKind + ".grammar");
                final String woodTypeName = Translator.translateToLocal("et.trees.woodType." + woodType);
                displayName = woodGrammar.replaceAll("%TYPE", woodTypeName);
            }
            if (wood.isFireproof()) {
                displayName = Translator.translateToLocalFormatted("tile.for.fireproof", new Object[] { displayName });
            }
            return displayName;
        }
        throw new IllegalArgumentException("Unknown wood type: " + woodType);
    }
    
    public static IPlankType getPlankType(final int index) {
        final IDesignMaterial wood = CarpentryManager.carpentryInterface.getWoodMaterial(index);
        if (wood instanceof IPlankType) {
            return (IPlankType)wood;
        }
        return ExtraTreePlanks.Fir;
    }
    
    public static int getPlankTypeIndex(final IPlankType type) {
        final int index = CarpentryManager.carpentryInterface.getCarpentryWoodIndex(type);
        return Math.max(index, 0);
    }
    
    @Nullable
    public static FenceType getFenceType(final ItemStack stack) {
        final FenceDescription desc = getFenceDescription(stack);
        return (desc == null) ? null : desc.getFenceType();
    }
    
    @Nullable
    public static FenceDescription getFenceDescription(final ItemStack stack) {
        if (stack.func_77973_b() == Item.func_150898_a((Block)ModuleWood.blockMultiFence)) {
            final int damage = TileEntityMetadata.getItemDamage(stack);
            return getFenceDescription(damage);
        }
        return null;
    }
    
    public static FenceDescription getFenceDescription(final int meta) {
        return new FenceDescription(meta);
    }
    
    public static FenceType getFenceType(final int meta) {
        return getFenceDescription(meta).getFenceType();
    }
    
    public static ItemStack getGate(final IPlankType plank) {
        if (plank == VanillaPlanks.OAK) {
            return new ItemStack(Blocks.field_180390_bo);
        }
        return TreeManager.woodAccess.getStack(plank.getWoodType(), WoodBlockKind.FENCE_GATE, false);
    }
    
    public static ItemStack getDoor(final IPlankType plank) {
        if (plank == VanillaPlanks.OAK) {
            return new ItemStack(Items.field_179570_aq);
        }
        if (plank == VanillaPlanks.BIRCH) {
            return new ItemStack(Items.field_179568_as);
        }
        if (plank == VanillaPlanks.SPRUCE) {
            return new ItemStack(Items.field_179569_ar);
        }
        if (plank == VanillaPlanks.BIG_OAK) {
            return new ItemStack(Items.field_179571_av);
        }
        if (plank == VanillaPlanks.JUNGLE) {
            return new ItemStack(Items.field_179567_at);
        }
        if (plank == VanillaPlanks.ACACIA) {
            return new ItemStack(Items.field_179572_au);
        }
        return TreeManager.woodAccess.getStack(plank.getWoodType(), WoodBlockKind.DOOR, false);
    }
    
    public static ItemStack getFence(final IPlankType plank, final FenceType type, final int amount) {
        return getFence(plank, plank, type, amount);
    }
    
    public static ItemStack getFence(final IPlankType plank, final IPlankType plank2, final FenceType type, final int amount) {
        final int ord = type.ordinal();
        final int i = getPlankTypeIndex(plank) + 256 * ord;
        final ItemStack stack = TileEntityMetadata.getItemStack((Block)ModuleWood.blockMultiFence, i + 65536 * getPlankTypeIndex(plank2));
        stack.func_190920_e(amount);
        return stack;
    }
    
    public static List<IPlankType> getAllPlankTypes() {
        if (WoodManager.PLANK_TYPES == null) {
            Collections.addAll(WoodManager.PLANK_TYPES = new ArrayList<IPlankType>(), ExtraTreePlanks.VALUES);
            Collections.addAll(WoodManager.PLANK_TYPES, ForestryPlanks.values());
            Collections.addAll(WoodManager.PLANK_TYPES, VanillaPlanks.values());
        }
        return WoodManager.PLANK_TYPES;
    }
    
    public static Map<IPlankType, ItemStack> getAllPlankStacks() {
        if (WoodManager.PLANKS_STACKS == null) {
            WoodManager.PLANKS_STACKS = new HashMap<IPlankType, ItemStack>();
            for (final IPlankType type : getAllPlankTypes()) {
                WoodManager.PLANKS_STACKS.put(type, type.getStack(false));
            }
        }
        return WoodManager.PLANKS_STACKS;
    }
    
    public static Collection<ItemStack> getAllPlankStacks(final IPlankType type) {
        final Map<IPlankType, ItemStack> planks = new HashMap<IPlankType, ItemStack>(getAllPlankStacks());
        planks.remove(type);
        return planks.values();
    }
    
    @Nullable
    public static IPlankType getPlankType(final ItemStack itemStack) {
        for (final IPlankType type : getAllPlankTypes()) {
            if (type.getStack(false).func_77969_a(itemStack)) {
                return type;
            }
        }
        return null;
    }
}
