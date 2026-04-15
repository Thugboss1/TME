// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraftforge.fml.common.LoadController;
import com.google.common.eventbus.EventBus;
import net.minecraftforge.fml.common.ModMetadata;
import net.minecraftforge.fml.common.DummyModContainer;

public class FoamFixCoreContainer extends DummyModContainer
{
    private static final ModMetadata md;
    
    public FoamFixCoreContainer() {
        super(FoamFixCoreContainer.md);
    }
    
    public boolean registerBus(final EventBus bus, final LoadController controller) {
        return true;
    }
    
    public List<String> getOwnedPackages() {
        return (List<String>)ImmutableList.of((Object)"pl.asie.foamfix.coremod");
    }
    
    static {
        md = new ModMetadata();
        FoamFixCoreContainer.md.modId = "foamfixcore";
        FoamFixCoreContainer.md.name = "FoamFixCore";
        FoamFixCoreContainer.md.description = "I'm actually just an optional part of FoamFix, available exclusively as part of the Anarchy version!";
        FoamFixCoreContainer.md.authorList = (List)ImmutableList.of((Object)"asie");
        FoamFixCoreContainer.md.version = "7.7.4";
    }
}
