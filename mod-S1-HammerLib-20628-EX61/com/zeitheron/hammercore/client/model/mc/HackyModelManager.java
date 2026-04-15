// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.mc;

import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;

public class HackyModelManager
{
    private static List<Pair<ModelResourceLocation, ISimplifiedModel>> models;
    
    public static void bind(final ModelResourceLocation model, final ISimplifiedModel imodel) {
        HackyModelManager.models.add((Pair<ModelResourceLocation, ISimplifiedModel>)Pair.of((Object)model, (Object)imodel));
    }
    
    @SubscribeEvent
    public void modelEvt(final ModelBakeEvent evt) {
        for (final Pair<ModelResourceLocation, ISimplifiedModel> mo : HackyModelManager.models) {
            evt.getModelRegistry().func_82595_a(mo.getKey(), (Object)new HackyBakedModel((ISimplifiedModel)mo.getValue()));
        }
    }
    
    static {
        HackyModelManager.models = new ArrayList<Pair<ModelResourceLocation, ISimplifiedModel>>();
    }
}
