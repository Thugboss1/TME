// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.network;

import scala.runtime.BoxedUnit;
import net.minecraft.entity.player.EntityPlayerMP;
import net.bdew.lib.network.BaseMessage;
import scala.Tuple2;
import scala.PartialFunction;
import net.bdew.lib.network.NetChannel;

public final class NetHandler$ extends NetChannel
{
    public static final NetHandler$ MODULE$;
    
    static {
        new NetHandler$();
    }
    
    private NetHandler$() {
        super("bdew.multiblock");
        (MODULE$ = this).regServerHandler((PartialFunction<Tuple2<BaseMessage<NetChannel>, EntityPlayerMP>, BoxedUnit>)new NetHandler$$anonfun.NetHandler$$anonfun$1());
    }
}
