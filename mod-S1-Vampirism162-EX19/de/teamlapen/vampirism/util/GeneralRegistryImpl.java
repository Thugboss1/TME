// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.List;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVision;
import java.util.ArrayList;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVisionRegistry;

public class GeneralRegistryImpl implements IVampireVisionRegistry
{
    private final ArrayList<IVampireVision> visionList;
    
    public GeneralRegistryImpl() {
        this.visionList = new ArrayList<IVampireVision>();
    }
    
    public int getIdOfVision(final IVampireVision vision) {
        return this.visionList.indexOf(vision);
    }
    
    @Nullable
    public IVampireVision getVisionOfId(final int id) {
        return this.visionList.get(id);
    }
    
    @Override
    public List<IVampireVision> getVisions() {
        return (List<IVampireVision>)ImmutableList.copyOf((Collection)this.visionList);
    }
    
    @Override
    public <T extends IVampireVision> T registerVision(final String key, final T vision) {
        this.visionList.add(vision);
        return vision;
    }
}
