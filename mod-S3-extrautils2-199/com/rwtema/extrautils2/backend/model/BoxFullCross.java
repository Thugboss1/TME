// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import com.rwtema.extrautils2.utils.helpers.QuadHelper;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;

public class BoxFullCross extends Box
{
    private static final UV[][] stdUVs;
    
    public BoxFullCross() {
        super(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public List<BakedQuad> makeQuads(@Nullable final EnumFacing side) {
        if (side != null) {
            return null;
        }
        final List<BakedQuad> list = new ArrayList<BakedQuad>(4);
        for (final UV[] stdUV : BoxFullCross.stdUVs) {
            list.add(QuadHelper.createBakedQuad(stdUV, this.texture, true, this.tint));
        }
        return list;
    }
    
    @Override
    public Box copy() {
        final Box box = new BoxFullCross();
        this.copyBaseProperties(box);
        return box;
    }
    
    static {
        stdUVs = new UV[][] { { new UV(0.0f, 0.0f, 0.0f, 0.0f, 0.0f), new UV(1.0f, 0.0f, 1.0f, 1.0f, 0.0f), new UV(1.0f, 1.0f, 1.0f, 1.0f, 1.0f), new UV(0.0f, 1.0f, 0.0f, 0.0f, 1.0f) }, { new UV(0.0f, 0.0f, 1.0f, 0.0f, 0.0f), new UV(1.0f, 0.0f, 0.0f, 1.0f, 0.0f), new UV(1.0f, 1.0f, 0.0f, 1.0f, 1.0f), new UV(0.0f, 1.0f, 1.0f, 0.0f, 1.0f) }, { new UV(0.0f, 1.0f, 0.0f, 0.0f, 1.0f), new UV(1.0f, 1.0f, 1.0f, 1.0f, 1.0f), new UV(1.0f, 0.0f, 1.0f, 1.0f, 0.0f), new UV(0.0f, 0.0f, 0.0f, 0.0f, 0.0f) }, { new UV(0.0f, 1.0f, 1.0f, 0.0f, 1.0f), new UV(1.0f, 1.0f, 0.0f, 1.0f, 1.0f), new UV(1.0f, 0.0f, 0.0f, 1.0f, 0.0f), new UV(0.0f, 0.0f, 1.0f, 0.0f, 0.0f) } };
    }
}
