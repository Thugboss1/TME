// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

import net.bdew.gendustry.machines.replicator.MachineReplicator$;
import net.bdew.gendustry.machines.transposer.MachineTransposer$;
import net.bdew.gendustry.machines.extractor.MachineExtractor$;
import net.bdew.gendustry.machines.liquifier.MachineLiquifier$;
import net.bdew.gendustry.machines.advmutatron.MachineMutatronAdv$;
import net.bdew.gendustry.machines.sampler.MachineSampler$;
import net.bdew.gendustry.machines.imprinter.MachineImprinter$;
import scala.runtime.BoxedUnit;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.bdew.gendustry.machines.apiary.MachineApiary$;
import net.bdew.gendustry.compat.ForestryHelper$;
import net.bdew.gendustry.machines.mutatron.MachineMutatron$;
import net.bdew.lib.machine.Machine;
import net.bdew.gendustry.machines.mproducer.MachineMutagenProducer$;
import net.bdew.lib.config.BlockManager;
import net.bdew.lib.config.MachineManager;

public final class Machines$ extends MachineManager
{
    public static final Machines$ MODULE$;
    
    static {
        new Machines$();
    }
    
    private Machines$() {
        super(Tuning$.MODULE$.getSection("Machines"), Config$.MODULE$.guiHandler(), (BlockManager)Blocks$.MODULE$);
        (MODULE$ = this).registerMachine((Machine)MachineMutagenProducer$.MODULE$);
        this.registerMachine((Machine)MachineMutatron$.MODULE$);
        if (ForestryHelper$.MODULE$.haveRoot("Bees")) {
            this.registerMachine((Machine)MachineApiary$.MODULE$);
        }
        else {
            Gendustry$.MODULE$.logInfo("Apiculture module seems to be disabled in Forestry, not registering Industrial Apiary", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        this.registerMachine((Machine)MachineImprinter$.MODULE$);
        this.registerMachine((Machine)MachineSampler$.MODULE$);
        this.registerMachine((Machine)MachineMutatronAdv$.MODULE$);
        this.registerMachine((Machine)MachineLiquifier$.MODULE$);
        this.registerMachine((Machine)MachineExtractor$.MODULE$);
        this.registerMachine((Machine)MachineTransposer$.MODULE$);
        this.registerMachine((Machine)MachineReplicator$.MODULE$);
        Gendustry$.MODULE$.logInfo("Machines loaded", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
    }
}
