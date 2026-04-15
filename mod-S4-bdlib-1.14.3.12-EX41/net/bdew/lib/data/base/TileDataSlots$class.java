// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import scala.Function1;
import scala.runtime.BoxedUnit;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.bdew.lib.tile.TileExtended;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public abstract class TileDataSlots$class
{
    public static World getWorldObject(final TileDataSlots $this) {
        return ((TileEntity)$this).func_145831_w();
    }
    
    public static void dataSlotChanged(final TileDataSlots $this, final DataSlot slot) {
        if (((TileEntity)$this).func_145831_w() != null) {
            if (slot.updateKind().contains((Object)UpdateKind$.MODULE$.GUI())) {
                $this.lastChange_$eq(((TileEntity)$this).func_145831_w().func_82737_E());
            }
            if (!((TileEntity)$this).func_145831_w().field_72995_K && slot.updateKind().contains((Object)UpdateKind$.MODULE$.WORLD())) {
                ((TileExtended)$this).sendUpdateToClients();
            }
            if (slot.updateKind().contains((Object)UpdateKind$.MODULE$.SAVE())) {
                ((TileEntity)$this).func_145831_w().func_175646_b(((TileEntity)$this).func_174877_v(), (TileEntity)$this);
            }
        }
    }
    
    public static SPacketUpdateTileEntity getDataSlotPacket(final TileDataSlots $this) {
        final NBTTagCompound tag = new NBTTagCompound();
        $this.doSave(UpdateKind$.MODULE$.GUI(), tag);
        return new SPacketUpdateTileEntity(((TileEntity)$this).func_174877_v(), 2, tag);
    }
    
    public static void extDataPacket(final TileDataSlots $this, final int id, final NBTTagCompound data) {
        if (id == 2) {
            $this.doLoad(UpdateKind$.MODULE$.GUI(), data);
        }
        $this.net$bdew$lib$data$base$TileDataSlots$$super$extDataPacket(id, data);
    }
    
    public static boolean isEntityInRange(final TileDataSlots $this, final Entity entity, final double range) {
        final TileEntity func_175625_s = ((TileEntity)$this).func_145831_w().func_175625_s(((TileEntity)$this).func_174877_v());
        if (func_175625_s == null) {
            if ($this != null) {
                return false;
            }
        }
        else if (!func_175625_s.equals($this)) {
            return false;
        }
        if (entity.func_174831_c(((TileEntity)$this).func_174877_v()) <= range) {
            return true;
        }
        return false;
    }
    
    public static void $init$(final TileDataSlots $this) {
        ((TileExtended)$this).persistSave().listen((scala.Function1<NBTTagCompound, BoxedUnit>)new Serializable() {
            public final void apply(final NBTTagCompound x$1) {
                $this.doSave(UpdateKind$.MODULE$.SAVE(), x$1);
            }
        });
        ((TileExtended)$this).persistLoad().listen((scala.Function1<NBTTagCompound, BoxedUnit>)new Serializable() {
            public final void apply(final NBTTagCompound x$2) {
                $this.doLoad(UpdateKind$.MODULE$.SAVE(), x$2);
            }
        });
        ((TileExtended)$this).sendClientUpdate().listen((scala.Function1<NBTTagCompound, BoxedUnit>)new Serializable() {
            public final void apply(final NBTTagCompound x$3) {
                $this.doSave(UpdateKind$.MODULE$.WORLD(), x$3);
            }
        });
        ((TileExtended)$this).handleClientUpdate().listen((scala.Function1<NBTTagCompound, BoxedUnit>)new Serializable() {
            public final void apply(final NBTTagCompound tag) {
                $this.doLoad(UpdateKind$.MODULE$.WORLD(), tag);
                if ($this.dataSlots().values().exists((Function1)new TileDataSlots$$anonfun$4$$anonfun$apply.TileDataSlots$$anonfun$4$$anonfun$apply$1(this))) {
                    ((TileEntity)$this).func_145831_w().func_175704_b(((TileEntity)$this).func_174877_v(), ((TileEntity)$this).func_174877_v());
                }
            }
        });
    }
}
