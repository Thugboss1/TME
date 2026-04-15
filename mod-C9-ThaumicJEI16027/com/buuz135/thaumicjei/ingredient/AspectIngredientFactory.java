// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.ingredient;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import thaumcraft.api.aspects.Aspect;
import java.util.Collection;
import java.util.ArrayList;
import thaumcraft.api.aspects.AspectList;
import java.util.List;

public class AspectIngredientFactory
{
    public static List<AspectList> create() {
        final List<AspectList> aspects = new ArrayList<AspectList>();
        aspects.addAll((Collection<? extends AspectList>)Aspect.getPrimalAspects().stream().map(aspect -> new AspectList().add(aspect, 1)).collect(Collectors.toList()));
        aspects.addAll((Collection<? extends AspectList>)Aspect.getCompoundAspects().stream().map(aspect -> new AspectList().add(aspect, 1)).collect(Collectors.toList()));
        return aspects;
    }
}
