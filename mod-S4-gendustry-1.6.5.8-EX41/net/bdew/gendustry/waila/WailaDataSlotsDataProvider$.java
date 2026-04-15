// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.waila;

import scala.collection.immutable.List$;
import scala.collection.Iterable$;
import net.bdew.lib.data.base.UpdateKind$;
import scala.collection.Iterable;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import net.minecraft.item.ItemStack;
import scala.Function1;
import net.bdew.lib.Misc$;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import net.bdew.lib.data.base.TileDataSlots;

public final class WailaDataSlotsDataProvider$ extends BaseDataProvider<TileDataSlots>
{
    public static final WailaDataSlotsDataProvider$ MODULE$;
    
    static {
        new WailaDataSlotsDataProvider$();
    }
    
    @Override
    public NBTTagCompound getNBTTag(final EntityPlayerMP player, final TileDataSlots te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        tag.func_74782_a("gendustry_dataslots", (NBTBase)Misc$.MODULE$.applyMutator((Object)new NBTTagCompound(), (Function1)new WailaDataSlotsDataProvider$$anonfun$getNBTTag.WailaDataSlotsDataProvider$$anonfun$getNBTTag$1(te)));
        return tag;
    }
    
    @Override
    public Iterable<String> getBodyStrings(final TileDataSlots target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        Object empty;
        if (acc.getNBTData().func_74764_b("gendustry_dataslots")) {
            target.doLoad(UpdateKind$.MODULE$.GUI(), acc.getNBTData().func_74775_l("gendustry_dataslots"));
            empty = target.dataSlots().values().flatMap((Function1)new WailaDataSlotsDataProvider$$anonfun$getBodyStrings.WailaDataSlotsDataProvider$$anonfun$getBodyStrings$1(), Iterable$.MODULE$.canBuildFrom());
        }
        else {
            empty = List$.MODULE$.empty();
        }
        return (Iterable<String>)empty;
    }
    
    private WailaDataSlotsDataProvider$() {
        super(TileDataSlots.class);
        MODULE$ = this;
    }
}
