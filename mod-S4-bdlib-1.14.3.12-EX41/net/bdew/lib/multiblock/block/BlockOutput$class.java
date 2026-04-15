// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.render.ColorHandlers$;
import net.minecraftforge.common.property.IUnlistedProperty;
import scala.Predef$;
import scala.Function1;
import scala.collection.Iterable$;
import scala.Option$;
import scala.collection.Iterable;
import net.bdew.lib.multiblock.tile.TileOutput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import scala.collection.immutable.List$;
import net.bdew.lib.multiblock.render.OutputFaceProperty$;
import scala.collection.immutable.List;

public abstract class BlockOutput$class
{
    public static List getUnlistedProperties(final BlockOutput $this) {
        return (List)$this.net$bdew$lib$multiblock$block$BlockOutput$$super$getUnlistedProperties().$colon$plus((Object)OutputFaceProperty$.MODULE$, List$.MODULE$.canBuildFrom());
    }
    
    public static IExtendedBlockState getExtendedStateFromTE(final BlockOutput $this, final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos, final TileOutput te) {
        final Iterable faces = (Iterable)Option$.MODULE$.option2Iterable(te.getCore()).toIterable().flatMap((Function1)new BlockOutput$$anonfun.BlockOutput$$anonfun$1($this, pos), Iterable$.MODULE$.canBuildFrom());
        return $this.net$bdew$lib$multiblock$block$BlockOutput$$super$getExtendedStateFromTE(state, world, pos, te).withProperty((IUnlistedProperty)OutputFaceProperty$.MODULE$, (Object)faces.toMap(Predef$.MODULE$.$conforms()));
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels(final BlockOutput $this) {
        $this.net$bdew$lib$multiblock$block$BlockOutput$$super$registerItemModels();
        ColorHandlers$.MODULE$.register((BaseBlock)$this, (IBlockColor)new ColorHandler(((BlockModule)$this).resources()));
    }
    
    public static void $init$(final BlockOutput $this) {
    }
}
