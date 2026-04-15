// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import net.bdew.gendustry.api.blocks.IIndustrialApiary;
import net.bdew.gendustry.machines.apiary.TileApiary;
import net.bdew.gendustry.api.blocks.IAdvancedMutatron;
import net.bdew.gendustry.machines.advmutatron.TileMutatronAdv;
import net.bdew.gendustry.api.blocks.IMutatron;
import net.bdew.gendustry.machines.mutatron.TileMutatron;
import scala.Predef$;
import net.bdew.gendustry.api.blocks.IWorkerMachine;
import scala.Function1;
import scala.Option$;
import scala.Option;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.bdew.gendustry.api.blocks.IBlockAPI;

public final class BlockApiImpl$ implements IBlockAPI
{
    public static final BlockApiImpl$ MODULE$;
    
    static {
        new BlockApiImpl$();
    }
    
    private <T> Option<T> getTypedTileEntity(final World w, final BlockPos pos, final Class<T> cls) {
        return (Option<T>)Option$.MODULE$.apply((Object)w.func_175625_s(pos)).filter((Function1)new BlockApiImpl$$anonfun$getTypedTileEntity.BlockApiImpl$$anonfun$getTypedTileEntity$1((Class)cls)).map((Function1)new BlockApiImpl$$anonfun$getTypedTileEntity.BlockApiImpl$$anonfun$getTypedTileEntity$2());
    }
    
    @Override
    public boolean isWorkerMachine(final World w, final BlockPos pos) {
        return this.getTypedTileEntity(w, pos, TileWorker.class).isDefined();
    }
    
    @Override
    public IWorkerMachine getWorkerMachine(final World w, final BlockPos pos) {
        return (IWorkerMachine)this.getTypedTileEntity(w, pos, TileWorker.class).orNull(Predef$.MODULE$.$conforms());
    }
    
    @Override
    public boolean isMutatron(final World w, final BlockPos pos) {
        return this.getTypedTileEntity(w, pos, TileMutatron.class).isDefined();
    }
    
    @Override
    public IMutatron getMutatron(final World w, final BlockPos pos) {
        return (IMutatron)this.getTypedTileEntity(w, pos, TileMutatron.class).orNull(Predef$.MODULE$.$conforms());
    }
    
    @Override
    public boolean isAdvancedMutatron(final World w, final BlockPos pos) {
        return this.getTypedTileEntity(w, pos, TileMutatronAdv.class).isDefined();
    }
    
    @Override
    public IAdvancedMutatron getAdvancedMutatron(final World w, final BlockPos pos) {
        return (IAdvancedMutatron)this.getTypedTileEntity(w, pos, TileMutatronAdv.class).orNull(Predef$.MODULE$.$conforms());
    }
    
    @Override
    public boolean isIndustrialApiary(final World w, final BlockPos pos) {
        return this.getTypedTileEntity(w, pos, TileApiary.class).isDefined();
    }
    
    @Override
    public IIndustrialApiary getIndustrialApiary(final World w, final BlockPos pos) {
        return (IIndustrialApiary)this.getTypedTileEntity(w, pos, TileApiary.class).orNull(Predef$.MODULE$.$conforms());
    }
    
    private BlockApiImpl$() {
        MODULE$ = this;
    }
}
