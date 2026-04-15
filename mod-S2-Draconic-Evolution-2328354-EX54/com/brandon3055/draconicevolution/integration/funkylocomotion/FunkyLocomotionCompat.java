// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.funkylocomotion;

import codechicken.lib.reflect.ReflectionManager;
import codechicken.lib.reflect.ObfMapping;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorPedestal;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorReceptacle;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePortal;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collections;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.funkylocomotion.api.IMoveFactory;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import com.rwtema.funkylocomotion.api.FunkyCapabilities;
import org.apache.commons.lang3.Validate;
import com.rwtema.funkylocomotion.api.FunkyRegistry;
import com.rwtema.funkylocomotion.compat.ModCompat;
import com.rwtema.funkylocomotion.compat.CompatHandler;

@ModCompat(modid = "draconicevolution")
public class FunkyLocomotionCompat extends CompatHandler
{
    private static WrappedMoveFactory moveFactory;
    
    public void init() {
        ((FunkyRegistry)Validate.notNull((Object)FunkyRegistry.INSTANCE)).registerProxy((Object)IMovableStructure.class, FunkyCapabilities.ADV_STICKY_BLOCK, (Object)((world, pos) -> {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof IMovableStructure) {
                return ((IMovableStructure)tile).getBlocksForFrameMove();
            }
            return Collections.emptyList();
        }));
        ((FunkyRegistry)Validate.notNull((Object)FunkyRegistry.INSTANCE)).registerProxy((Object)IMovableStructure.class, FunkyCapabilities.MOVE_CHECK, (Object)((world, pos, @Nullable profile) -> {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof IMovableStructure) {
                return ((IMovableStructure)tile).canMove();
            }
            return EnumActionResult.FAIL;
        }));
        ((FunkyRegistry)Validate.notNull((Object)FunkyRegistry.INSTANCE)).registerMoveFactoryBlock((Block)DEFeatures.dislocatorReceptacle, (IMoveFactory)FunkyLocomotionCompat.moveFactory);
        ((FunkyRegistry)Validate.notNull((Object)FunkyRegistry.INSTANCE)).registerMoveFactoryBlock((Block)DEFeatures.portal, (IMoveFactory)FunkyLocomotionCompat.moveFactory);
        ((FunkyRegistry)Validate.notNull((Object)FunkyRegistry.INSTANCE)).registerMoveFactoryBlock((Block)DEFeatures.dislocatorPedestal, (IMoveFactory)FunkyLocomotionCompat.moveFactory);
    }
    
    static {
        FunkyLocomotionCompat.moveFactory = new WrappedMoveFactory();
    }
    
    public static class WrappedMoveFactory implements IMoveFactory
    {
        private static IMoveFactory parent;
        
        public NBTTagCompound destroyBlock(final World world, final BlockPos pos) {
            return WrappedMoveFactory.parent.destroyBlock(world, pos);
        }
        
        public boolean recreateBlock(final World world, final BlockPos pos, final NBTTagCompound tag) {
            WrappedMoveFactory.parent.recreateBlock(world, pos, tag);
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TilePortal) {
                ((TilePortal)tile).frameMoving = true;
            }
            else if (tile instanceof TileDislocatorReceptacle) {
                ((TileDislocatorReceptacle)tile).frameMoving = true;
            }
            else if (tile instanceof TileDislocatorPedestal) {
                ((TileDislocatorPedestal)tile).checkIn();
            }
            return true;
        }
        
        static {
            final ObfMapping mapping = new ObfMapping("com/rwtema/funkylocomotion/factory/FactoryRegistry", "getDefaultFactory", "()Lcom/rwtema/funkylocomotion/api/IMoveFactory;");
            WrappedMoveFactory.parent = (IMoveFactory)ReflectionManager.callMethod(mapping, (Class)IMoveFactory.class, (Object)null, new Object[0]);
        }
    }
}
