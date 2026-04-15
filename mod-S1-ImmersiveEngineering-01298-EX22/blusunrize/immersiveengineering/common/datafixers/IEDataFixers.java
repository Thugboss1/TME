// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.datafixers;

import java.util.Iterator;
import java.lang.reflect.Method;
import java.util.Set;
import net.minecraftforge.common.util.ModFixs;
import net.minecraftforge.common.util.CompoundDataFixer;
import java.lang.reflect.InvocationTargetException;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import com.google.common.collect.ImmutableSet;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityDieselGenerator;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityExcavator;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurretChem;
import net.minecraft.util.datafix.walkers.ItemStackDataLists;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityChargingStation;
import net.minecraft.util.datafix.walkers.ItemStackData;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMetalPress;
import net.minecraft.util.datafix.IDataWalker;
import net.minecraft.util.datafix.IFixableData;
import net.minecraft.util.datafix.IFixType;
import net.minecraft.util.datafix.FixTypes;
import net.minecraftforge.fml.common.FMLCommonHandler;

public class IEDataFixers
{
    public static void register() {
        final CompoundDataFixer fixer = FMLCommonHandler.instance().getDataFixer();
        final ModFixs fixs = fixer.init("immersiveengineering", 1);
        fixs.registerFix((IFixType)FixTypes.ITEM_INSTANCE, (IFixableData)new DataFixerHammerCutterDamage());
        fixer.func_188255_a((IFixType)FixTypes.ITEM_INSTANCE, (IDataWalker)new IEItemFixWalker());
        fixer.func_188255_a((IFixType)FixTypes.BLOCK_ENTITY, (IDataWalker)new ItemStackData((Class)TileEntityMetalPress.class, new String[] { "mold" }));
        fixer.func_188255_a((IFixType)FixTypes.BLOCK_ENTITY, (IDataWalker)new ItemStackData((Class)TileEntityChargingStation.class, new String[] { "inventory" }));
        fixer.func_188255_a((IFixType)FixTypes.BLOCK_ENTITY, (IDataWalker)new ItemStackDataLists((Class)TileEntityCrusher.class, new String[] { "inputs" }));
        fixer.func_188255_a((IFixType)FixTypes.BLOCK_ENTITY, (IDataWalker)new AssemblerPatternWalker());
        fixer.func_188255_a((IFixType)FixTypes.BLOCK_ENTITY, (IDataWalker)new BottlingQueueWalker());
        try {
            final Set<Class<? extends TileEntity>> specialCases = (Set<Class<? extends TileEntity>>)ImmutableSet.of((Object)TileEntityTurretChem.class, (Object)TileEntityExcavator.class, (Object)TileEntityMetalPress.class, (Object)TileEntityDieselGenerator.class, (Object)TileEntityCrusher.class, (Object)TileEntityChargingStation.class, (Object[])new Class[0]);
            final Method isInWorld = TileEntityMultiblockMetal.class.getMethod("isInWorldProcessingMachine", (Class<?>[])new Class[0]);
            for (final Class<? extends TileEntity> cl : IEContent.registeredIETiles) {
                if (TileEntityMultiblockMetal.class.isAssignableFrom(cl)) {
                    final Object te = cl.newInstance();
                    if (isInWorld.invoke(te, new Object[0])) {
                        fixer.func_188255_a((IFixType)FixTypes.BLOCK_ENTITY, (IDataWalker)new MultiblockProcessWalker(cl));
                    }
                }
                if (IIEInventory.class.isAssignableFrom(cl) && !specialCases.contains(cl)) {
                    fixer.func_188255_a((IFixType)FixTypes.BLOCK_ENTITY, (IDataWalker)new ItemStackDataLists((Class)cl, new String[] { "inventory" }));
                }
            }
        }
        catch (final NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
