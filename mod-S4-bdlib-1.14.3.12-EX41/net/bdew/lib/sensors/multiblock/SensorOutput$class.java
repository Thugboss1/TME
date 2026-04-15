// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors.multiblock;

import net.minecraft.block.Block;
import java.util.Locale;
import scala.collection.mutable.StringBuilder;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.collection.immutable.List$;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.collection.mutable.Map;
import net.minecraft.world.IBlockAccess;
import net.bdew.lib.gui.ModelDrawHelper$;
import net.bdew.lib.block.BlockFace;
import net.bdew.lib.gui.DrawTarget;
import net.bdew.lib.gui.BaseRect;
import scala.Function0;
import scala.Function1;
import scala.collection.TraversableLike;
import scala.collection.Seq;
import net.bdew.lib.Misc$;
import scala.math.Ordering;
import scala.collection.immutable.List;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.multiblock.interact.CIOutputFaces;
import scala.Tuple2;
import net.minecraft.tileentity.TileEntity;
import scala.runtime.BoxedUnit;
import net.bdew.lib.sensors.GenericSensorParameter;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.sensors.SensorSystem;

public abstract class SensorOutput$class
{
    public static SensorSystem.SensorSystem$DisabledParameter$ defaultParameter(final SensorOutput $this) {
        return $this.system().DisabledParameter();
    }
    
    public static GenericSensorParameter loadParameter(final SensorOutput $this, final NBTTagCompound tag) {
        return tag.func_74764_b("output") ? $this.new SensorOutputFlowParameter(tag.func_74762_e("output")) : $this.system().DisabledParameter();
    }
    
    public static void saveParameter(final SensorOutput $this, final GenericSensorParameter p, final NBTTagCompound tag) {
        if (p instanceof SensorOutput.SensorOutputFlowParameter && ((SensorOutput.SensorOutputFlowParameter)p).net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer() == $this) {
            final int n = ((SensorOutput.SensorOutputFlowParameter)p).output();
            tag.func_74768_a("output", n);
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else {
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
    }
    
    public static boolean isValidParameter(final SensorOutput $this, final GenericSensorParameter p, final TileEntity obj) {
        final Tuple2 tuple2 = new Tuple2((Object)p, (Object)obj);
        if (tuple2 != null) {
            final GenericSensorParameter genericSensorParameter = (GenericSensorParameter)tuple2._1();
            final TileEntity x = (TileEntity)tuple2._2();
            if (genericSensorParameter instanceof SensorOutput.SensorOutputFlowParameter && ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer() == $this) {
                final int n = ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).output();
                if (x instanceof CIOutputFaces) {
                    return ((CIOutputFaces)x).outputFaces().inverted().isDefinedAt((Object)BoxesRunTime.boxToInteger(n));
                }
            }
        }
        if (tuple2 != null) {
            final GenericSensorParameter genericSensorParameter2;
            final GenericSensorParameter param = genericSensorParameter2 = (GenericSensorParameter)tuple2._1();
            final SensorSystem.SimpleParameter disabledParameter = $this.system().DisabledParameter();
            if (genericSensorParameter2 == null) {
                if (disabledParameter != null) {
                    return false;
                }
            }
            else if (!genericSensorParameter2.equals(disabledParameter)) {
                return false;
            }
            return true;
        }
        return false;
    }
    
    public static boolean getResult(final SensorOutput $this, final GenericSensorParameter param, final TileEntity obj) {
        final Tuple2 tuple2 = new Tuple2((Object)param, (Object)obj);
        if (tuple2 != null) {
            final GenericSensorParameter genericSensorParameter = (GenericSensorParameter)tuple2._1();
            final TileEntity x = (TileEntity)tuple2._2();
            if (genericSensorParameter instanceof SensorOutput.SensorOutputFlowParameter && ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer() == $this) {
                final int n = ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).output();
                if (x instanceof CIOutputFaces) {
                    return $this.getResultFromOutput((CIOutputFaces)x, n);
                }
            }
        }
        return false;
    }
    
