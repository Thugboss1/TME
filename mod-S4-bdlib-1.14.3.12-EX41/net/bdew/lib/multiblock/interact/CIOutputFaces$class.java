// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.interact;

import scala.Function0;
import scala.runtime.BoxedUnit;
import scala.runtime.AbstractFunction0$mcV$sp;
import scala.Serializable;
import net.bdew.lib.multiblock.data.DataSlotOutputConfig;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.multiblock.data.DataSlotBlockFaceMap;
import net.bdew.lib.multiblock.data.DataSlotOutputConfig$;
import net.bdew.lib.multiblock.tile.TileModule;
import net.minecraft.entity.player.EntityPlayer;
import scala.collection.mutable.Map;
import scala.runtime.NonLocalReturnControl;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.tileentity.TileEntity;
import scala.Function1;
import scala.runtime.RichInt$;
import scala.runtime.BoxesRunTime;
import scala.collection.mutable.StringBuilder;
import scala.Predef$;
import net.bdew.lib.multiblock.data.DataSlotBlockFaceMap$;
import net.bdew.lib.block.BlockFace;
import net.bdew.lib.multiblock.data.OutputConfig;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

public abstract class CIOutputFaces$class
{
    public static int newOutput(final CIOutputFaces $this, final BlockPos bp, final EnumFacing face, final OutputConfig cfg) {
        final Object o = new Object();
        try {
            final BlockFace bf = new BlockFace(bp, face);
            if (DataSlotBlockFaceMap$.MODULE$.dataSlotBlockFaceMap2map($this.outputFaces()).contains((Object)bf)) {
                Predef$.MODULE$.println((Object)new StringBuilder().append((Object)"Adding already registered output??? ").append((Object)bf.toString()).toString());
                return BoxesRunTime.unboxToInt(DataSlotBlockFaceMap$.MODULE$.dataSlotBlockFaceMap2map($this.outputFaces()).apply((Object)bf));
            }
            final Map rv = $this.outputFaces().inverted();
            RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), $this.maxOutputs()).withFilter((Function1)new CIOutputFaces$$anonfun$newOutput.CIOutputFaces$$anonfun$newOutput$1($this, rv)).foreach((Function1)new CIOutputFaces$$anonfun$newOutput.CIOutputFaces$$anonfun$newOutput$2($this, bf, o, cfg));
            final EntityPlayer pl = ((TileEntity)$this).func_145831_w().func_184137_a((double)bf.x(), (double)bf.y(), (double)bf.z(), 10.0, false);
            if (pl != null) {
                pl.func_146105_b((ITextComponent)new TextComponentTranslation("bdlib.multiblock.toomanyoutputs", new Object[0]), true);
            }
            return -1;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() == o) {
                return nonLocalReturnControl.value$mcI$sp();
            }
            throw nonLocalReturnControl;
        }
    }
    
    public static void moduleRemoved(final CIOutputFaces $this, final TileModule module) {
        DataSlotBlockFaceMap$.MODULE$.dataSlotBlockFaceMap2map($this.outputFaces()).withFilter((Function1)new CIOutputFaces$$anonfun$moduleRemoved.CIOutputFaces$$anonfun$moduleRemoved$1($this)).withFilter((Function1)new CIOutputFaces$$anonfun$moduleRemoved.CIOutputFaces$$anonfun$moduleRemoved$2($this, module)).foreach((Function1)new CIOutputFaces$$anonfun$moduleRemoved.CIOutputFaces$$anonfun$moduleRemoved$3($this));
        $this.outputFaces().updated();
        $this.outputConfig().updated();
        $this.net$bdew$lib$multiblock$interact$CIOutputFaces$$super$moduleRemoved(module);
    }
    
    public static void doOutputs(final CIOutputFaces $this) {
        DataSlotBlockFaceMap$.MODULE$.dataSlotBlockFaceMap2map($this.outputFaces()).withFilter((Function1)new CIOutputFaces$$anonfun$doOutputs.CIOutputFaces$$anonfun$doOutputs$1($this)).foreach((Function1)new CIOutputFaces$$anonfun$doOutputs.CIOutputFaces$$anonfun$doOutputs$2($this));
    }
    
    public static void removeOutput(final CIOutputFaces $this, final BlockPos bp, final EnumFacing face) {
        final BlockFace bf = new BlockFace(bp, face);
        DataSlotOutputConfig$.MODULE$.dataSlotOutputConfig2map($this.outputConfig()).$minus$eq(DataSlotBlockFaceMap$.MODULE$.dataSlotBlockFaceMap2map($this.outputFaces()).apply((Object)bf));
        DataSlotBlockFaceMap$.MODULE$.dataSlotBlockFaceMap2map($this.outputFaces()).$minus$eq((Object)bf);
        $this.outputFaces().updated();
    }
    
    public static void $init$(final CIOutputFaces $this) {
        $this.net$bdew$lib$multiblock$interact$CIOutputFaces$_setter_$outputFaces_$eq(new DataSlotBlockFaceMap("outputs", $this));
        $this.net$bdew$lib$multiblock$interact$CIOutputFaces$_setter_$outputConfig_$eq(new DataSlotOutputConfig("cfg", $this, $this.maxOutputs()));
        $this.serverTick().listen((Function0<BoxedUnit>)new Serializable() {
            public final void apply() {
                this.apply$mcV$sp();
            }
            
            public void apply$mcV$sp() {
                $this.doOutputs();
            }
        });
    }
}
