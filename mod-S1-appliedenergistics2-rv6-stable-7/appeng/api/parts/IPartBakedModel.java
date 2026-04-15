// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import javax.annotation.Nullable;

public interface IPartBakedModel
{
    List<BakedQuad> getPartQuads(@Nullable final Long p0, final long p1);
}