    public static GenericSensorParameter paramClicked(final SensorOutput $this, final GenericSensorParameter current, final ItemStack item, final ClickType clickType, final int button, final TileEntity obj) {
        final ClickType pickup = ClickType.PICKUP;
        if (clickType == null) {
            if (pickup != null) {
                return current;
            }
        }
        else if (!clickType.equals(pickup)) {
            return current;
        }
        if ((button == 0 || button == 1) && item.func_190926_b()) {
            final Tuple2 tuple2 = new Tuple2((Object)current, (Object)obj);
            if (tuple2 != null) {
                final GenericSensorParameter genericSensorParameter = (GenericSensorParameter)tuple2._1();
                final TileEntity x = (TileEntity)tuple2._2();
                if (genericSensorParameter instanceof SensorOutput.SensorOutputFlowParameter && ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer() == $this) {
                    final int n = ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).output();
                    if (x instanceof CIOutputFaces) {
                        final List outputs = (List)((CIOutputFaces)x).outputFaces().map().values().toList().sorted((Ordering)Ordering.Ordering$Int$.MODULE$);
                        return outputs.nonEmpty() ? ((button == 0) ? $this.new SensorOutputFlowParameter(BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.nextInSeq((scala.collection.Seq<Integer>)outputs, BoxesRunTime.boxToInteger(n)))) : $this.new SensorOutputFlowParameter(BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.prevInSeq((scala.collection.Seq<Integer>)outputs, BoxesRunTime.boxToInteger(n))))) : $this.system().DisabledParameter();
                    }
                }
            }
            if (tuple2 != null) {
                final TileEntity x2 = (TileEntity)tuple2._2();
                if (x2 instanceof CIOutputFaces) {
                    final CIOutputFaces ciOutputFaces = (CIOutputFaces)x2;
                    return (GenericSensorParameter)((button == 0) ? ((TraversableLike)ciOutputFaces.outputFaces().map().values().toList().sorted((Ordering)Ordering.Ordering$Int$.MODULE$)).headOption().map((Function1)$this.SensorOutputFlowParameter()).getOrElse((Function0)new SensorOutput$$anonfun$paramClicked.SensorOutput$$anonfun$paramClicked$1($this)) : ((GenericSensorParameter)((List)ciOutputFaces.outputFaces().map().values().toList().sorted((Ordering)Ordering.Ordering$Int$.MODULE$)).reverse().headOption().map((Function1)$this.SensorOutputFlowParameter()).getOrElse((Function0)new SensorOutput$$anonfun$paramClicked.SensorOutput$$anonfun$paramClicked$2($this))));
                }
            }
            final GenericSensorParameter disabledParameter = $this.system().DisabledParameter();
            return disabledParameter;
        }
        return current;
    }
    
    @SideOnly(Side.CLIENT)
    public static void drawParameter(final SensorOutput $this, final BaseRect rect, final DrawTarget target, final TileEntity obj, final GenericSensorParameter param) {
        final Tuple2 tuple2 = new Tuple2((Object)param, (Object)obj);
        if (tuple2 != null) {
            final GenericSensorParameter genericSensorParameter = (GenericSensorParameter)tuple2._1();
            final TileEntity te = (TileEntity)tuple2._2();
            if (genericSensorParameter instanceof SensorOutput.SensorOutputFlowParameter && ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer() == $this) {
                final int output = ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).output();
                if (te instanceof CIOutputFaces) {
                    final CIOutputFaces ciOutputFaces = (CIOutputFaces)te;
                    final Map faces = ciOutputFaces.outputFaces().inverted();
                    if (faces.isDefinedAt((Object)BoxesRunTime.boxToInteger(output))) {
                        final BlockFace bf = (BlockFace)faces.apply((Object)BoxesRunTime.boxToInteger(output));
                        ModelDrawHelper$.MODULE$.renderWorldBlockIntoGUI((IBlockAccess)((TileEntity)ciOutputFaces).func_145831_w(), bf.pos(), bf.face(), rect);
                        final BoxedUnit boxedUnit = BoxedUnit.UNIT;
                    }
                    else {
                        final BoxedUnit boxedUnit = BoxedUnit.UNIT;
                    }
                    return;
                }
            }
        }
        target.drawTexture(rect, $this.system().DisabledParameter().texture(), $this.system().DisabledParameter().textureColor());
        final BoxedUnit unit = BoxedUnit.UNIT;
    }
    
    public static List getParamTooltip(final SensorOutput $this, final TileEntity obj, final GenericSensorParameter param) {
        final Tuple2 tuple2 = new Tuple2((Object)param, (Object)obj);
        if (tuple2 != null) {
            final GenericSensorParameter genericSensorParameter = (GenericSensorParameter)tuple2._1();
            final TileEntity te = (TileEntity)tuple2._2();
            if (genericSensorParameter instanceof SensorOutput.SensorOutputFlowParameter && ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer() == $this) {
                final int output = ((SensorOutput.SensorOutputFlowParameter)genericSensorParameter).output();
                if (te instanceof CIOutputFaces) {
                    final CIOutputFaces ciOutputFaces = (CIOutputFaces)te;
                    final Map faces = ciOutputFaces.outputFaces().inverted();
                    List list = List$.MODULE$.empty();
                    list = (List)list.$colon$plus((Object)Misc$.MODULE$.toLocal((String)ciOutputFaces.resources().unlocalizedOutputName().apply((Object)BoxesRunTime.boxToInteger(output))), List$.MODULE$.canBuildFrom());
                    if (faces.isDefinedAt((Object)BoxesRunTime.boxToInteger(output))) {
                        final BlockFace bf = (BlockFace)faces.apply((Object)BoxesRunTime.boxToInteger(output));
                        final Block block = ((TileEntity)ciOutputFaces).func_145831_w().func_180495_p(bf.pos()).func_177230_c();
                        list = (List)list.$colon$plus((Object)block.func_149732_F(), List$.MODULE$.canBuildFrom());
                        list = (List)list.$colon$plus((Object)new StringOps(Predef$.MODULE$.augmentString("%d, %d, %d - %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(bf.x()), BoxesRunTime.boxToInteger(bf.y()), BoxesRunTime.boxToInteger(bf.z()), Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"bdlib.multiblock.face.").append((Object)bf.face().toString().toLowerCase(Locale.US)).toString()) })), List$.MODULE$.canBuildFrom());
                    }
                    return list;
                }
            }
        }
        return $this.net$bdew$lib$sensors$multiblock$SensorOutput$$super$getParamTooltip(obj, param);
    }
    
    public static void $init$(final SensorOutput $this) {
    }
}
